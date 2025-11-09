package scraper

import (
"context"
"fmt"
"io"
"math/rand"
"net/http"
"regexp"
"strconv"
"strings"
"time"

"github.com/PuerkitoBio/goquery"
"github.com/rs/zerolog/log"
"github.com/yourusername/thai-stock-analyzer/internal/models"
)

// Scraper handles web scraping operations
type Scraper struct {
client          *http.Client
userAgents      []string
requestDelayMin time.Duration
requestDelayMax time.Duration
rand            *rand.Rand
}

// New creates a new Scraper instance
func New(timeout time.Duration, userAgents []string, requestDelayMin, requestDelayMax int) *Scraper {
// If no user agents provided, use a default one
if len(userAgents) == 0 {
userAgents = []string{"Mozilla/5.0 (compatible; ThaiStockAnalyzer/1.0)"}
}

return &Scraper{
client: &http.Client{
Timeout: timeout,
},
userAgents:      userAgents,
requestDelayMin: time.Duration(requestDelayMin) * time.Second,
requestDelayMax: time.Duration(requestDelayMax) * time.Second,
rand:            rand.New(rand.NewSource(time.Now().UnixNano())),
}
}

// getRandomUserAgent returns a random user agent from the list
func (s *Scraper) getRandomUserAgent() string {
return s.userAgents[s.rand.Intn(len(s.userAgents))]
}

// randomDelay adds a random delay between requestDelayMin and requestDelayMax
func (s *Scraper) randomDelay() {
if s.requestDelayMax > 0 {
delayRange := s.requestDelayMax - s.requestDelayMin
delay := s.requestDelayMin + time.Duration(s.rand.Int63n(int64(delayRange)))
log.Debug().Dur("delay", delay).Msg("Adding random delay")
time.Sleep(delay)
}
}

// FetchLotteryTopics scrapes lottery topics from the website
func (s *Scraper) FetchLotteryTopics(ctx context.Context, url string) ([]models.LotteryTopic, error) {
	doc, err := s.fetchDocument(ctx, url)
	if err != nil {
		return nil, fmt.Errorf("failed to fetch lottery page: %w", err)
	}

	var topics []models.LotteryTopic

	// Find tbody elements
	tbodies := doc.Find("tbody")
	if tbodies.Length() < 2 {
		return nil, fmt.Errorf("insufficient tbody elements found")
	}

	table := tbodies.Eq(1) // Get second tbody (index 1)

	// Extract dates from span elements
	var dates []string
	table.Find("span").Each(func(i int, s *goquery.Selection) {
		dateText := strings.TrimSpace(s.Text())
		if dateText != "" {
			dates = append(dates, dateText)
		}
	})

	// Extract topic URLs and IDs
	var topicURLs []string
	var topicIDs []string
	
	table.Find("a").Each(func(i int, s *goquery.Selection) {
		href, exists := s.Attr("href")
		if !exists {
			return
		}

		// Filter: must contain "topic" and not contain "#"
		if strings.Contains(href, "topic") && !strings.Contains(href, "#") {
			topicURLs = append(topicURLs, href)
			
			// Extract ID from URL (after "=" and remove ".0")
			if idx := strings.Index(href, "="); idx != -1 {
				id := href[idx+1:]
				id = strings.Replace(id, ".0", "", -1)
				topicIDs = append(topicIDs, id)
			}
		}
	})

	// Combine dates with topic URLs
	minLen := min(len(dates), len(topicURLs))
	for i := 0; i < minLen; i++ {
		thaiDate := strings.Replace(dates[i], " (ช่อง 9)", "", -1)
		engDate, err := s.ThaiToEngDate(thaiDate)
		if err != nil {
			log.Warn().Str("thai_date", thaiDate).Err(err).Msg("Failed to parse date")
			continue
		}

		topics = append(topics, models.LotteryTopic{
			ID:       topicIDs[i],
			ThaiDate: thaiDate,
			Date:     engDate,
			TopicURL: topicURLs[i],
		})
	}

	return topics, nil
}

