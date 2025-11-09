package calculator

import (
	"fmt"
	"math"
	"strconv"
)

// Calculator provides mathematical operations for lottery number generation
type Calculator struct{}

// New creates a new Calculator instance
func New() *Calculator {
	return &Calculator{}
}

// Add7AndReturnLastDigit adds 7 to a number and returns the last digit
func (c *Calculator) Add7AndReturnLastDigit(n int) int {
	sum := n + 7
	return sum % 10
}

// GenerateThreeGradeIDs generates three lottery IDs from a single digit
// Returns: [grade1(4digits), grade2(3digits), grade3(3digits)]
func (c *Calculator) GenerateThreeGradeIDs(startDigit int) []string {
	if startDigit < 0 || startDigit > 9 {
		return []string{}
	}

	var ids []string

	// Grade 1 ID (4 digits)
	d1 := (startDigit + 3) % 10
	d2 := (startDigit + 6) % 10
	d3 := (startDigit + 9) % 10
	id1 := fmt.Sprintf("%d%d%d%d", startDigit, d1, d2, d3)
	ids = append(ids, id1)

	// Grade 2 ID (3 digits)
	g2 := (startDigit + 1) % 10
	d4 := (g2 + 3) % 10
	d5 := (g2 + 6) % 10
	id2 := fmt.Sprintf("%d%d%d", g2, d4, d5)
	ids = append(ids, id2)

	// Grade 3 ID (3 digits)
	g3 := (startDigit + 2) % 10
	d6 := (g3 + 3) % 10
	d7 := (g3 + 6) % 10
	id3 := fmt.Sprintf("%d%d%d", g3, d6, d7)
	ids = append(ids, id3)

	return ids
}

// DigitSumMod10 calculates the sum of all digits in a number and returns mod 10
func (c *Calculator) DigitSumMod10(n int) int {
	sum := 0
	numStr := strconv.Itoa(n)

	for _, ch := range numStr {
		if ch >= '0' && ch <= '9' {
			digit := int(ch - '0')
			sum += digit
		}
	}

	return sum % 10
}

// MostFrequentDigit finds the most frequently occurring digit (0-9) in a string
func (c *Calculator) MostFrequentDigit(input string) int {
	counts := make([]int, 10)

	for _, ch := range input {
		if ch >= '0' && ch <= '9' {
			digit := int(ch - '0')
			counts[digit]++
		}
	}

	maxCount := 0
	maxDigit := 0
	for i := 0; i < 10; i++ {
		if counts[i] > maxCount {
			maxCount = counts[i]
			maxDigit = i
		}
	}

	return maxDigit
}

// CombineDigitWithList combines a digit with each digit in existDigits string
// Returns combinations like "12", "13", "14" if digit=1 and existDigits="234"
func (c *Calculator) CombineDigitWithList(digit int, existDigits string) []string {
	var result []string

	for _, ch := range existDigits {
		if ch >= '0' && ch <= '9' {
			d := int(ch - '0')
			combined := fmt.Sprintf("%d%d", digit, d)
			result = append(result, combined)
		}
	}

	return result
}

// AdjustDouble rounds a double value (>0.5 rounds up, handles overflow to 0)
func (c *Calculator) AdjustDouble(d float64) string {
	intPart := int(math.Floor(d))
	decimalPart := d - float64(intPart)

	if decimalPart*10 > 5 {
		intPart++
	}

	if intPart == 10 {
		return "0"
	}

	return strconv.Itoa(intPart)
}

// GeneratePredictions generates lottery predictions based on IDs and frequent digits
// This is the core prediction algorithm from the original B4J code
func (c *Calculator) GeneratePredictions(ids []string, frequentDigit int) []string {
	var predictions []string

	for _, id := range ids {
		// Skip if ID contains the frequent digit
		contains := false
		for _, ch := range id {
			if int(ch-'0') == frequentDigit {
				contains = true
				break
			}
		}

		if !contains {
			combinations := c.CombineDigitWithList(frequentDigit, id)
			predictions = append(predictions, combinations...)
		}
	}

	return predictions
}

// FormatPredictions formats predictions as HTML with ++ prefix
func (c *Calculator) FormatPredictions(predictions []string) string {
	if len(predictions) == 0 {
		return ""
	}

	result := "<b>"
	for i, pred := range predictions {
		if i > 0 {
			result += "   "
		}
		result += "++" + pred
	}
	result += "</b><br>"

	return result
}
