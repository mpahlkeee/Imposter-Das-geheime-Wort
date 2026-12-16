package de.example.imposter.model;

public class Player {
    private final String id;
    private String name;
    private boolean imposter;

    public Player(String id, String name) {
        this(id, name, false);
    }

    public Player(String id, String name, boolean imposter) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Spieler-ID fehlt");
        }
        this.id = id;
        this.name = name;
        this.imposter = imposter;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isImposter() {
        return imposter;
    }

    public void setImposter(boolean imposter) {
        this.imposter = imposter;
    }
}
