package com.boardgames;

import javax.persistence.*;

import org.hibernate.annotations.Check;

/**
 * Entity-клас таблиці booking_game (гра в бронюванні) — таблиця зв'язку «багато до багатьох»
 * між {@link Booking} і {@link Game} з власним атрибутом players_count (кількість гравців).
 * Первинний ключ складений: (booking_number, game_id).
 */
@Entity
@Table(name = "booking_game")
@Check(constraints = "players_count > 0")
public class BookingGame {
    @EmbeddedId
    private BookingGameId id;

    @ManyToOne(optional = false)
    @MapsId("bookingNumber")
    @JoinColumn(name = "booking_number", foreignKey = @ForeignKey(name = "booking_game_booking_number_fkey"))
    private Booking booking;

    @ManyToOne(optional = false)
    @MapsId("gameId")
    @JoinColumn(name = "game_id", foreignKey = @ForeignKey(name = "booking_game_game_id_fkey"))
    private Game game;

    @Column(name = "players_count", nullable = false)
    private int playersCount;

    public BookingGame() {
    }

    public BookingGame(Booking booking, Game game, int playersCount) {
        this.id = new BookingGameId(booking.getBookingNumber(), game.getGameId());
        this.booking = booking;
        this.game = game;
        this.playersCount = playersCount;
    }

    // Getters and Setters
    public BookingGameId getId() {
        return id;
    }

    public void setId(BookingGameId id) {
        this.id = id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public int getPlayersCount() {
        return playersCount;
    }

    public void setPlayersCount(int playersCount) {
        this.playersCount = playersCount;
    }
}
