package com.valelanche.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorManualSmokeTest {

    @Test
    void smoke_add() {
        Calculator c = new Calculator();
        assertEquals(5, c.add(2, 3));
    }

    @Test
    void smoke_divide_by_zero_throws() {
        Calculator c = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> c.divide(10, 0));
    }
}
