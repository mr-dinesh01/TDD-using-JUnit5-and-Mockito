package com.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleCalculatorTest {

    private SimpleCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new SimpleCalculator();
        System.out.println("SetUp executed");
    }

    @AfterEach
    void tearDown() {
        System.out.println("TearDown executed");
    }

    @Test
    void testAdd() {
        // Arrange
        int a = 2;
        int b = 3;

        // Act
        int result = calculator.add(a, b);

        // Assert
        assertEquals(5, result);
    }

    @Test
    void testSubtract() {
        // Arrange
        int a = 7;
        int b = 4;

        // Act
        int result = calculator.subtract(a, b);

        // Assert
        assertEquals(3, result);
    }

    @Test
    void testMultiply() {
        // Arrange
        int a = 3;
        int b = 5;

        // Act
        int result = calculator.multiply(a, b);

        // Assert
        assertTrue(result == 15);
    }

    @Test
    void testDivide() {
        // Arrange
        int a = 10;
        int b = 2;

        // Act
        double result = calculator.divide(a, b);

        // Assert
        assertEquals(5.0, result);
    }

    @Test
    void testAssertionsExample() {
        assertEquals(5, 2 + 3);
        assertTrue(5 > 3);
        assertFalse(5 < 3);
        assertNull(null);
        assertNotNull(new Object());
    }
}
