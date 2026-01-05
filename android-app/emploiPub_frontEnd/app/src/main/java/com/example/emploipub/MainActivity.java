package com.example.emploipub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.emploipub.activities.CandidaturesActivity;
import com.example.emploipub.activities.FavoriteActivity;
import com.example.emploipub.activities.LoginActivity;
import com.example.emploipub.activities.NotificationsActivity;
import com.example.emploipub.activities.OffresActivity;
import com.example.emploipub.activities.RegisterActivity;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button btnGoToRegister, btnGoToLogin,btnGoToOffres;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGoToRegister = findViewById(R.id.btnRegister);
        btnGoToLogin = findViewById(R.id.btnLogin);

        btnGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        btnGoToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
        });
        btnGoToOffres = findViewById(R.id.btnOffres);

        btnGoToOffres.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, OffresActivity.class);
            startActivity(intent);
        });
        Button btnFavorites = findViewById(R.id.btnFavorites);

        btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoriteActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnNotifications).setOnClickListener(v ->
                startActivity(new Intent(this, NotificationsActivity.class))
        );
        Button btnCandidatures = findViewById(R.id.btnCandidatures);
        btnCandidatures.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CandidaturesActivity.class));
        });

    }
}
