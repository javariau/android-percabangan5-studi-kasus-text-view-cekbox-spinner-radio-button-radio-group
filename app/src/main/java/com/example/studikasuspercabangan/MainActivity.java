package com.example.studikasuspercabangan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Spinner spinner = findViewById(R.id.spinner);

        List<String> item = new ArrayList<String>();
        item.add("---agama---");
        item.add("islam");
        item.add("kristen");
        item.add("katolik");
        item.add("hindu");
        item.add("budha");
        item.add("konghocu");
        ArrayAdapter<String> data = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,item);
//        Adapter ini akan mengubah ArrayList menjadi View yang bisa ditampilkan di Spinner.
        data.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(data);//fungsinya menampilkan item di dalam spinner



    }
    public void kirim(View view){
        EditText txtnik = findViewById(R.id.txtnik);
        EditText txtnama = findViewById(R.id.txtnama);
        EditText txtTTl = findViewById(R.id.txtTTl);
        EditText txtalamat = findViewById(R.id.txtalamat);
        RadioButton rblaki = findViewById(R.id.rblaki);
        RadioButton rbperempuan =findViewById(R.id.rbperempuan);
        Spinner spinner = findViewById(R.id.spinner);
        CheckBox cb1 = findViewById(R.id.cb1);
        CheckBox cb2 = findViewById(R.id.cb2);
        CheckBox cb3 = findViewById(R.id.cb3);

        Intent buka = new Intent(MainActivity.this,secondary.class);
        buka.putExtra("nik",txtnik.getText().toString());
        buka.putExtra("nik",txtnik.getText().toString());
        buka.putExtra("TTl",txtTTl.getText().toString());
        buka.putExtra("alamat",txtalamat.getText().toString());

        if (rblaki.isChecked()) buka.putExtra("kelamin","laki-laki");
        else buka.putExtra("kelamin","perempuan");

        buka.putExtra("agama",spinner.getSelectedItem().toString());


        String hobi = "";
        if (cb1.isChecked()) hobi = hobi+"\n-sepak bola";
        if (cb2.isChecked()) hobi = hobi+"\n-berenang";
        if (cb3.isChecked()) hobi = hobi+"n-coding";

        buka.putExtra("hobi",hobi);
        startActivity(buka);




    }
}