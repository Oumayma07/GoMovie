
package com.example.gomovie;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class paiement extends AppCompatActivity {

    private ImageButton back1;
    private Button save;
    private EditText name, email, tel, adress;
    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paiement);

        TextView codeTextView = findViewById(R.id.tot);

        String reservationCode = getIntent().getStringExtra("RESERVATION_CODE");

        if (reservationCode != null) {
            codeTextView.setText("Reservation code : " + reservationCode);
        }

        back1 = findViewById(R.id.back1);
        save = findViewById(R.id.save);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        tel = findViewById(R.id.tel);
        adress = findViewById(R.id.adress);

        dbHelper = new DataBaseHelper(this);

        // Retour à l'accueil
        back1.setOnClickListener(view -> {
            Intent intent = new Intent(paiement.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Enregistrer le paiement
        save.setOnClickListener(view -> {

            String username = name.getText().toString().trim();
            String userEmail = email.getText().toString().trim();
            String userTel = tel.getText().toString().trim();
            String userAdress = adress.getText().toString().trim();

            // Vérifier les champs
            if (username.isEmpty() || userEmail.isEmpty()
                    || userTel.isEmpty() || userAdress.isEmpty()) {

                Toast.makeText(
                        paiement.this,
                        "Enter your information!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Enregistrer les informations dans la base de données
            boolean filmCreated = dbHelper.addFilm(
                    username,
                    userEmail,
                    userTel,
                    userAdress
            );

            if (filmCreated) {

                // Vider le panier après paiement réussi
                SharedPreferences preferences = getSharedPreferences(
                        "GoMovieReservations",
                        MODE_PRIVATE
                );

                preferences.edit()
                        .remove("reservations")
                        .apply();

                Toast.makeText(
                        paiement.this,
                        "Reservation Done! Your cart is now empty.",
                        Toast.LENGTH_LONG
                ).show();

                // Retour à l'accueil
                Intent intent = new Intent(
                        paiement.this,
                        MainActivity.class
                );

                intent.setFlags(
                        Intent.FLAG_ACTIVITY_NEW_TASK |
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                );

                startActivity(intent);

            } else {

                Toast.makeText(
                        paiement.this,
                        "Reservation failed!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
