package com.example.bibliotecaapp;

import android.util.Log;

public class Libro implements Prestable {

    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible = true;

    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public void prestar() {
        if (disponible) {
            disponible = false;
            Log.d("Biblioteca", titulo + " prestado");
        } else {
            Log.d("Biblioteca", "No disponible");
        }
    }

    @Override
    public void devolver() {
        disponible = true;
        Log.d("Biblioteca", titulo + " devuelto");
    }

    @Override
    public boolean isDisponible() {
        return disponible;
    }
}