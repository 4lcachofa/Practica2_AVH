package com.upiiz.Practica.repositories;


import com.upiiz.Practica.models.Laboratorio;
import com.upiiz.Practica.models.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface LaboratorioRepository    {
    List<Laboratorio> findAllByUser(String userEmail);
    Laboratorio findById(String userEmail, int id);
    void save(String userEmail, Laboratorio laboratorio);
    Laboratorio update(String userEmail, Laboratorio laboratorio);
    void delete(String userEmail, int id);
}
