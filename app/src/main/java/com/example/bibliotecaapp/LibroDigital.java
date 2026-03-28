package com.example.bibliotecaapp;

import android.util.Log;

public class LibroDigital extends Libro {

    private String url;

    public LibroDigital(String titulo, String autor, String isbn, String url) {
        super(titulo, autor, isbn);
        this.url = url;
    }

    public void descargar() {
        Log.d("App", "Descargando desde: " + url);
    }

    @Override
    public void prestar() {
        Log.d("App", "Acceso digital concedido: " + getTitulo());
    }
}