package com.boardgames;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import org.hibernate.annotations.Check;

/**
 * Entity-клас таблиці game (видання настільної гри в каталозі).
 * <ul>
 *   <li>N:1 з {@link Publisher} — у гри один видавець (зовнішній ключ publisher_id);</li>
 *   <li>1:N з {@link GameMechanic} — у гри кілька механік;</li>
 *   <li>1:N з {@link BookingGame} — гру бронюють у різних бронюваннях.</li>
 * </ul>
 */
@Entity
@Table(name = "game",
       uniqueConstraints = @UniqueConstraint(name = "game_title_key", columnNames = "title"))
@Check(constraints = "min_age >= 0")
public class Game {
    @Id
    @Column(name = "game_id")
    private int gameId;

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "min_age", nullable = false)
    private int minAge;

    @ManyToOne(optional = false)
    @JoinColumn(name = "publisher_id", nullable = false,
                foreignKey = @ForeignKey(name = "game_publisher_id_fkey"))
    private Publisher publisher;

    @OneToMany(mappedBy = "game")
    private List<GameMechanic> gameMechanics = new ArrayList<>();

    @OneToMany(mappedBy = "game")
    private List<BookingGame> bookingGames = new ArrayList<>();

    public Game() {
    }

    public Game(int gameId, String title, int minAge, Publisher publisher) {
        this.gameId = gameId;
        this.title = title;
        this.minAge = minAge;
        this.publisher = publisher;
    }

    // Getters and Setters
    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public void setPublisher(Publisher publisher) {
        this.publisher = publisher;
    }

    public List<GameMechanic> getGameMechanics() {
        return gameMechanics;
    }

    public void setGameMechanics(List<GameMechanic> gameMechanics) {
        this.gameMechanics = gameMechanics;
    }

    public List<BookingGame> getBookingGames() {
        return bookingGames;
    }

    public void setBookingGames(List<BookingGame> bookingGames) {
        this.bookingGames = bookingGames;
    }
}
