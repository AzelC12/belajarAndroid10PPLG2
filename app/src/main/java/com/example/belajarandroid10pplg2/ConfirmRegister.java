package com.example.belajarandroid10pplg2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class ConfirmRegister extends AppCompatActivity {

    TextView tvUsernameRegister;
    TextView tvNamaLengkap;
    TextView tvEmail;
    TextView tvAlamat;
    TextView tvNomorWa;
    TextView tvPassword;
    TextView tvCopas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);

        tvUsernameRegister = (TextView) findViewById(R.id.tvUsernameRegister);
        tvNamaLengkap = (TextView) findViewById(R.id.tvNamaLengkap);
        tvEmail = (TextView) findViewById(R.id.tvEmail);
        tvAlamat = (TextView) findViewById(R.id.tvAlamat);
        tvNomorWa= (TextView) findViewById(R.id.tvNomorWa);
        tvPassword = (TextView) findViewById(R.id.tvPassword);
        tvCopas = (TextView) findViewById(R.id.tvCopas);

        String Username1 = getIntent().getStringExtra("Username");
        String Gmail = getIntent().getStringExtra("Email");
        String NomorWa1 = getIntent().getStringExtra("WA");
        String alamat = getIntent().getStringExtra("ALamat");
        String Password6 = getIntent().getStringExtra("Password");
        String ConfirmPass = getIntent().getStringExtra("ConfirmPass");

        tvUsernameRegister.setText("Welcome : "+Username1);
        tvNamaLengkap.setText("Nama Lengkap : "+Username1);
        tvEmail.setText("Gmail : "+Gmail);
        tvNomorWa.setText("Nomor Wa : "+NomorWa1);
        tvAlamat.setText("Alamat : "+alamat);
        tvPassword.setText("Password : "+Password6);
        tvCopas.setText("Confirm Password : "+ConfirmPass);




    }
}