package com.boardgames;

import java.time.LocalDate;

/**
 * Data Transfer Object для одного рядка початкової таблиці «Облік бронювання ігор та кількості гравців»
 * у першій нормальній формі: кожна механіка гри стоїть в окремому рядку (атомарне значення),
 * тому 12 рядків початкової таблиці дають 24 рядки в 1НФ.
 *
 * <p>Відповідність полів стовпцям початкової таблиці:
 * <ul>
 *   <li>bookingNumber — «Номер бронювання»</li>
 *   <li>sessionDate — «Дата сеансу»</li>
 *   <li>visitorName — «Відвідувач»</li>
 *   <li>gameTitle — «Гра»</li>
 *   <li>minAge — «Вік від, років»</li>
 *   <li>publisherName — «Видавець»</li>
 *   <li>publisherCity — «Місто видавця»</li>
 *   <li>playersCount — «Гравців»</li>
 *   <li>mechanicName — «Механіка гри» (одне значення з поля «Механіки гри»)</li>
 * </ul>
 */
public class BookingInfoDTO {
    private int bookingNumber;
    private LocalDate sessionDate;
    private String visitorName;
    private String gameTitle;
    private int minAge;
    private String publisherName;
    private String publisherCity;
    private int playersCount;
    private String mechanicName;

    // Constructor (використовується в HQL-запиті: SELECT new com.boardgames.BookingInfoDTO(...))
    public BookingInfoDTO(int bookingNumber, LocalDate sessionDate, String visitorName, String gameTitle,
                          int minAge, String publisherName, String publisherCity, int playersCount,
                          String mechanicName) {
        this.bookingNumber = bookingNumber;
        this.sessionDate = sessionDate;
        this.visitorName = visitorName;
        this.gameTitle = gameTitle;
        this.minAge = minAge;
        this.publisherName = publisherName;
        this.publisherCity = publisherCity;
        this.playersCount = playersCount;
        this.mechanicName = mechanicName;
    }

    // Getters and Setters
    public int getBookingNumber() {
        return bookingNumber;
    }

    public void setBookingNumber(int bookingNumber) {
        this.bookingNumber = bookingNumber;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDate sessionDate) {
        this.sessionDate = sessionDate;
    }

    public String getVisitorName() {
        return visitorName;
    }

    public void setVisitorName(String visitorName) {
        this.visitorName = visitorName;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    public String getPublisherCity() {
        return publisherCity;
    }

    public void setPublisherCity(String publisherCity) {
        this.publisherCity = publisherCity;
    }

    public int getPlayersCount() {
        return playersCount;
    }

    public void setPlayersCount(int playersCount) {
        this.playersCount = playersCount;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public void setMechanicName(String mechanicName) {
        this.mechanicName = mechanicName;
    }
}
