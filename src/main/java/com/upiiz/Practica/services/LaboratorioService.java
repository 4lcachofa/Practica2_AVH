package com.upiiz.Practica.services;

import com.upiiz.Practica.models.Laboratorio;
import com.upiiz.Practica.repositories.LaboratorioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class LaboratorioService implements LaboratorioRepository {

    // email -> lista de laboratiorios del usuario
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<Laboratorio>> store = new ConcurrentHashMap<>();
    // email -> contador de ids por usuario
    private final ConcurrentHashMap<String, AtomicInteger> counters = new ConcurrentHashMap<>();

    @Override
    public List<Laboratorio> findAllByUser(String userEmail) {
        return List.copyOf(store.getOrDefault(userEmail, new CopyOnWriteArrayList<>()));
    }

    @Override
    public Laboratorio findById(String userEmail, int id) {
        return store.getOrDefault(userEmail, new CopyOnWriteArrayList<>())
                .stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    @Override
    public void save(String userEmail, Laboratorio laboratiorio) {
        Objects.requireNonNull(userEmail, "userEmail no puede ser null");
        Objects.requireNonNull(laboratiorio, "laboratiorio no puede ser null");
        counters.putIfAbsent(userEmail, new AtomicInteger(0));
        int nextId = counters.get(userEmail).incrementAndGet();
        laboratiorio.setId(nextId);
        store.computeIfAbsent(userEmail, k -> new CopyOnWriteArrayList<>()).add(laboratiorio);
    }

    @Override
    public Laboratorio update(String userEmail, Laboratorio laboratiorio) {
        Objects.requireNonNull(userEmail);
        Objects.requireNonNull(laboratiorio);
        var list = store.getOrDefault(userEmail, new CopyOnWriteArrayList<>());
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == laboratiorio.getId()) {
                list.set(i, laboratiorio);
                return laboratiorio;
            }
        }
        return null;
    }

    @Override
    public void delete(String userEmail, int id) {
        store.computeIfPresent(userEmail, (k, list) -> {
            list.removeIf(l -> l.getId() == id);
            return list;
        });
    }
}
