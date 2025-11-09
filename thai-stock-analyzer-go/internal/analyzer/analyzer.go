package analyzer

import (
	"context"
	"encoding/json"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/rs/zerolog/log"
	"github.com/yourusername/thai-stock-analyzer/internal/calculator"
	"github.com/yourusername/thai-stock-analyzer/internal/client"
	"github.com/yourusername/thai-stock-analyzer/internal/models"
	"github.com/yourusername/thai-stock-analyzer/internal/scraper"
)

// Analyzer orchestrates the stock analysis workflow
type Analyzer struct {
	scraper    *scraper.Scraper
	client     *client.APIClient
	calculator *calculator.Calculator
	lotteryURL string
	myanmarMorningURL string
	myanmarEveningURL string
}

// Config holds analyzer configuration
type Config struct {
	LotteryURL    string
	MyanmarURL    string
	StockAPIURL   string
}

// New creates a new Analyzer instance
func New(
	scraper *scraper.Scraper,
	client *client.APIClient,
	lotteryURL string,
	myanmarMorningURL string,
	myanmarEveningURL string,
) *Analyzer {
	return &Analyzer{
		scraper:    scraper,
		client:     client,
		calculator: calculator.New(),
		lotteryURL: lotteryURL,
		myanmarMorningURL: myanmarMorningURL,
		myanmarEveningURL: myanmarEveningURL,
	}
}

// Analyze performs the complete analysis workflow for a market session
func (a *Analyzer) Analyze(ctx context.Context, session models.SessionState) error {
	log.Info().
		Bool("is_morning", session.IsMorning).
		Bool("is_open", session.IsOpen).
		Msg("Starting analysis")

	// Step 1: Fetch lottery topics
	topics, err := a.scraper.FetchLotteryTopics(ctx, a.lotteryURL)
	if err != nil {
		return fmt.Errorf("failed to fetch lottery topics: %w", err)
	}

	if len(topics) == 0 {
		return fmt.Errorf("no lottery topics found")
	}

	log.Info().Int("count", len(topics)).Msg("Fetched lottery topics")

	// Step 2: Process today's topic (or recent ones)
	today := time.Now().Format("2006-01-02")
	
	for _, topic := range topics {
		topicDate := topic.Date.Format("2006-01-02")
		
		// Process today's data or recent data
		if topicDate == today || true { // Process all for now
			if err := a.processTopic(ctx, topic, session); err != nil {
				log.Error().
					Err(err).
					Str("topic_id", topic.ID).
					Str("date", topicDate).
					Msg("Failed to process topic")
				continue
			}
			
			// Add delay between requests
			time.Sleep(4 * time.Second)
		}
	}

	return nil
}

// processTopic processes a single lottery topic
func (a *Analyzer) processTopic(ctx context.Context, topic models.LotteryTopic, session models.SessionState) error {
	// Fetch topic data
	result, err := a.scraper.FetchTopicData(ctx, topic.TopicURL, session)
	if err != nil {
		return fmt.Errorf("failed to fetch topic data: %w", err)
	}

	// Validate set value
	if result.SetValue == "" || result.SetValue == "0000.00" {
		return fmt.Errorf("invalid set value: %s", result.SetValue)
	}

	// Extract numbers from set value and change
	firstNum, secondNum, err := a.extractNumbers(result.SetValue, result.ChangeValue)
	if err != nil {
		return fmt.Errorf("failed to extract numbers: %w", err)
	}

	// Fetch Myanmar lottery results
	myanmarResult, err := a.fetchMyanmarResult(ctx, session)
	if err != nil {
		return fmt.Errorf("failed to fetch Myanmar result: %w", err)
	}

	// Generate predictions
	text1, text2 := a.generatePredictions(myanmarResult, firstNum, secondNum)
        
        predictions := struct{ text1, text2 string }{text1, text2}

	// Build API request
	apiReq := a.buildAPIRequest(topic.Date, result, predictions, session)

	// Send to API
	if err := a.client.PostMarketData(ctx, apiReq, session.IsOpen); err != nil {
		return fmt.Errorf("failed to post market data: %w", err)
	}

	log.Info().
		Str("date", topic.Date.Format("2006-01-02")).
		Str("session", session.Session.String()).
		Msg("Successfully processed and posted data")

	return nil
}

