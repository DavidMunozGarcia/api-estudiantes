package com.examen.apiestudiantes.repository;

import com.examen.apiestudiantes.entity.CursoCapacitacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<CursoCapacitacion, Long> {
}
