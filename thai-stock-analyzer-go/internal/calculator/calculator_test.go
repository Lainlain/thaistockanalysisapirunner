package calculator

import (
	"testing"
)

func TestAdd7AndReturnLastDigit(t *testing.T) {
	calc := New()

	tests := []struct {
		input    int
		expected int
	}{
		{0, 7},
		{3, 0},
		{5, 2},
		{9, 6},
	}

	for _, tt := range tests {
		result := calc.Add7AndReturnLastDigit(tt.input)
		if result != tt.expected {
			t.Errorf("Add7AndReturnLastDigit(%d) = %d; want %d", tt.input, result, tt.expected)
		}
	}
}

func TestDigitSumMod10(t *testing.T) {
	calc := New()

	tests := []struct {
		input    int
		expected int
	}{
		{123, 6},  // 1+2+3 = 6
		{999, 7},  // 9+9+9 = 27 % 10 = 7
		{1234, 0}, // 1+2+3+4 = 10 % 10 = 0
		{0, 0},
	}

	for _, tt := range tests {
		result := calc.DigitSumMod10(tt.input)
		if result != tt.expected {
			t.Errorf("DigitSumMod10(%d) = %d; want %d", tt.input, result, tt.expected)
		}
	}
}

func TestMostFrequentDigit(t *testing.T) {
	calc := New()

	tests := []struct {
		input    string
		expected int
	}{
		{"111223", 1},
		{"999888", 8}, // Both 9 and 8 appear 3 times, returns last checked (8)
		{"0000", 0},
		{"123456789", 1}, // First digit when all equal
	}

	for _, tt := range tests {
		result := calc.MostFrequentDigit(tt.input)
		if result != tt.expected {
			t.Errorf("MostFrequentDigit(%s) = %d; want %d", tt.input, result, tt.expected)
		}
	}
}

func TestGenerateThreeGradeIDs(t *testing.T) {
	calc := New()

	result := calc.GenerateThreeGradeIDs(5)

	if len(result) != 3 {
		t.Errorf("Expected 3 IDs, got %d", len(result))
	}

	if len(result[0]) != 4 {
		t.Errorf("Grade 1 ID should be 4 digits, got %d", len(result[0]))
	}

	if len(result[1]) != 3 || len(result[2]) != 3 {
		t.Errorf("Grade 2 and 3 IDs should be 3 digits")
	}

	// Test boundary
	result = calc.GenerateThreeGradeIDs(10)
	if len(result) != 0 {
		t.Error("Should return empty slice for invalid input")
	}
}

func TestCombineDigitWithList(t *testing.T) {
	calc := New()

	result := calc.CombineDigitWithList(1, "234")
	expected := []string{"12", "13", "14"}

	if len(result) != len(expected) {
		t.Errorf("Expected %d combinations, got %d", len(expected), len(result))
	}

	for i, exp := range expected {
		if result[i] != exp {
			t.Errorf("Expected %s at index %d, got %s", exp, i, result[i])
		}
	}
}

func TestAdjustDouble(t *testing.T) {
	calc := New()

	tests := []struct {
		input    float64
		expected string
	}{
		{1.5, "1"},
		{1.6, "2"},
		{9.7, "0"}, // Overflow case
		{5.4, "5"},
	}

	for _, tt := range tests {
		result := calc.AdjustDouble(tt.input)
		if result != tt.expected {
			t.Errorf("AdjustDouble(%f) = %s; want %s", tt.input, result, tt.expected)
		}
	}
}
