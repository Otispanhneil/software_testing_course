package com.lab1;

/**
 * Chương trình phân loại và tính điểm trung bình sinh viên.
 * 
 * Yêu cầu Lab 1:
 * - Có ít nhất 1 vòng lặp (for loop để tính điểm TB)
 * - Có ít nhất 1 lệnh rẽ nhánh (if-else để phân loại)
 */
public class StudentGradeClassifier {

    /**
     * Tính điểm trung bình từ mảng điểm.
     * Có vòng lặp (for) và lệnh rẽ nhánh (if).
     *
     * @param scores mảng điểm số (thang 10)
     * @return điểm trung bình, hoặc -1 nếu đầu vào không hợp lệ
     */
    public double calculateAverage(double[] scores) {
        // Rẽ nhánh 1: Kiểm tra đầu vào null hoặc rỗng
        if (scores == null || scores.length == 0) {
            return -1;
        }

        double sum = 0;

        // Vòng lặp: Tính tổng điểm
        for (int i = 0; i < scores.length; i++) {
            // Rẽ nhánh 2: Kiểm tra điểm hợp lệ (0-10)
            if (scores[i] < 0 || scores[i] > 10) {
                return -1;
            }
            sum += scores[i];
        }

        return sum / scores.length;
    }

    /**
     * Phân loại học lực dựa trên điểm trung bình.
     * Có nhiều lệnh rẽ nhánh (if-else if-else).
     *
     * @param average điểm trung bình (thang 10)
     * @return xếp loại học lực
     */
    public String classify(double average) {
        if (average < 0 || average > 10) {
            return "Invalid";
        } else if (average >= 8.0) {
            return "Gioi";
        } else if (average >= 6.5) {
            return "Kha";
        } else if (average >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }

    /**
     * Phương thức tổng hợp: Tính điểm TB và phân loại.
     * Kết hợp cả vòng lặp lẫn rẽ nhánh.
     *
     * @param scores mảng điểm số
     * @return chuỗi kết quả gồm điểm TB và xếp loại
     */
    public String evaluate(double[] scores) {
        double avg = calculateAverage(scores);

        if (avg == -1) {
            return "Khong the danh gia - du lieu khong hop le";
        }

        String classification = classify(avg);
        return String.format("DTB: %.2f - Xep loai: %s", avg, classification);
    }
}
