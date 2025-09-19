package com.upiiz.Practica.models;

public class Laboratorio {
    private int id;
    private String laboratorio;  // código o clave interna
    private String nombre;
    private String ubicacion;    // <- añadido
    private int capacidad;
    private Usuario usuario;

    public Laboratorio() { }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLaboratorio() { return laboratorio; }
    public void setLaboratorio(String laboratorio) { this.laboratorio = laboratorio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }   // getter correcto
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; } // setter correcto

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
}
