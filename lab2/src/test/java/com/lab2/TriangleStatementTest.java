package com.lab2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bộ test đạt 100% Statement Coverage (5 đường đi độc lập cơ bản).
 */
public class TriangleStatementTest {

    @Test
    void testST1_Invalid() {
        assertEquals("Invalid", Triangle.classify(0, 3, 4));
    }

    @Test
    void testST2_NotATriangle() {
        assertEquals("Not a triangle", Triangle.classify(1, 2, 3));
    }

    @Test
    void testST3_Equilateral() {
        assertEquals("Equilateral", Triangle.classify(3, 3, 3));
    }

    @Test
    void testST4_Isosceles() {
        assertEquals("Isosceles", Triangle.classify(3, 3, 4));
    }

    @Test
    void testST5_Scalene() {
        assertEquals("Scalene", Triangle.classify(3, 4, 5));
    }
}
