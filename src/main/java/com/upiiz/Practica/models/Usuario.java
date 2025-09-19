package com.upiiz.Practica.models;

public class Usuario {
    private String nombre;
    private String email;
    private String password;
    private int id;

    public Usuario() { }

    public Usuario(String email, String password, int id, String nombre) {
        this.email = email;
        this.password = password;
        this.id = id;
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getName() { return nombre; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
