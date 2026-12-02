package com.boardgames;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity-клас таблиці visitor (відвідувач пункту прокату).
 * Один відвідувач може мати багато бронювань (зв'язок 1:N з {@link Booking}).
 */
@Entity
@Table(name = "visitor",
       uniqueConstraints = @UniqueConstraint(name = "visitor_full_name_key", columnNames = "full_name"))
public class Visitor {
    @Id
    @Column(name = "visitor_id")
    private int visitorId;

    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @OneToMany(mappedBy = "visitor")
    private List<Booking> bookings = new ArrayList<>();

    public Visitor() {
    }

    public Visitor(int visitorId, String fullName) {
        this.visitorId = visitorId;
        this.fullName = fullName;
    }

    // Getters and Setters
    public int getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(int visitorId) {
        this.visitorId = visitorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
}
