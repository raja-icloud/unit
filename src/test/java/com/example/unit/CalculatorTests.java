package com.example.unit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class CalculatorTests {

    private Calculator calculator  = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(5, calculator.add(2, 3));
    } 
    
    @Test
    public void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    public void testDivideByZero() {
        // assertEquals(0, calculator.divide(6, 0));
        // assertNotEquals(1, calculator.divide(6, 0));

        Calculator calculator = new Calculator();
        // int a = 10;
        // int b = 20;
        // assertTrue(a > b);
        // assertFalse(a > b);
        // assertNull(calculator);
        // assertNotNull(calculator);
        assertThrows(Exception.class, () -> { calculator.divide(6, 0); });
        assertDoesNotThrow(() -> { calculator.divide(6, 2); });
        // assertAll(() -> { 
        //     assertEquals(0, calculator.divide(6, 0)); 
        // }, () -> { 
        //     assertNotEquals(1, calculator.divide(6, 0)); 
        // });
        // fail("message");
    }
}
