package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CalculatorServiceTest {

    private final CalculatorServiceImpl service = new CalculatorServiceImpl();

    // case 1: num1, num2 > 0
    @Test
    void shouldReturnSum_whenBothNumbersPositive() {
        assertEquals(5, service.add(2, 3));
    }

    // case 2: num1, num2 < 0
    @Test
    void shouldReturnSum_whenBothNumbersNegative() {
        assertEquals(-5, service.add(-2, -3));
    }

    // case 4: num1 > 0, num2 < 0 or num1 < 0, num2 > 0
    @Test
    void shouldReturnSum_whenOnePositiveOneNegative() {
        assertEquals(1, service.add(3, -2));
    }

    @Test
    // case 5: num1, num2 = 0
    void shouldReturnZero_whenBothNumbersAreZero() {
        assertEquals(0, service.add(0, 0));
    }

    @Test
    // case 6: num1 > 0, num2 = 0 or num1 = 0, num2 > 0
    void shouldReturnSameNumber_whenAddingZero() {
        assertEquals(5, service.add(5, 0));
    }

    @Test
    // case 7: num1 = MAX, num2 = 1: MAX + 1 = incorrect negative number 
    void shouldThrowException_whenOverflowOccurs() {
        assertThrows(ArithmeticException.class, () -> service.add(Integer.MAX_VALUE, 1));
    }
}
