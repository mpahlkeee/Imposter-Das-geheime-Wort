package de.example.imposter.data;

import java.util.List;

import de.example.imposter.model.Word;

public interface WordRepository {
    interface Callback {
        void onSuccess(List<Word> words);
        void onError(Exception error);
    }

    // Genau ein Rückruf, eventuell erst nach der Rückkehr aus dieser Methode.
    void loadByCategory(String categoryId, Callback callback);
}