// extractNumbers extracts the most frequent digits from set and change values
func (a *Analyzer) extractNumbers(setValue, changeValue string) (string, string, error) {
	// Extract decimal portion from set value (e.g., "1234.56" -> "5.6")
	setDotIndex := strings.Index(setValue, ".")
	if setDotIndex == -1 || setDotIndex == 0 {
		return "", "", fmt.Errorf("invalid set value format")
	}
	
	setDecimal := setValue[setDotIndex-1 : setDotIndex+2] // Get "X.Y"
	setFloat, err := strconv.ParseFloat(setDecimal, 64)
	if err != nil {
		return "", "", err
	}

	// Extract decimal portion from change value
	changeDotIndex := strings.Index(changeValue, ".")
	if changeDotIndex == -1 {
		return "", "", fmt.Errorf("invalid change value format")
	}
	
	changeDecimal := changeValue[changeDotIndex-1 : changeDotIndex+2]
	changeFloat, err := strconv.ParseFloat(changeDecimal, 64)
	if err != nil {
		return "", "", err
	}

	firstNum := a.calculator.AdjustDouble(setFloat)
	secondNum := a.calculator.AdjustDouble(changeFloat)

	return firstNum, secondNum, nil
}

// fetchMyanmarResult fetches the previous lottery result from Myanmar API
func (a *Analyzer) fetchMyanmarResult(ctx context.Context, session models.SessionState) (string, error) {
        // Choose URL based on session type
        url := a.myanmarEveningURL
        if session.IsMorning {
                url = a.myanmarMorningURL
        }

	data, err := a.scraper.FetchJSON(ctx, url)
	if err != nil {
		return "", err
	}

	var results []models.MyanmarLotteryResult
	if err := json.Unmarshal(data, &results); err != nil {
		return "", err
	}

	if len(results) == 0 {
		return "", fmt.Errorf("no Myanmar results found")
	}

	// Get appropriate result based on session
	result := results[0]
	if session.IsMorning {
		// Handle "--" placeholder
		if result.Result430 == "" || strings.Contains(result.Result430, "--") {
			if len(results) > 1 {
				result = results[1]
			}
		}
		return result.Result430, nil
	}
	
	return result.Result1200, nil
}

// generatePredictions creates lottery predictions based on algorithms
func (a *Analyzer) generatePredictions(previousResult, firstNum, secondNum string) (text1, text2 string) {
	// Convert previous result to int for digit sum
	prevInt, _ := strconv.Atoi(previousResult)
	digitSum := a.calculator.DigitSumMod10(prevInt)
	
	// Generate three grade IDs
	ids := a.calculator.GenerateThreeGradeIDs(digitSum)
	
	// Get most frequent digits
	firstFreq := a.calculator.MostFrequentDigit(firstNum)
	secondFreq := a.calculator.MostFrequentDigit(secondNum)
	
	// Generate predictions for first number
	firstPredictions := a.calculator.GeneratePredictions(ids, firstFreq)
	text1 = a.calculator.FormatPredictions(firstPredictions)
	
	// Generate predictions for second number
	secondPredictions := a.calculator.GeneratePredictions(ids, secondFreq)
	text2 = a.calculator.FormatPredictions(secondPredictions)
	
	return text1, text2
}

// buildAPIRequest constructs the API request payload
func (a *Analyzer) buildAPIRequest(
	date time.Time,
	result *models.LotteryResult,
	predictions struct{ text1, text2 string },
	session models.SessionState,
) *models.APIRequest {
	dateStr := date.Format("2006-01-02")
	
	marketData := &models.MarketData{
		Index:  result.SetValue,
		Change: result.ChangeValue,
	}
	
	// Add highlights only for open sessions
	if session.IsOpen {
		marketData.Highlights = predictions.text1 + "<br>" + predictions.text2
	}
	
	req := &models.APIRequest{
		Date: dateStr,
	}
	
	// Set appropriate session field
	switch session.Session {
	case models.MorningOpen:
		req.MorningOpen = marketData
	case models.MorningClose:
		req.MorningClose = marketData
	case models.AfternoonOpen:
		req.AfternoonOpen = marketData
	case models.AfternoonClose:
		req.AfternoonClose = marketData
	}
	
	return req
}
