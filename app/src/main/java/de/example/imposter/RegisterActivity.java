package de.example.imposter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        auth = FirebaseAuth.getInstance();

        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> {

            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Bitte alle Felder ausfüllen",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this, task -> {

                        if (task.isSuccessful()) {
                            Toast.makeText(this,
                                    "Registrierung erfolgreich",
                                    Toast.LENGTH_SHORT).show();

                            finish();

                        } else {
                            Toast.makeText(this,
                                    "Registrierung fehlgeschlagen: "
                                            + (task.getException() != null
                                            ? task.getException().getMessage()
                                            : "Unbekannter Fehler"),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}