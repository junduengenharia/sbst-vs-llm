package com.valelanche.demo.baseline;

import com.valelanche.demo.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorBaselineTest {

    private final Calculator c = new Calculator();

    @Test
    void applyDiscount_value_zero_is_allowed() {
        assertDoesNotThrow(() -> c.applyDiscount(0, 10));
        assertEquals(0, c.applyDiscount(0, 10));
    }

    @Test
    void add_ok() {
        assertEquals(5, c.add(2, 3));
    }

    @Test
    void add_overflow_throws() {
        assertThrows(ArithmeticException.class, () -> c.add(Integer.MAX_VALUE, 1));
        assertThrows(ArithmeticException.class, () -> c.add(Integer.MIN_VALUE, -1));
    }

    @Test
    void subtract_ok() {
        assertEquals(3, c.subtract(5, 2));
    }

    @Test
    void subtract_overflow_throws() {
        assertThrows(ArithmeticException.class, () -> c.subtract(Integer.MIN_VALUE, 1));
        assertThrows(ArithmeticException.class, () -> c.subtract(Integer.MAX_VALUE, -1));
    }

    @Test
    void multiply_ok() {
        assertEquals(12, c.multiply(3, 4));
    }

    @Test
    void multiply_overflow_throws() {
        assertThrows(ArithmeticException.class, () -> c.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    void divide_ok_inteira() {
        assertEquals(3, c.divide(10, 3)); 
        assertEquals(-3, c.divide(-10, 3));
    }

    @Test
    void divide_by_zero_throws() {
        var ex = assertThrows(IllegalArgumentException.class, () -> c.divide(10, 0));
        assertTrue(ex.getMessage().toLowerCase().contains("divisor"));
    }

    @Test
    void applyDiscount_ok_edges() {
        assertEquals(100, c.applyDiscount(100, 0));
        assertEquals(0, c.applyDiscount(100, 100));
        assertEquals(75, c.applyDiscount(100, 25));
        assertEquals(35, c.applyDiscount(35, 2)); // arredondamento inteiro
    }

    @Test
    void applyDiscount_rounding_down() {
        assertEquals(35, c.applyDiscount(35, 2)); // 0 de desconto
        assertEquals(34, c.applyDiscount(35, 3)); // 1 de desconto
    }

    @Test
    void applyDiscount_invalid_throws() {
        assertThrows(IllegalArgumentException.class, () -> c.applyDiscount(-1, 10));
        assertThrows(IllegalArgumentException.class, () -> c.applyDiscount(100, -1));
        assertThrows(IllegalArgumentException.class, () -> c.applyDiscount(100, 101));
    }
}