
package com.example.gomovie;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class cart1 extends AppCompatActivity {

    private ImageButton back1;
    private VideoView myVideoView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart1);

        back1 = findViewById(R.id.back1);
        myVideoView = findViewById(R.id.myVideoView);

        // Retour vers la page principale
        back1.setOnClickListener(view -> {
            Intent intent = new Intent(cart1.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Lecture de la vidéo Popeye
        Uri videoUri = Uri.parse(
                "android.resource://" + getPackageName() + "/" + R.raw.popeye
        );

        myVideoView.setVideoURI(videoUri);

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(myVideoView);

        myVideoView.setMediaController(mediaController);

        myVideoView.start();
    }
}
