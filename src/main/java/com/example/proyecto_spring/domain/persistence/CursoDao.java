package com.example.proyecto_spring.domain.persistence;

import com.example.proyecto_spring.domain.entities.Curso;
import org.springframework.data.repository.CrudRepository;

public interface CursoDao extends CrudRepository<Curso,Integer> {
}
