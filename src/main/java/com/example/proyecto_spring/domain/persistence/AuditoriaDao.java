package com.example.proyecto_spring.domain.persistence;

import com.example.proyecto_spring.domain.entities.Auditoria;
import org.springframework.data.repository.CrudRepository;

public interface AuditoriaDao extends CrudRepository<Auditoria, Integer> {
}
