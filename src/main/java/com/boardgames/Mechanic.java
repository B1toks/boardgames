package com.boardgames;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Entity-клас таблиці mechanic (довідник механік настільних ігор).
 * Механіка трапляється в різних іграх через таблицю зв'язку {@link GameMechanic}.
 */
@Entity
@Table(name = "mechanic",
       uniqueConstraints = @UniqueConstraint(name = "mechanic_mechanic_name_key", columnNames = "mechanic_name"))
public class Mechanic {
    @Id
    @Column(name = "mechanic_id")
    private int mechanicId;

    @Column(name = "mechanic_name", length = 100, nullable = false)
    private String mechanicName;

    @OneToMany(mappedBy = "mechanic")
    private List<GameMechanic> gameMechanics = new ArrayList<>();

    public Mechanic() {
    }

    public Mechanic(int mechanicId, String mechanicName) {
        this.mechanicId = mechanicId;
        this.mechanicName = mechanicName;
    }

    // Getters and Setters
    public int getMechanicId() {
        return mechanicId;
    }

    public void setMechanicId(int mechanicId) {
        this.mechanicId = mechanicId;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public void setMechanicName(String mechanicName) {
        this.mechanicName = mechanicName;
    }

    public List<GameMechanic> getGameMechanics() {
        return gameMechanics;
    }

    public void setGameMechanics(List<GameMechanic> gameMechanics) {
        this.gameMechanics = gameMechanics;
    }
}
