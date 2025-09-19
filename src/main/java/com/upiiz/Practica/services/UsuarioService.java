package com.upiiz.Practica.services;

import com.upiiz.Practica.models.Usuario;
import com.upiiz.Practica.repositories.UsuariosRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

//Capa lógica entre Repository y Controller
@Service
public class UsuarioService implements UsuariosRepository {
    private final List<Usuario> usuarios;
    // username -> Usuario
    private final Map<String, Usuario> store = new ConcurrentHashMap<>();
    private final AtomicInteger lastId = new AtomicInteger(0);

    public UsuarioService() {
        usuarios = new ArrayList<>();
    }

    @Override
    public List<Usuario> findAll() {
        return List.copyOf(usuarios);
    }

    @Override
    public Usuario getUsuario(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }


    @Override
    public void save(String name, String email, String password) {
        int id = lastId.incrementAndGet();
        Usuario u = new Usuario(email, password, id, name);
        usuarios.add(u);
        store.put(email, u);
    }

    public boolean ingresar(String email, String password) {
        Usuario u = store.get(email);
        return u != null && Objects.equals(u.getPassword(), password);
    }

    public Optional<Usuario> buscarPorUsername(String username) {
        return Optional.ofNullable(store.get(username));
    }

    @PostConstruct
    public void seed() {
        save("Admin", "admin@example.com", "admin123");
    }
}
