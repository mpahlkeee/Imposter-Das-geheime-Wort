package de.example.imposter.model;

import java.util.ArrayList;
import java.util.List;

public class GameSession {
    public enum Status {
        PREPARATION, ROLE_REVEAL, RUNNING, FINISHED
    }

    private GameSettings settings;
    private List<Player> players;
    private Word word;
    private Status status;

    public GameSession() {
        this(new GameSettings(), new ArrayList<>(), null, Status.PREPARATION);
    }

    public GameSession(GameSettings settings, List<Player> players, Word word, Status status) {
        this.settings = settings;
        this.players = players;
        this.word = word;
        this.status = status;
    }

    public GameSettings getSettings() {
        return settings;
    }

    public void setSettings(GameSettings settings) {
        this.settings = settings;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Word getWord() {
        return word;
    }

    public void setWord(Word word) {
        this.word = word;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
