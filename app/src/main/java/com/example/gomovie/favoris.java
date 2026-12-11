
package com.example.gomovie;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;

import java.util.ArrayList;

public class favoris extends AppCompatActivity {

    private ImageButton back1;
    private ListView favorite;

    private ArrayList<String> favoriteList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_favoris);

        back1 = findViewById(R.id.back1);
        favorite = findViewById(R.id.favorite);

        back1.setOnClickListener(view -> {
            Intent intent = new Intent(favoris.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        favoriteList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                favoriteList
        );

        favorite.setAdapter(adapter);

        loadFavorites();
    }

    // Charger les films favoris
    private void loadFavorites() {

        SharedPreferences preferences = getSharedPreferences(
                "GoMovieFavorites",
                MODE_PRIVATE
        );

        String savedData = preferences.getString("favorites", "[]");

        favoriteList.clear();

        try {
            JSONArray favorites = new JSONArray(savedData);

            for (int i = 0; i < favorites.length(); i++) {
                favoriteList.add(favorites.getString(i));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        adapter.notifyDataSetChanged();

        if (favoriteList.isEmpty()) {
            Toast.makeText(
                    this,
                    "Aucun film dans les favoris",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            loadFavorites();
        }
    }
}
