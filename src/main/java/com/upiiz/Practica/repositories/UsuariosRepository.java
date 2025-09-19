package com.upiiz.Practica.repositories;

import com.upiiz.Practica.models.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;
//Contenedor de todos los elementos CRUD. Se definen consultas y cómo buscar los datos en cuestión
@Repository
public interface UsuariosRepository {
    //Regresar todos los usuarios
    public List<Usuario> findAll();
    //Regrese un usuario por ID
    public Usuario getUsuario(int id);
    //Agregar un usuario

    //Agregar usuario
    public void save(String name, String email, String password);

    //Ingresar usuario
    public boolean ingresar(String email, String password);


}
