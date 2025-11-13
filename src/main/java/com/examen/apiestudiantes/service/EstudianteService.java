package com.examen.apiestudiantes.service;

import com.examen.apiestudiantes.entity.Estudiante;
import com.examen.apiestudiantes.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository repo;

    public EstudianteService(EstudianteRepository repo) {
        this.repo = repo;
    }

    public List<Estudiante> listar() {
        return repo.findAll();
    }

    public Estudiante guardar(Estudiante e) {
        return repo.save(e);
    }

    public Estudiante buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
