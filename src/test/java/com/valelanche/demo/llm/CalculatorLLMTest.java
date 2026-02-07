package com.valelanche.demo.llm;

import com.valelanche.demo.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorLLMTest {

    private final Calculator c = new Calculator();

    @Test
    void add_shouldHandlePositiveNumbers() {
        assertEquals(7, c.add(3,4));
    }

    @Test
    void add_shouldThrowOnOverflow() {
        assertThrows(ArithmeticException.class,
                () -> c.add(Integer.MAX_VALUE,1));
    }

    @Test
    void subtract_shouldWork() {
        assertEquals(2, c.subtract(5,3));
    }

    @Test
    void multiply_shouldWork() {
        assertEquals(20, c.multiply(4,5));
    }

    @Test
    void divide_shouldReturnIntegerDivision() {
        assertEquals(3, c.divide(10,3));
    }

    @Test
    void divide_shouldThrowWhenDivisorZero() {
        assertThrows(IllegalArgumentException.class,
                () -> c.divide(10,0));
    }

    @Test
    void applyDiscount_shouldApplyCorrectly() {
        assertEquals(80, c.applyDiscount(100,20));
    }

    @Test
    void applyDiscount_shouldHandleZeroPercent() {
        assertEquals(100, c.applyDiscount(100,0));
    }

    @Test
    void applyDiscount_shouldHandleHundredPercent() {
        assertEquals(0, c.applyDiscount(100,100));
    }

    @Test
    void applyDiscount_shouldThrowForNegativeValue() {
        assertThrows(IllegalArgumentException.class,
                () -> c.applyDiscount(-1,10));
    }

    @Test
    void applyDiscount_shouldThrowForInvalidPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> c.applyDiscount(100,101));
    }

    @Test
    void applyDiscount_boundaryZeroValue() {
        assertEquals(0, c.applyDiscount(0,10));
    }
}