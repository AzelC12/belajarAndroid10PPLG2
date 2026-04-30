package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailGame extends AppCompatActivity {

    TextView DetailGame;
    TextView Deskripsi;
    ImageView imgGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_game);

        DetailGame = findViewById(R.id.DetailGame);
        Deskripsi = findViewById(R.id.Deskripsi);
        imgGame = findViewById(R.id.imgGame);

        String namaGame = getIntent().getStringExtra("namaGame");
        int imgGame1 = getIntent().getIntExtra("imgGame",0);
        String detailGame1 = getIntent().getStringExtra("detailGame1");

        DetailGame.setText(namaGame);
        Deskripsi.setText(detailGame1);
        imgGame.setImageResource(imgGame1);

    }
}