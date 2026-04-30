package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_Kalkulator_Aritmatika extends AppCompatActivity {

    TextView tvUsernameLogin;

    EditText edAngka1;
    EditText edAngka2;
    Button btnTambah;
    Button btnKurang;
    Button btnKali;
    Button btnBagi;
    Button btnBersihkan;
    TextView txtHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kalkulator_aritmatika);

        tvUsernameLogin = (TextView)findViewById(R.id.tvUsernameLogin);

        String username = getIntent().getStringExtra("namauser");

        tvUsernameLogin.setText("Welcome : "+username);

        edAngka1 = (EditText) findViewById(R.id.edAngka1);
        edAngka2 = (EditText) findViewById(R.id.edAngka2);
        btnTambah = (Button) findViewById(R.id.btnTambah);
        btnKurang = (Button) findViewById(R.id.btnKurang);
        btnKali = (Button) findViewById(R.id.btnKali);
        btnBagi = (Button) findViewById(R.id.btnBagi);
        txtHasil = (TextView) findViewById(R.id.txtHasil);
        btnBersihkan = (Button) findViewById(R.id.btnBersihkan);

        btnTambah.setOnClickListener(v -> {
            int a = Integer.parseInt(edAngka1.getText().toString());
            int b = Integer.parseInt(edAngka2.getText().toString());
            txtHasil.setText("Hasil : " + (a + b));
        });

        btnKurang.setOnClickListener(v -> {
            int a = Integer.parseInt(edAngka1.getText().toString());
            int b = Integer.parseInt(edAngka2.getText().toString());
            txtHasil.setText("Hasil : " + (a - b));
        });

        btnKali.setOnClickListener(v -> {
            int a = Integer.parseInt(edAngka1.getText().toString());
            int b = Integer.parseInt(edAngka2.getText().toString());
            txtHasil.setText("Hasil : " + (a * b));
        });

        btnBagi.setOnClickListener(v -> {
            int a = Integer.parseInt(edAngka1.getText().toString());
            int b = Integer.parseInt(edAngka2.getText().toString());
            if (b == 0) {
                txtHasil.setText("Tidak bisa dibagi 0");
            } else {
                txtHasil.setText("Hasil : " + ((double)a / b));
            }
        });

        btnBersihkan.setOnClickListener(v -> {
            edAngka1.setText("");
            edAngka2.setText("");
            txtHasil.setText("Hasil : ");
        });
    }
}
