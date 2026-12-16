package de.example.imposter.data;

import java.util.ArrayList;
import java.util.List;

import de.example.imposter.model.GameSession;
import de.example.imposter.model.GameSettings;
import de.example.imposter.model.Player;
import de.example.imposter.model.Word;

public final class DemoSession {
    private DemoSession() {
    }

    public static GameSession create() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("p1", "Alex"));
        players.add(new Player("p2", "Kim", true));
        players.add(new Player("p3", "Sam"));
        GameSettings settings = new GameSettings(3, 1, "tiere", true, 120);
        Word word = new Word("t1", "Pinguin", "Eis", "tiere");
        return new GameSession(settings, players, word, GameSession.Status.RUNNING);
    }
}
