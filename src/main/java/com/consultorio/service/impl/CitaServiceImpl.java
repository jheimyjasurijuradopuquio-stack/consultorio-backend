package com.consultorio.service.impl;

import com.consultorio.dto.CitaDTO;
import com.consultorio.exception.ResourceNotFoundException;
import com.consultorio.model.Cita;
import com.consultorio.repository.CitaRepository;
import com.consultorio.service.CitaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación de la lógica de negocio para la gestión de citas.
 */
@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;

    public CitaServiceImpl(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cita> listarTodas() {
        return citaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cita buscarPorId(Long id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la cita con el ID: " + id));
    }

    @Override
    @Transactional
    public Cita registrar(CitaDTO citaDTO) {
        Cita cita = new Cita();
        cita.setFechaCita(citaDTO.getFechaCita());
        cita.setHoraCita(citaDTO.getHoraCita());
        cita.setPaciente(citaDTO.getPaciente().trim());
        // Normalizar el estado a minúsculas ('pendiente' o 'atendido')
        cita.setEstado(citaDTO.getEstado().trim().toLowerCase());
        cita.setMonto(citaDTO.getMonto());

        return citaRepository.save(cita);
    }

    @Override
    @Transactional
    public Cita actualizar(Long id, CitaDTO citaDTO) {
        Cita citaExistente = buscarPorId(id);

        citaExistente.setFechaCita(citaDTO.getFechaCita());
        citaExistente.setHoraCita(citaDTO.getHoraCita());
        citaExistente.setPaciente(citaDTO.getPaciente().trim());
        // Normalizar el estado a minúsculas ('pendiente' o 'atendido')
        citaExistente.setEstado(citaDTO.getEstado().trim().toLowerCase());
        citaExistente.setMonto(citaDTO.getMonto());

        return citaRepository.save(citaExistente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Cita citaExistente = buscarPorId(id);
        citaRepository.delete(citaExistente);
    }
}
