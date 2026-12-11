package com.example.gomovie;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Random;

public class cart extends AppCompatActivity {

    private ImageButton back1;
    private Button btnpay;
    private ListView listview;

    private ArrayList<String> displayList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        back1 = findViewById(R.id.back1);
        btnpay = findViewById(R.id.btnpay);
        listview = findViewById(R.id.listview);

        // Retour vers la page principale
        back1.setOnClickListener(view -> {
            Intent intent = new Intent(cart.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Initialiser la liste
        displayList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayList
        );

        listview.setAdapter(adapter);

        // Afficher les réservations
        displayReservations();

        // Bouton de paiement
        btnpay.setOnClickListener(view -> {

            if (displayList.isEmpty()) {

                Toast.makeText(
                        cart.this,
                        "Votre panier est vide !",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                // Générer le code de réservation
                String reservationCode = generateReservationCode();

                // Ouvrir la page de paiement
                Intent intent = new Intent(cart.this, paiement.class);

                intent.putExtra("RESERVATION_CODE", reservationCode);

                startActivity(intent);
            }
        });
    }

    // Récupérer les réservations enregistrées
    private void displayReservations() {

        SharedPreferences preferences = getSharedPreferences(
                "GoMovieReservations",
                MODE_PRIVATE
        );

        String savedData = preferences.getString("reservations", "[]");

        try {

            JSONArray reservations = new JSONArray(savedData);

            for (int i = 0; i < reservations.length(); i++) {

                JSONObject reservation = reservations.getJSONObject(i);

                String movie = reservation.getString("movie");
                String time = reservation.getString("time");

                String item = "🎬 " + movie
                        + "\n🕒 Heure : " + time;

                displayList.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Actualiser l'affichage
        adapter.notifyDataSetChanged();

        // Message si le panier est vide
        if (displayList.isEmpty()) {

            Toast.makeText(
                    this,
                    "Aucune réservation pour le moment",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // Générer un code de réservation de 8 caractères
    private String generateReservationCode() {

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        StringBuilder code = new StringBuilder();

        Random random = new Random();

        for (int i = 0; i < 8; i++) {

            code.append(
                    chars.charAt(random.nextInt(chars.length()))
            );
        }

        return code.toString();
    }

    // Actualiser le panier lorsqu'on revient sur cette page
    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            displayList.clear();
            displayReservations();
        }
    }
}
