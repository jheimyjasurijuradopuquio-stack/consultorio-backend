package com.consultorio.service;

import com.consultorio.dto.CitaDTO;
import com.consultorio.model.Cita;

import java.util.List;

/**
 * Interfaz del servicio para la gestión de citas odontológicas.
 */
public interface CitaService {

    /**
     * Obtiene la lista completa de citas.
     * @return Lista de citas existentes.
     */
    List<Cita> listarTodas();

    /**
     * Busca una cita por su identificador único.
     * @param id Identificador de la cita.
     * @return La cita encontrada.
     * @throws com.consultorio.exception.ResourceNotFoundException Si la cita no existe.
     */
    Cita buscarPorId(Long id);

    /**
     * Registra una nueva cita en la base de datos.
     * @param citaDTO Datos de la cita a registrar.
     * @return La cita creada con su ID generado.
     */
    Cita registrar(CitaDTO citaDTO);

    /**
     * Actualiza los datos de una cita existente.
     * @param id Identificador de la cita a actualizar.
     * @param citaDTO Nuevos datos para la cita.
     * @return La cita actualizada.
     * @throws com.consultorio.exception.ResourceNotFoundException Si la cita no existe.
     */
    Cita actualizar(Long id, CitaDTO citaDTO);

    /**
     * Elimina una cita por su identificador único.
     * @param id Identificador de la cita a eliminar.
     * @throws com.consultorio.exception.ResourceNotFoundException Si la cita no existe.
     */
    void eliminar(Long id);
}
