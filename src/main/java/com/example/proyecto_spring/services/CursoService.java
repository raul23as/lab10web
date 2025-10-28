package com.example.proyecto_spring.services;

import com.example.proyecto_spring.domain.entities.Curso;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CursoService {

    public void grabar(Curso curso);
    public void eliminar(int id);
    public Curso buscar(Integer id);
    public List<Curso> listar();
}
