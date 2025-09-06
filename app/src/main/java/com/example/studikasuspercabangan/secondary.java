package com.example.studikasuspercabangan;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class secondary extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_secondary);

        String nik = getIntent().getStringExtra("nik");
        String nama = getIntent().getStringExtra("nama");
        String TTl = getIntent().getStringExtra("TTl");
        String alamat = getIntent().getStringExtra("alamat");
        String kelamin = getIntent().getStringExtra("kelamin");
        String agama = getIntent().getStringExtra("agama");
        String hobi = getIntent().getStringExtra("hobi");

        Toast.makeText(this,
                "NIk :"+nik
                +"\nnama lengkap :"+ nama
                +"\ntanggal lahir dan tempat: "+TTl
                +"\nALAMAT: "+alamat
                +"\nkelamin: "+kelamin
                +"\nagama: "+agama
                +"\nhobi: "+hobi
                ,
                Toast.LENGTH_LONG).show();



    }

}