
package com.example.gomovie;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private Button loginBtn;
    private TextView forgetpss;
    private TextView register;
    private EditText userEdt, passEdt;

    private DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userEdt = findViewById(R.id.userEdt);
        passEdt = findViewById(R.id.passEdt);
        loginBtn = findViewById(R.id.loginBtn);

        forgetpss = findViewById(R.id.forgetpss);
        register = findViewById(R.id.register);

        dbHelper = new DataBaseHelper(this);

        // Connexion
        loginBtn.setOnClickListener(view -> {

            String email = userEdt.getText().toString().trim();
            String psw = passEdt.getText().toString().trim();

            if (email.isEmpty() || psw.isEmpty()) {
                Toast.makeText(
                        LoginActivity.this,
                        "Enter your email and password",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            boolean userExists = dbHelper.checkUser(email, psw);

            if (userExists) {

                // Enregistrer l'email de l'utilisateur connecté
                SharedPreferences preferences = getSharedPreferences(
                        "UserSession",
                        MODE_PRIVATE
                );

                preferences.edit()
                        .putString("userEmail", email)
                        .apply();

                Toast.makeText(
                        LoginActivity.this,
                        "Welcome!",
                        Toast.LENGTH_SHORT
                ).show();

                // Ouvrir la page principale
                Intent intent = new Intent(
                        LoginActivity.this,
                        MainActivity.class
                );

                startActivity(intent);
                finish();

            } else {

                Toast.makeText(
                        LoginActivity.this,
                        "Verify your email and password!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Mot de passe oublié
        forgetpss.setOnClickListener(view ->
                startActivity(new Intent(
                        LoginActivity.this,
                        forget_pass.class
                ))
        );

        // Inscription
        register.setOnClickListener(view ->
                startActivity(new Intent(
                        LoginActivity.this,
                        register.class
                ))
        );
    }
}
