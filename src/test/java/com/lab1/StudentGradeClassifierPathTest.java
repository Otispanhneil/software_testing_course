package com.lab1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bộ test cho Issue #2: Path Coverage (Bao phủ tất cả các đường đi).
 * Mục tiêu: Kiểm thử mọi đường đi (tổ hợp nhánh và vòng lặp) có thể
 * trong StudentGradeClassifier, bao gồm cả các giá trị biên (boundary values).
 */
public class StudentGradeClassifierPathTest {

    private final StudentGradeClassifier classifier = new StudentGradeClassifier();

    // =========================================================
    // 1. Path Coverage cho calculateAverage(double[] scores)
    // =========================================================

    @Test
    void testCalculateAverage_Path_NullInput() {
        // Path 1a: scores == null -> return -1 ngay đầu hàm
        assertEquals(-1, classifier.calculateAverage(null));
    }

    @Test
    void testCalculateAverage_Path_EmptyArray() {
        // Path 1b: scores != null nhưng scores.length == 0 -> return -1
        assertEquals(-1, classifier.calculateAverage(new double[]{}));
    }

    @Test
    void testCalculateAverage_Path_NegativeScoreAtFirstIteration() {
        // Path 2a: Vào vòng lặp lần 1 -> scores[0] < 0 -> return -1
        assertEquals(-1, classifier.calculateAverage(new double[]{-0.5}));
    }

    @Test
    void testCalculateAverage_Path_OverTenScoreAtFirstIteration() {
        // Path 2b: Vào vòng lặp lần 1 -> scores[0] > 10 -> return -1
        assertEquals(-1, classifier.calculateAverage(new double[]{10.5}));
    }

    @Test
    void testCalculateAverage_Path_InvalidScoreAtLaterIteration() {
        // Path 2c: Lặp lần 1 hợp lệ, lặp lần 2 gặp điểm > 10 -> return -1
        assertEquals(-1, classifier.calculateAverage(new double[]{7.5, 11.0}));
    }

    @Test
    void testCalculateAverage_Path_SingleElementLoop_Boundaries() {
        // Path 3a: Vòng lặp chạy đúng 1 lần (biên 0.0 và 10.0)
        assertEquals(0.0, classifier.calculateAverage(new double[]{0.0}), 0.001);
        assertEquals(10.0, classifier.calculateAverage(new double[]{10.0}), 0.001);
    }

    @Test
    void testCalculateAverage_Path_MultipleElementsLoop() {
        // Path 3b: Vòng lặp chạy nhiều lần -> hoàn tất vòng lặp -> return sum / length
        assertEquals(8.0, classifier.calculateAverage(new double[]{6.0, 8.0, 10.0}), 0.001);
    }

    // =========================================================
    // 2. Path Coverage cho classify(double average)
    // =========================================================

    @Test
    void testClassify_Path_InvalidBelowZero() {
        // Path 1a: average < 0 -> "Invalid"
        assertEquals("Invalid", classifier.classify(-0.1));
    }

    @Test
    void testClassify_Path_InvalidAboveTen() {
        // Path 1b: average > 10 -> "Invalid"
        assertEquals("Invalid", classifier.classify(10.1));
    }

    @Test
    void testClassify_Path_Gioi_Boundaries() {
        // Path 2: 8.0 <= average <= 10.0 -> "Gioi"
        assertEquals("Gioi", classifier.classify(8.0));
        assertEquals("Gioi", classifier.classify(10.0));
    }

    @Test
    void testClassify_Path_Kha_Boundaries() {
        // Path 3: 6.5 <= average < 8.0 -> "Kha"
        assertEquals("Kha", classifier.classify(6.5));
        assertEquals("Kha", classifier.classify(7.99));
    }

    @Test
    void testClassify_Path_TrungBinh_Boundaries() {
        // Path 4: 5.0 <= average < 6.5 -> "Trung binh"
        assertEquals("Trung binh", classifier.classify(5.0));
        assertEquals("Trung binh", classifier.classify(6.49));
    }

    @Test
    void testClassify_Path_Yeu_Boundaries() {
        // Path 5: 0.0 <= average < 5.0 -> "Yeu"
        assertEquals("Yeu", classifier.classify(0.0));
        assertEquals("Yeu", classifier.classify(4.99));
    }

    // =========================================================
    // 3. Path Coverage cho evaluate(double[] scores)
    // =========================================================

    @Test
    void testEvaluate_Path_InvalidInput() {
        // Path 1: avg == -1 -> trả về thông báo lỗi
        assertEquals("Khong the danh gia - du lieu khong hop le", classifier.evaluate(new double[]{8.0, -2.0}));
    }

    @Test
    void testEvaluate_Path_Valid_Gioi() {
        // Path 2: avg hợp lệ -> classify trả về "Gioi"
        String expected = String.format("DTB: %.2f - Xep loai: Gioi", 9.0);
        assertEquals(expected, classifier.evaluate(new double[]{8.0, 10.0}));
    }

    @Test
    void testEvaluate_Path_Valid_Kha() {
        // Path 3: avg hợp lệ -> classify trả về "Kha"
        String expected = String.format("DTB: %.2f - Xep loai: Kha", 7.0);
        assertEquals(expected, classifier.evaluate(new double[]{6.0, 8.0}));
    }

    @Test
    void testEvaluate_Path_Valid_TrungBinh() {
        // Path 4: avg hợp lệ -> classify trả về "Trung binh"
        String expected = String.format("DTB: %.2f - Xep loai: Trung binh", 5.5);
        assertEquals(expected, classifier.evaluate(new double[]{5.0, 6.0}));
    }

    @Test
    void testEvaluate_Path_Valid_Yeu() {
        // Path 5: avg hợp lệ -> classify trả về "Yeu"
        String expected = String.format("DTB: %.2f - Xep loai: Yeu", 3.5);
        assertEquals(expected, classifier.evaluate(new double[]{3.0, 4.0}));
    }
}
