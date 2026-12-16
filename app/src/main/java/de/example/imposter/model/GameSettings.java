package de.example.imposter.model;

public class GameSettings {
    private int playerCount;
    private int imposterCount;
    private String categoryId;
    private boolean hintsEnabled;
    private int durationSeconds;

    public GameSettings() {
    }

    public GameSettings(int playerCount, int imposterCount, String categoryId,
                        boolean hintsEnabled, int durationSeconds) {
        this.playerCount = playerCount;
        this.imposterCount = imposterCount;
        this.categoryId = categoryId;
        this.hintsEnabled = hintsEnabled;
        this.durationSeconds = durationSeconds;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public void setPlayerCount(int playerCount) {
        this.playerCount = playerCount;
    }

    public int getImposterCount() {
        return imposterCount;
    }

    public void setImposterCount(int imposterCount) {
        this.imposterCount = imposterCount;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public boolean isHintsEnabled() {
        return hintsEnabled;
    }

    public void setHintsEnabled(boolean hintsEnabled) {
        this.hintsEnabled = hintsEnabled;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public boolean isValid() {
        return playerCount >= 3 && imposterCount >= 1 && imposterCount < playerCount
                && categoryId != null && !categoryId.trim().isEmpty()
                && durationSeconds > 0;
    }
}
