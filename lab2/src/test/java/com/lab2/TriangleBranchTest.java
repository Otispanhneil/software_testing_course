package com.lab2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bộ test đạt 100% Branch Coverage toàn diện (bao phủ cả 22 nhánh điều kiện đơn).
 */
public class TriangleBranchTest {

    @Test
    void testBC1_Invalid_SideA() {
        assertEquals("Invalid", Triangle.classify(0, 3, 4));
    }

    @Test
    void testBC2_Invalid_SideB() {
        assertEquals("Invalid", Triangle.classify(3, 0, 4));
    }

    @Test
    void testBC3_Invalid_SideC() {
        assertEquals("Invalid", Triangle.classify(3, 4, -1));
    }

    @Test
    void testBC4_NotATriangle_AB_LE_C() {
        assertEquals("Not a triangle", Triangle.classify(1, 2, 3));
    }

    @Test
    void testBC5_NotATriangle_AC_LE_B() {
        assertEquals("Not a triangle", Triangle.classify(1, 3, 2));
    }

    @Test
    void testBC6_NotATriangle_BC_LE_A() {
        assertEquals("Not a triangle", Triangle.classify(5, 2, 3));
    }

    @Test
    void testBC7_Equilateral() {
        assertEquals("Equilateral", Triangle.classify(3, 3, 3));
    }

    @Test
    void testBC8_Isosceles_A_Eq_B() {
        assertEquals("Isosceles", Triangle.classify(3, 3, 4));
    }

    @Test
    void testBC9_Isosceles_B_Eq_C() {
        assertEquals("Isosceles", Triangle.classify(4, 3, 3));
    }

    @Test
    void testBC10_Isosceles_A_Eq_C() {
        assertEquals("Isosceles", Triangle.classify(3, 4, 3));
    }

    @Test
    void testBC11_Scalene() {
        assertEquals("Scalene", Triangle.classify(3, 4, 5));
    }
}
