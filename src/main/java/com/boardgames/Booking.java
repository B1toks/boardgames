package com.boardgames;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity-клас таблиці booking (бронювання).
 * <ul>
 *   <li>N:1 з {@link Visitor} — бронювання оформлює один відвідувач (зовнішній ключ visitor_id);</li>
 *   <li>1:N з {@link BookingGame} — у бронюванні кілька ігор.</li>
 * </ul>
 * Первинний ключ booking_number — природний номер бронювання з початкової таблиці, тому він не генерується.
 */
@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @Column(name = "booking_number")
    private int bookingNumber;

    @Column(name = "session_date", nullable = false)
    private LocalDate sessionDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "visitor_id", nullable = false,
                foreignKey = @ForeignKey(name = "booking_visitor_id_fkey"))
    private Visitor visitor;

    @OneToMany(mappedBy = "booking")
    private List<BookingGame> bookingGames = new ArrayList<>();

    public Booking() {
    }

    public Booking(int bookingNumber, LocalDate sessionDate, Visitor visitor) {
        this.bookingNumber = bookingNumber;
        this.sessionDate = sessionDate;
        this.visitor = visitor;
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

    public Visitor getVisitor() {
        return visitor;
    }

    public void setVisitor(Visitor visitor) {
        this.visitor = visitor;
    }

    public List<BookingGame> getBookingGames() {
        return bookingGames;
    }

    public void setBookingGames(List<BookingGame> bookingGames) {
        this.bookingGames = bookingGames;
    }
}
