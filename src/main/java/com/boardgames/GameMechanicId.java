package com.boardgames;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 * Складений первинний ключ таблиці game_mechanic: (game_id, mechanic_id).
 */
@Embeddable
public class GameMechanicId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "game_id")
    private int gameId;

    @Column(name = "mechanic_id")
    private int mechanicId;

    public GameMechanicId() {
    }

    public GameMechanicId(int gameId, int mechanicId) {
        this.gameId = gameId;
        this.mechanicId = mechanicId;
    }

    public int getGameId() {
        return gameId;
    }

    public int getMechanicId() {
        return mechanicId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GameMechanicId)) return false;
        GameMechanicId that = (GameMechanicId) o;
        return gameId == that.gameId && mechanicId == that.mechanicId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(gameId, mechanicId);
    }
}