// FetchTopicData extracts lottery data from a specific topic page
func (s *Scraper) FetchTopicData(ctx context.Context, url string, session models.SessionState) (*models.LotteryResult, error) {
	doc, err := s.fetchDocument(ctx, url)
	if err != nil {
		return nil, fmt.Errorf("failed to fetch topic page: %w", err)
	}

	// Find postarea elements
	postareas := doc.Find(".postarea")
	if postareas.Length() == 0 {
		return nil, fmt.Errorf("no postarea elements found")
	}

	// Select the correct postarea based on session
	var selectedIndex int
	switch {
	case session.IsMorning && session.IsOpen:
		selectedIndex = 0
	case session.IsMorning && !session.IsOpen:
		selectedIndex = 1
	case !session.IsMorning && session.IsOpen:
		selectedIndex = 2
	case !session.IsMorning && !session.IsOpen:
		selectedIndex = 3
	}

	if postareas.Length() <= selectedIndex {
		return nil, fmt.Errorf("insufficient postarea elements for session")
	}

	postarea := postareas.Eq(selectedIndex)
	
	// Extract span text data
	var spanData []string
	postarea.Find("span").Each(func(i int, s *goquery.Selection) {
		text := strings.TrimSpace(s.Text())
		if text != "" {
			spanData = append(spanData, text)
		}
	})

	if len(spanData) < 3 {
		return nil, fmt.Errorf("insufficient data in postarea")
	}

	result := &models.LotteryResult{
		Title: spanData[0],
	}

	// Parse SET value and change
	// Expected format: "1234.56 +12.34" or similar
	dataStr := spanData[2]
	parts := strings.Fields(dataStr)
	if len(parts) >= 2 {
		result.SetValue = parts[0]
		result.ChangeValue = parts[1]
	}

	return result, nil
}

// ThaiToEngDate converts Thai date string to English date
// Example: "15 มกราคม 2568" -> 2025-01-15
func (s *Scraper) ThaiToEngDate(thaiDate string) (time.Time, error) {
	// Thai month names to month numbers
	months := map[string]int{
		"มกราคม":     1,
		"กุมภาพันธ์":  2,
		"มีนาคม":     3,
		"เมษายน":     4,
		"พฤษภาคม":    5,
		"มิถุนายน":    6,
		"กรกฎาคม":    7,
		"กรกฏาคม":    7,  // Alternative spelling
		"สิงหาคม":    8,
		"กันยายน":    9,
		"ตุลาคม":     10,
		"พฤศจิกายน":  11,
		"พฤศจกายน":   11, // Alternative spelling
		"ธันวาคม":    12,
	}

	// Clean up common typos
	thaiDate = strings.Replace(thaiDate, "เมษายนยน", "เมษายน", -1)

	// Regex to extract day, month, year
	re := regexp.MustCompile(`(\d{1,2})\s+([ก-๙]+)\s+(\d{4})`)
	matches := re.FindStringSubmatch(thaiDate)
	
	if len(matches) != 4 {
		return time.Time{}, fmt.Errorf("invalid Thai date format: %s", thaiDate)
	}

	day, err := strconv.Atoi(matches[1])
	if err != nil {
		return time.Time{}, fmt.Errorf("invalid day: %w", err)
	}

	monthName := matches[2]
	month, ok := months[monthName]
	if !ok {
		return time.Time{}, fmt.Errorf("unknown Thai month: %s", monthName)
	}

	yearThai, err := strconv.Atoi(matches[3])
	if err != nil {
		return time.Time{}, fmt.Errorf("invalid year: %w", err)
	}

	// Convert Buddhist year to Gregorian
	year := yearThai - 543

	return time.Date(year, time.Month(month), day, 0, 0, 0, 0, time.UTC), nil
}

// fetchDocument is a helper to fetch and parse HTML documents
func (s *Scraper) fetchDocument(ctx context.Context, url string) (*goquery.Document, error) {
	req, err := http.NewRequestWithContext(ctx, "GET", url, nil)
	if err != nil {
		return nil, err
	}

	req.Header.Set("User-Agent", s.getRandomUserAgent())

	resp, err := s.client.Do(req)
	if err != nil {
		return nil, err
	}
	defer resp.Body.Close()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("unexpected status code: %d", resp.StatusCode)
	}

	return goquery.NewDocumentFromReader(resp.Body)
}

// FetchJSON fetches JSON data from a URL
func (s *Scraper) FetchJSON(ctx context.Context, url string) ([]byte, error) {
	req, err := http.NewRequestWithContext(ctx, "GET", url, nil)
	if err != nil {
		return nil, err
	}

	req.Header.Set("User-Agent", s.getRandomUserAgent())

	resp, err := s.client.Do(req)
	if err != nil {
		return nil, err
	}
	defer resp.Body.Close()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("unexpected status code: %d", resp.StatusCode)
	}

	return io.ReadAll(resp.Body)
}

func min(a, b int) int {
	if a < b {
		return a
	}
	return b
}
