package de.example.imposter.data;

import de.example.imposter.model.GameSession;

// Nur im laufenden App-Prozess verfügbar. Nach Prozessende ist die Runde verloren.
public final class GameSessionManager {
    private static GameSession currentSession;

    private GameSessionManager() {
    }

    public static void setCurrentSession(GameSession session) {
        currentSession = session;
    }

    // Ohne aktive Runde wird null zurückgegeben.
    public static GameSession getCurrentSession() {
        return currentSession;
    }

    public static void reset() {
        currentSession = null;
    }
}
