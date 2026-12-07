package com.lab1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bộ test cho Issue #1: Statement Coverage (Bao phủ tất cả các lệnh).
 * Mục tiêu: Đảm bảo mọi dòng lệnh thực thi trong StudentGradeClassifier
 * đều được chạy ít nhất 1 lần.
 */
public class StudentGradeClassifierStatementTest {

    private final StudentGradeClassifier classifier = new StudentGradeClassifier();

    // --- Test cho calculateAverage() ---

    @Test
    void testCalculateAverage_EmptyArray() {
        // Bao phủ: if (scores == null || scores.length == 0) -> return -1;
        assertEquals(-1, classifier.calculateAverage(new double[]{}));
    }

    @Test
    void testCalculateAverage_InvalidScore() {
        // Bao phủ: vòng lặp for -> if (scores[i] < 0 || scores[i] > 10) -> return -1;
        assertEquals(-1, classifier.calculateAverage(new double[]{8.0, -1.0}));
    }

    @Test
    void testCalculateAverage_ValidScores() {
        // Bao phủ: sum += scores[i]; và return sum / scores.length;
        assertEquals(8.5, classifier.calculateAverage(new double[]{8.0, 9.0}), 0.001);
    }

    // --- Test cho classify() ---

    @Test
    void testClassify_Invalid() {
        // Bao phủ: return "Invalid";
        assertEquals("Invalid", classifier.classify(-1.0));
    }

    @Test
    void testClassify_Gioi() {
        // Bao phủ: return "Gioi";
        assertEquals("Gioi", classifier.classify(8.5));
    }

    @Test
    void testClassify_Kha() {
        // Bao phủ: return "Kha";
        assertEquals("Kha", classifier.classify(7.0));
    }

    @Test
    void testClassify_TrungBinh() {
        // Bao phủ: return "Trung binh";
        assertEquals("Trung binh", classifier.classify(5.5));
    }

    @Test
    void testClassify_Yeu() {
        // Bao phủ: return "Yeu";
        assertEquals("Yeu", classifier.classify(4.0));
    }

    // --- Test cho evaluate() ---

    @Test
    void testEvaluate_InvalidData() {
        // Bao phủ: if (avg == -1) -> return "Khong the danh gia - du lieu khong hop le";
        assertEquals("Khong the danh gia - du lieu khong hop le", classifier.evaluate(null));
    }

    @Test
    void testEvaluate_ValidData() {
        // Bao phủ: String classification = classify(avg); và return String.format(...);
        String expected = String.format("DTB: %.2f - Xep loai: Gioi", 8.5);
        assertEquals(expected, classifier.evaluate(new double[]{8.0, 9.0}));
    }
}
