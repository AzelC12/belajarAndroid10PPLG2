package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailListSiswa extends AppCompatActivity {

    TextView DetailSiswa;
    TextView Nama1;
    TextView Absen1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_list_siswa);

        DetailSiswa = findViewById(R.id.DetailSiswa);
        Nama1 = findViewById(R.id.Nama1);
        Absen1 = findViewById(R.id.Absen1);

        String nama = getIntent().getStringExtra("nama");
        String absen = getIntent().getStringExtra("absen");
        String detail = getIntent().getStringExtra("detail");

        DetailSiswa.setText(detail);
        Nama1.setText(nama);
        Absen1.setText(absen);

    }
}