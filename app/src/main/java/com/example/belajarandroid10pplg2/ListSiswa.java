package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListSiswa extends AppCompatActivity {

    RecyclerView rvListSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_siswa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvListSiswa = (RecyclerView) findViewById(R.id.rvListSiswa);
        //membuat arrayList menggunakan SiswaModel
        ArrayList<SiswaModel> listSiswa = new ArrayList<>();

        SiswaModel siswa1 = new SiswaModel("Albay","1","Kudus", R.drawable.ayano, "Detail Info Albay");
        SiswaModel siswa2 = new SiswaModel("Abdillah","2","Ngembal", R.drawable.ayano, "Detail Info Abdillah");
        SiswaModel siswa3 = new SiswaModel("Devo","9","Kudus", R.drawable.ayano, "Detail Info Devo");
        SiswaModel siswa4 = new SiswaModel("Tawfiq","31","Kudus", R.drawable.ayano, "Detail Info Tawfiq");
        SiswaModel siswa5 = new SiswaModel("Haqi","5","Kudus", R.drawable.ayano, "Detail Info Haqi");
        SiswaModel siswa6 = new SiswaModel("Timothy","21","Kudus", R.drawable.ayano, "detail Info Timothy");
        SiswaModel siswa7 = new SiswaModel("Dani","28","Gondangmanis", R.drawable.ayano, "Detail Info Dani");
        SiswaModel siswa8 = new SiswaModel("Rafif","26","Kudus", R.drawable.ayano, "Detail Info Rafif");
        SiswaModel siswa9 = new SiswaModel("Bhisma","6","Jakarta Selatan", R.drawable.ayano, "Detail Info Bhisma");
        SiswaModel siswa10 = new SiswaModel("Diwa","8","Cepu", R.drawable.ayano, "Detail Info Diwa");

        listSiswa.add(siswa1);
        listSiswa.add(siswa2);
        listSiswa.add(siswa3);
        listSiswa.add(siswa4);
        listSiswa.add(siswa5);
        listSiswa.add(siswa6);
        listSiswa.add(siswa7);
        listSiswa.add(siswa8);
        listSiswa.add(siswa9);
        listSiswa.add(siswa10);

        AdapterListSiswa adapter = new AdapterListSiswa(listSiswa,siswaModel ->{
            Toast.makeText(this, "Hello" + siswaModel.getNama(), Toast.LENGTH_SHORT).show();
            Intent in = new Intent(ListSiswa.this,DetailListSiswa.class);
            in.putExtra("nama", siswaModel.getNama());
            in.putExtra("absen", siswaModel.getAbsen());
            in.putExtra("detail", siswaModel.getDetailInfo());
            startActivity(in);
        });

        rvListSiswa.setLayoutManager(new LinearLayoutManager(this));
        rvListSiswa.setAdapter(adapter);
        }
    }
