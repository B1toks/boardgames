package com.boardgames;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity-клас таблиці publisher (видавець гри).
 * Одному видавцю відповідає багато ігор (зв'язок 1:N з {@link Game}).
 */
@Entity
@Table(name = "publisher",
       uniqueConstraints = @UniqueConstraint(name = "publisher_publisher_name_key", columnNames = "publisher_name"))
public class Publisher {
    @Id
    @Column(name = "publisher_id")
    private int publisherId;

    @Column(name = "publisher_name", length = 100, nullable = false)
    private String publisherName;

    @Column(name = "city", length = 100, nullable = false)
    private String city;

    @OneToMany(mappedBy = "publisher")
    private List<Game> games = new ArrayList<>();

    public Publisher() {
    }

    public Publisher(int publisherId, String publisherName, String city) {
        this.publisherId = publisherId;
        this.publisherName = publisherName;
        this.city = city;
    }

    // Getters and Setters
    public int getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(int publisherId) {
        this.publisherId = publisherId;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }
}
