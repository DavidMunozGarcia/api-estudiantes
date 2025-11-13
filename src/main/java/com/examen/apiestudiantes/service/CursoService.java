package com.examen.apiestudiantes.service;

import com.examen.apiestudiantes.entity.CursoCapacitacion;
import com.examen.apiestudiantes.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    public List<CursoCapacitacion> listar() {
        return repo.findAll();
    }

    public CursoCapacitacion guardar(CursoCapacitacion c) {
        return repo.save(c);
    }

    public CursoCapacitacion buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
