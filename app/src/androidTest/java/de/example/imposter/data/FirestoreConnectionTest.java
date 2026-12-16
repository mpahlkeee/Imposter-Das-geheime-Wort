package de.example.imposter.data;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Source;

import org.junit.Assume;
import org.junit.Test;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FirestoreConnectionTest {
    // Nur für einen bewussten Testlauf lokal aktivieren.
    private static final boolean ENABLED = false;

    @Test
    public void readFromServer() throws InterruptedException {
        Assume.assumeTrue("Firestore-Test deaktiviert", ENABLED);
        DocumentReference doc = FirebaseFirestore.getInstance().document("tests/connection");
        try {
            DocumentSnapshot result = Tasks.await(doc.get(Source.SERVER), 30, TimeUnit.SECONDS);
            // Auch ein fehlendes Dokument ist eine gültige Serverantwort.
            assertNotNull(result);
            System.out.println("Firestore-Test erfolgreich für " + doc.getPath());
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof FirebaseFirestoreException
                    && ((FirebaseFirestoreException) cause).getCode()
                    == FirebaseFirestoreException.Code.PERMISSION_DENIED) {
                fail("Server-Lesezugriff verweigert für " + doc.getPath()
                        + ". Anmeldung und Firestore-Berechtigungen prüfen.");
            }
            throw new AssertionError("Server-Lesezugriff fehlgeschlagen für " + doc.getPath(), cause);
        } catch (TimeoutException e) {
            throw new AssertionError("Server-Lesezugriff nach 30 Sekunden ohne Antwort für " + doc.getPath(), e);
        }
    }
}
