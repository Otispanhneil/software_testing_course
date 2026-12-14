package com.lab3;

/**
 * Bài 2 (Lab 3): Xác định loại vé xe điện theo khung giờ.
 * - Trước 09:30 (00:00 - 09:29): Vé thường
 * - Từ 09:30 đến 16:00: Vé tiết kiệm
 * - Sau 16:00 đến 19:30 (16:01 - 19:30): Vé thường
 * - Sau 19:30 đến 24:00 (19:31 - 24:00): Vé tiết kiệm
 */
public class TrainTicket {

    public static String getTicketType(int hour, int minute) {
        if (hour < 0 || hour > 24 || minute < 0 || minute > 59 || (hour == 24 && minute > 0)) {
            return "Invalid";
        }

        int totalMinutes = hour * 60 + minute;

        if (totalMinutes < 9 * 60 + 30) {
            return "Vé thường";
        } else if (totalMinutes <= 16 * 60) {
            return "Vé tiết kiệm";
        } else if (totalMinutes <= 19 * 60 + 30) {
            return "Vé thường";
        } else {
            return "Vé tiết kiệm";
        }
    }
}
