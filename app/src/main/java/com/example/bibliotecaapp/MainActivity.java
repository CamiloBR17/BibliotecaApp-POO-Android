package com.example.bibliotecaapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Libro> catalogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        catalogo = new ArrayList<>();
        catalogo.add(new Libro("Don Quijote", "Cervantes", "978-1"));
        catalogo.add(new LibroDigital("Clean Code", "Martin", "978-2", "https://pdf.com"));

        Button btnPrestar = findViewById(R.id.btnPrestar);

        btnPrestar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                catalogo.get(0).prestar();
                catalogo.get(1).prestar();
            }
        });
    }
}