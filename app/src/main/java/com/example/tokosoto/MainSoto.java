package com.example.tokosoto;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class MainSoto extends AppCompatActivity {

    ImageView tangan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.masuk);

        tangan = findViewById(R.id.Gambar);



        tangan.setOnClickListener(v -> {
            Intent i = new Intent(MainSoto.this, MainActivity.class);
            startActivity(i);
        });


    }





}


