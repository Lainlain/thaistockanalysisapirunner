package client

import (
	"bytes"
	"context"
	"encoding/json"
	"fmt"
	"net/http"
	"time"

	"github.com/rs/zerolog/log"
	"github.com/yourusername/thai-stock-analyzer/internal/models"
)

// APIClient handles communication with the Thai Stock API
type APIClient struct {
	httpClient *http.Client
	openURL    string // For market open (with highlights)
	closeURL   string // For market close (without highlights)
	userAgent  string
}

// New creates a new APIClient instance
func New(openURL, closeURL string, timeout time.Duration, userAgent string) *APIClient {
	return &APIClient{
		httpClient: &http.Client{
			Timeout: timeout,
		},
		openURL:   openURL,
		closeURL:  closeURL,
		userAgent: userAgent,
	}
}

// PostMarketData sends market data to the appropriate API endpoint
// Uses openURL for open sessions (with highlights) and closeURL for close sessions (without highlights)
func (c *APIClient) PostMarketData(ctx context.Context, data *models.APIRequest, isOpen bool) error {
	jsonData, err := json.Marshal(data)
	if err != nil {
		return fmt.Errorf("failed to marshal data: %w", err)
	}

	// Choose endpoint based on session type
	url := c.closeURL // Default to close endpoint (without highlights)
	if isOpen {
		url = c.openURL // Use open endpoint (with highlights)
	}

	log.Debug().
		RawJSON("payload", jsonData).
		Str("endpoint", url).
		Bool("is_open", isOpen).
		Msg("Sending market data to API")

	req, err := http.NewRequestWithContext(ctx, "POST", url, bytes.NewBuffer(jsonData))
	if err != nil {
		return fmt.Errorf("failed to create request: %w", err)
	}

	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("User-Agent", c.userAgent)

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return fmt.Errorf("failed to send request: %w", err)
	}
	defer resp.Body.Close()

	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return fmt.Errorf("unexpected status code: %d", resp.StatusCode)
	}

	log.Info().
		Int("status", resp.StatusCode).
		Str("date", data.Date).
		Str("endpoint", url).
		Msg("Successfully posted market data")

	return nil
}

// Health checks if the API is reachable
func (c *APIClient) Health(ctx context.Context) error {
	req, err := http.NewRequestWithContext(ctx, "HEAD", c.openURL, nil)
	if err != nil {
		return err
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return err
	}
	defer resp.Body.Close()

	return nil
}
