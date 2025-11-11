package com.example.app_egresados;

public class Mensaje {
    private String nombre;
    private String texto;

    public Mensaje() {
        // Constructor vacío requerido por Firebase
    }

    public Mensaje(String nombre, String texto) {
        this.nombre = nombre;
        this.texto = texto;
    }

    public String getNombre() { return nombre; }
    public String getTexto() { return texto; }
}
