# Imposter – Das geheime Wort

## Aufteilung unter de.example.imposter

| Person | Eigene Dateien und Aufgaben |
| --- | --- |
| Maja | RegisterActivity.java, später auth/ für Login und Logout, admin/ für Rollen und Pflege von Kategorien, Wörtern und Hinweisen, data/FirestoreWordRepository.java |
| Leonie | game/ für Einstellungen, Namen, zufällige Rollenverteilung, Auswahl des Wortes und einzelne Rollenanzeige |
| Lea | voting/ für Countdown, Rundenende, Erfassung des extern bestimmten Spielers, Gewinnerermittlung, Ergebnis und neue Runde |

Jede Person legt ihre eigenen Activity-Klassen im Java-Paket und XML-Dateien in res/layout an. Für neue Layouts die Präfixe auth_, admin_, game_ und voting_ verwenden. Feature-Pakete entstehen mit der ersten Klasse. Änderungen an MainActivity, Manifest, Gradle, gemeinsamen Ressourcen, model/ und den Schnittstellen in data/ im Team abstimmen.

## Gemeinsame Modelle

- Player(id, name, imposter) hat eine feste ID pro Runde. Leonie vergibt eindeutige IDs wie p1, p2, p3. Namen können gleich sein. Ein lokaler Spieler braucht kein Firebase-Konto.
- GameSettings(playerCount, imposterCount, categoryId, hintsEnabled, durationSeconds). Vor der Übergabe isValid() prüfen. Vorläufig mindestens drei Spieler, mindestens ein Imposter und mindestens ein normaler Spieler, Kategorie erforderlich, positive Dauer.
- Word(id, text, hint, categoryId) hat auch einen leeren Konstruktor und Setter für Firestore.
- GameSession enthält settings, players, word und status. In PREPARATION darf das Wort noch fehlen. ROLE_REVEAL bedeutet Einzelanzeige. RUNNING steht für die gestartete Runde und FINISHED für die beendete Runde.

## Begriffe laden

```java
WordRepository repository = new LocalWordRepository();
repository.loadByCategory("tiere", new WordRepository.Callback() {
    @Override public void onSuccess(List<Word> words) {
        // Bei leerer Liste Kategorie wechseln, sonst hier die Auswahl fortsetzen.
    }

    @Override public void onError(Exception error) {
        // Fehler in der Activity anzeigen.
    }
});
```

Importe aus de.example.imposter.data, de.example.imposter.model.Word und java.util.List.
Lokal liefern tiere und essen je zwei Begriffe. Unbekannte Kategorien liefern eine leere Liste, fehlende IDs einen Fehler. Genau einen Callback auf dem UI-Thread auslösen, wenn die Anfrage von der Activity kommt. Lokal erfolgt er sofort, bei Firestore später. Maja ersetzt später die Implementierung am Ort der Erzeugung und filtert words nach categoryId.

## Navigation und Übergabe

Login oder Registrierung → Startseite → Einstellungen → Rollenanzeige → Spielrunde → externe Abstimmung → Auswahl eines Spielers → Ergebnis → neue Runde. Die Startseite bietet später auch den Admin-Zugang.

Explizite Intents erst nach Anlage und Manifest-Eintrag der Ziel-Activity verwenden. Beispiel für die spätere Übergabe nach der letzten Rollenanzeige (GameActivity als Platzhalter für Leas Klasse):

```java
GameSessionManager.setCurrentSession(session);
startActivity(new Intent(this, GameActivity.class));
```

Leonie prüft vorher die Einstellungen, eindeutige IDs, Anzahl der Spieler und Imposter sowie ein Wort der gewählten Kategorie. Status bleibt ROLE_REVEAL bis Lea die Runde startet. Lea holt die gleiche Instanz in onCreate:

```java
GameSession session = GameSessionManager.getCurrentSession();
if (session == null) {
    finish();
    return;
}
```

Bei Prozessende geht die Runde verloren. Bei fehlender Runde zurück zur Vorbereitung navigieren, sobald diese existiert. Beim Start RUNNING setzen, am Rundenende FINISHED. Nach der Abstimmung außerhalb der App nur die gewählte Spieler-ID erfassen. Keine Stimmen speichern. Erst nach der Auswertung für eine neue Runde GameSessionManager.reset() aufrufen.

Für Leas isolierten Test direkt mit `GameSession session = DemoSession.create();` arbeiten oder die Instanz vor einem Activity-Wechsel im Manager ablegen. Jede Demo erzeugt eine neue laufende Runde mit 120 Sekunden. Kim (p2) ist Imposter, Alex und Sam sind normale Spieler. Keine automatische Demo im App-Start.

## Vorgeschlagenes Firestore-Format

| Dokument | Felder |
| --- | --- |
| users/{userId} | ID entspricht der Auth-UID, displayName (String), role (String, user oder admin) |
| categories/{categoryId} | name (String) |
| words/{wordId} | text, hint und categoryId (Strings), leerer Hinweis als leerer String |

Beim Lesen mit toObject(Word.class) anschließend setId(snapshot.getId()) aufrufen. Beim Schreiben nur die drei Felder speichern. Keine Passwörter speichern. Maja muss Schreibrechte und Rollen serverseitig absichern, insbesondere die Selbstvergabe der Adminrolle ausschließen.

## Optionaler Verbindungstest

Nur bei autorisiertem Testzugriff in src/androidTest die Konstante ENABLED in FirestoreConnectionTest kurz auf true setzen. In Android Studio nur diese Testmethode auf einem Gerät oder Emulator starten und danach wieder deaktivieren. Der Test liest einmal `tests/connection` mit `Source.SERVER`. Auch ein fehlendes Dokument bestätigt bei erlaubtem Lesezugriff eine Serverantwort. Der Test schreibt keine Daten. Bei verweigertem Zugriff Anmeldung und Berechtigungen prüfen. Keine Regeln öffnen.

## Lernmaterial

Michael Kipp erläutert [explizite Intents und Activity-Wechsel](https://michaelkipp.de/android/intents.html). Die Firebase-Dokumentation beschreibt die [Android-Einrichtung](https://firebase.google.com/docs/android/setup), [Authentication](https://firebase.google.com/docs/auth/android/start) und [Lesezugriffe in Firestore](https://firebase.google.com/docs/firestore/query-data/get-data).
