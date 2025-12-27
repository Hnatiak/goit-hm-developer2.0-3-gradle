package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SumCalculatorTest {

    private SumCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new SumCalculator();
    }

    @Test
    void sumOfOneReturnsOne() {
        assertEquals(1, calculator.sum(1));
    }

    @Test
    void sumOfThreeReturnsSix() {
        assertEquals(6, calculator.sum(3));
    }

    @Test
    void sumOfZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sum(0));
    }
}