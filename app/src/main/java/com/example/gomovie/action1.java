package com.example.gomovie;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

public class action1 extends AppCompatActivity {

    private ImageButton back1;
    private Button res1, time1, time2, time3;
    private VideoView myVideoView;

    // Film affiché dans cette activité
    private final String movieTitle = "Film 578";

    // Heure choisie par l'utilisateur
    private String selectedTime = "";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_action1);

        back1 = findViewById(R.id.back1);
        res1 = findViewById(R.id.res1);

        time1 = findViewById(R.id.time1);
        time2 = findViewById(R.id.time2);
        time3 = findViewById(R.id.time3);

        myVideoView = findViewById(R.id.myVideoView);

        // Retour à la catégorie Action
        back1.setOnClickListener(view -> {
            Intent intent = new Intent(action1.this, action.class);
            startActivity(intent);
            finish();
        });

        // Sélection des horaires
        time1.setOnClickListener(view -> selectTime(time1, "15h30"));
        time2.setOnClickListener(view -> selectTime(time2, "17h30"));
        time3.setOnClickListener(view -> selectTime(time3, "20h30"));

        // Enregistrer la réservation
        res1.setOnClickListener(view -> {

            if (selectedTime.isEmpty()) {
                Toast.makeText(
                        action1.this,
                        "Veuillez sélectionner une heure !",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            saveReservation(movieTitle, selectedTime);

            Toast.makeText(
                    action1.this,
                    "Réservation ajoutée avec succès !",
                    Toast.LENGTH_SHORT
            ).show();

            // Ouvrir la page des réservations
            Intent intent = new Intent(action1.this, cart.class);
            startActivity(intent);
        });

        // Lecture de la vidéo
        Uri videoUri = Uri.parse(
                "android.resource://" + getPackageName() + "/" + R.raw.film578
        );

        myVideoView.setVideoURI(videoUri);

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(myVideoView);
        myVideoView.setMediaController(mediaController);

        myVideoView.start();
    }

    // Sélectionner une seule heure à la fois
    private void selectTime(Button selectedButton, String time) {

        selectedTime = time;

        // Réinitialiser les trois boutons
        time1.setBackgroundResource(R.drawable.buttoncolor);
        time2.setBackgroundResource(R.drawable.buttoncolor);
        time3.setBackgroundResource(R.drawable.buttoncolor);

        // Colorer le bouton sélectionné
        selectedButton.setBackgroundColor(
                getResources().getColor(R.color.gg)
        );
    }

    // Enregistrer le film et l'heure dans SharedPreferences
    private void saveReservation(String movie, String time) {

        SharedPreferences preferences =
                getSharedPreferences("GoMovieReservations", MODE_PRIVATE);

        String savedData = preferences.getString("reservations", "[]");

        try {
            JSONArray reservations = new JSONArray(savedData);

            JSONObject reservation = new JSONObject();
            reservation.put("movie", movie);
            reservation.put("time", time);

            reservations.put(reservation);

            preferences.edit()
                    .putString("reservations", reservations.toString())
                    .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
