package models

import "time"

// MarketSession represents the trading session type
type MarketSession int

const (
	MorningOpen MarketSession = iota
	MorningClose
	AfternoonOpen
	AfternoonClose
)

func (s MarketSession) String() string {
	return [...]string{"morning_open", "morning_close", "afternoon_open", "afternoon_close"}[s]
}

// SessionState tracks the current market state
type SessionState struct {
	IsMorning bool
	IsOpen    bool
	Session   MarketSession
}

// MarketData represents the stock index data
type MarketData struct {
	Index      string `json:"index"`
	Change     string `json:"change"`
	Highlights string `json:"highlights,omitempty"`
}

// LotteryTopic represents a lottery topic from the website
type LotteryTopic struct {
	ID        string
	ThaiDate  string
	Date      time.Time
	TopicURL  string
}

// LotteryResult stores parsed lottery data
type LotteryResult struct {
	Title       string
	SetValue    string
	ChangeValue string
	FirstNum    string  // Most frequent digit from set value
	SecondNum   string  // Most frequent digit from change value
}

// APIRequest represents the data sent to the Thai stock API
type APIRequest struct {
	Date          string                 `json:"date"`
	MorningOpen   *MarketData            `json:"morning_open,omitempty"`
	MorningClose  *MarketData            `json:"morning_close,omitempty"`
	AfternoonOpen *MarketData            `json:"afternoon_open,omitempty"`
	AfternoonClose *MarketData           `json:"afternoon_close,omitempty"`
}

// PredictionData holds the intermediate calculation results
type PredictionData struct {
	Date         string
	ThaiDate     string
	ID           string
	Title        string
	Set          string
	Change       string
	FirstNum     string
	SecondNum    string
	Text1        string  // First prediction set
	Text2        string  // Second prediction set
}

// MyanmarLotteryResult represents data from Myanmar lottery API
type MyanmarLotteryResult struct {
	Result430  string `json:"430"`   // Morning result
	Result1200 string `json:"1200"`  // Afternoon result
}
