
package com.example.gomovie;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class profil extends AppCompatActivity {

    private ImageButton back;
    private TextView textname, textemail;
    private DataBaseHelper dbHelper;
    private Button logoutbtn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profil);

        textname = findViewById(R.id.textname);
        textemail = findViewById(R.id.textemail);
        back = findViewById(R.id.back);
        logoutbtn = findViewById(R.id.logoutbtn);

        dbHelper = new DataBaseHelper(this);

        displayUserInfo();

        // Retour à l'accueil
        back.setOnClickListener(view -> {
            startActivity(new Intent(profil.this, MainActivity.class));
            finish();
        });

        // Déconnexion
        logoutbtn.setOnClickListener(v -> {

            // Supprimer les informations de la session
            SharedPreferences preferences = getSharedPreferences(
                    "UserSession",
                    MODE_PRIVATE
            );

            preferences.edit().clear().apply();

            Intent intent = new Intent(profil.this, LoginActivity.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);

            Toast.makeText(
                    profil.this,
                    "Déconnexion réussie",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void displayUserInfo() {

        SharedPreferences preferences = getSharedPreferences(
                "UserSession",
                MODE_PRIVATE
        );

        // Récupérer l'email de l'utilisateur connecté
        String email = preferences.getString("userEmail", null);

        if (email == null) {
            Toast.makeText(
                    this,
                    "Aucun utilisateur connecté",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        // Récupérer uniquement cet utilisateur
        Cursor cursor = dbHelper.getUserByEmail(email);

        if (cursor != null) {

            if (cursor.moveToFirst()) {

                int nameIndex = cursor.getColumnIndex(
                        DataBaseHelper.COLUMN_USERNAME
                );

                int emailIndex = cursor.getColumnIndex(
                        DataBaseHelper.COLUMN_EMAIL
                );

                if (nameIndex != -1 && emailIndex != -1) {

                    String name = cursor.getString(nameIndex);
                    String userEmail = cursor.getString(emailIndex);

                    textname.setText(name);
                    textemail.setText(userEmail);

                } else {
                    Log.e("ProfileActivity", "Colonnes introuvables");
                }

            } else {
                Toast.makeText(
                        this,
                        "Utilisateur introuvable",
                        Toast.LENGTH_SHORT
                ).show();
            }

            cursor.close();
        }
    }
}
