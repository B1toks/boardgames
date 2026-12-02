package com.boardgames;

import javax.persistence.*;

/**
 * Entity-клас таблиці game_mechanic — таблиця зв'язку «багато до багатьох» між {@link Game} і {@link Mechanic}.
 * Первинний ключ складений: (game_id, mechanic_id); кожна його частина є зовнішнім ключем.
 */
@Entity
@Table(name = "game_mechanic")
public class GameMechanic {
    @EmbeddedId
    private GameMechanicId id;

    @ManyToOne(optional = false)
    @MapsId("gameId")
    @JoinColumn(name = "game_id", foreignKey = @ForeignKey(name = "game_mechanic_game_id_fkey"))
    private Game game;

    @ManyToOne(optional = false)
    @MapsId("mechanicId")
    @JoinColumn(name = "mechanic_id", foreignKey = @ForeignKey(name = "game_mechanic_mechanic_id_fkey"))
    private Mechanic mechanic;

    public GameMechanic() {
    }

    public GameMechanic(Game game, Mechanic mechanic) {
        this.id = new GameMechanicId(game.getGameId(), mechanic.getMechanicId());
        this.game = game;
        this.mechanic = mechanic;
    }

    // Getters and Setters
    public GameMechanicId getId() {
        return id;
    }

    public void setId(GameMechanicId id) {
        this.id = id;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Mechanic getMechanic() {
        return mechanic;
    }

    public void setMechanic(Mechanic mechanic) {
        this.mechanic = mechanic;
    }
}
