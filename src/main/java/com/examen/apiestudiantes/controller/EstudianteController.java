package com.examen.apiestudiantes.controller;

import com.examen.apiestudiantes.entity.Estudiante;
import com.examen.apiestudiantes.service.EstudianteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Estudiante buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante e) {
        return service.guardar(e);
    }

    @PutMapping("/{id}")
    public Estudiante editar(@PathVariable Long id, @RequestBody Estudiante e) {
        Estudiante x = service.buscar(id);

        x.setNombre(e.getNombre());
        x.setCorreo(e.getCorreo());
        x.setCursos(e.getCursos());

        return service.guardar(x);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
