package com.example.belajarandroid10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {

    Button btnRegister2;

    EditText user;

    EditText Email;

    EditText Wa;

    EditText Alamat;

    EditText password;

    EditText copas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);


        user = (EditText) findViewById(R.id.user);
        Email = (EditText) findViewById(R.id.Email);
        Wa = (EditText) findViewById(R.id.Wa);
        Alamat = (EditText) findViewById(R.id.Alamat);
        password = (EditText) findViewById(R.id.password);
        copas = (EditText) findViewById(R.id.copas);
        btnRegister2 = (Button) findViewById(R.id.btnRegister2);
        btnRegister2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String Username1 = user.getText().toString();
                String Gmail = Email.getText().toString();
                String NomorWa1 = Wa.getText().toString();
                String alamat = Alamat.getText().toString();
                String Password6 = password.getText().toString();
                String ConfirmPass = copas.getText().toString();

                Intent intent = new Intent(Register.this, ConfirmRegister.class);
                intent.putExtra("Username", Username1);
                intent.putExtra("Email", Gmail);
                intent.putExtra("WA", NomorWa1);
                intent.putExtra("ALamat", alamat);
                intent.putExtra("Password", Password6);
                intent.putExtra("ConfirmPass", ConfirmPass);
                startActivity(intent);
            }
        });
    }
}