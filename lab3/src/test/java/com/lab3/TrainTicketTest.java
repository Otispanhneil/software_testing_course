package com.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Bộ test cho Bài 2 (Lab 3) dựa trên Phân hoạch tương đương & Phân tích giá trị biên.
 */
public class TrainTicketTest {

    @Test
    void testTC01_InvalidBelowZeroHour() {
        assertEquals("Invalid", TrainTicket.getTicketType(-1, 59));
    }

    @Test
    void testTC02_Standard_MorningLowerBoundary() {
        assertEquals("Vé thường", TrainTicket.getTicketType(0, 0));
    }

    @Test
    void testTC03_Standard_MorningRepresentative() {
        assertEquals("Vé thường", TrainTicket.getTicketType(8, 0));
    }

    @Test
    void testTC04_Standard_MorningUpperBoundary() {
        assertEquals("Vé thường", TrainTicket.getTicketType(9, 29));
    }

    @Test
    void testTC05_Saver_MiddayLowerBoundary() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(9, 30));
    }

    @Test
    void testTC06_Saver_MiddayRepresentative() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(12, 30));
    }

    @Test
    void testTC07_Saver_MiddayUpperBoundary() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(16, 0));
    }

    @Test
    void testTC08_Standard_EveningLowerBoundary() {
        assertEquals("Vé thường", TrainTicket.getTicketType(16, 1));
    }

    @Test
    void testTC09_Standard_EveningRepresentative() {
        assertEquals("Vé thường", TrainTicket.getTicketType(18, 0));
    }

    @Test
    void testTC10_Standard_EveningUpperBoundary() {
        assertEquals("Vé thường", TrainTicket.getTicketType(19, 30));
    }

    @Test
    void testTC11_Saver_NightLowerBoundary() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(19, 31));
    }

    @Test
    void testTC12_Saver_NightRepresentative() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(21, 30));
    }

    @Test
    void testTC13_Saver_NightUpperBoundary() {
        assertEquals("Vé tiết kiệm", TrainTicket.getTicketType(24, 0));
    }

    @Test
    void testTC14_InvalidAbove24Hours() {
        assertEquals("Invalid", TrainTicket.getTicketType(24, 1));
    }

    @Test
    void testTC15_InvalidMinute() {
        assertEquals("Invalid", TrainTicket.getTicketType(9, 60));
    }
}
