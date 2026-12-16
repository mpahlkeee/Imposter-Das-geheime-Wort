package de.example.imposter.data;

import java.util.ArrayList;
import java.util.List;

import de.example.imposter.model.Word;

public class LocalWordRepository implements WordRepository {
    @Override
    public void loadByCategory(String categoryId, Callback callback) {
        if (categoryId == null || categoryId.trim().isEmpty()) {
            callback.onError(new IllegalArgumentException("Kategorie fehlt"));
            return;
        }

        List<Word> words = new ArrayList<>();
        if ("tiere".equals(categoryId)) {
            words.add(new Word("t1", "Pinguin", "Eis", categoryId));
            words.add(new Word("t2", "Elefant", "Rüssel", categoryId));
        } else if ("essen".equals(categoryId)) {
            words.add(new Word("e1", "Pizza", "Ofen", categoryId));
            words.add(new Word("e2", "Apfel", "Baum", categoryId));
        }
        callback.onSuccess(words);
    }
}
