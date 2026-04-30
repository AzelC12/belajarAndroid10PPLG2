package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Skeleton extends AppCompatActivity {

    TextView tvUsername;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skeleton);

        tvUsername = findViewById(R.id.tvUsername);
        btnLogout = findViewById(R.id.btnLogout);

        // codingan buat ambil data dari sharedpreference
        SharedPreferences prefs = getSharedPreferences("LoginPrefs", MODE_PRIVATE);
        String username = prefs.getString("username", "Guest");

        // Tampilkan ke TextView
        tvUsername.setText("Halo, " + username);

        // codingan buat log out
        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear(); // hapus semua data
            editor.apply();

            // codingan buat balik ke login
            Intent intent = new Intent(Skeleton.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}