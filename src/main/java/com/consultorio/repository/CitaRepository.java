package com.consultorio.repository;

import com.consultorio.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio Spring Data JPA para la entidad Cita.
 * Proporciona operaciones CRUD directas sobre la tabla 'citas'.
 */
@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
}
