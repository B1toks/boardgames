package com.boardgames;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 * Складений первинний ключ таблиці booking_game: (booking_number, game_id).
 */
@Embeddable
public class BookingGameId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "booking_number")
    private int bookingNumber;

    @Column(name = "game_id")
    private int gameId;

    public BookingGameId() {
    }

    public BookingGameId(int bookingNumber, int gameId) {
        this.bookingNumber = bookingNumber;
        this.gameId = gameId;
    }

    public int getBookingNumber() {
        return bookingNumber;
    }

    public int getGameId() {
        return gameId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookingGameId)) return false;
        BookingGameId that = (BookingGameId) o;
        return bookingNumber == that.bookingNumber && gameId == that.gameId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingNumber, gameId);
    }
}
