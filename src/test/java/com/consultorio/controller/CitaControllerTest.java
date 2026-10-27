package com.consultorio.controller;

import com.consultorio.dto.CitaDTO;
import com.consultorio.exception.ResourceNotFoundException;
import com.consultorio.model.Cita;
import com.consultorio.service.CitaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CitaController.class)
class CitaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CitaService citaService;

    @Test
    @DisplayName("GET /api/citas - Listar todas las citas retorna 200 OK")
    void testListarTodas() throws Exception {
        Cita cita = new Cita(1L, LocalDate.of(2026, 10, 27), LocalTime.of(8, 0), "Ana Torres", "pendiente", new BigDecimal("80.00"));
        when(citaService.listarTodas()).thenReturn(List.of(cita));

        mockMvc.perform(get("/api/citas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].paciente").value("Ana Torres"))
                .andExpect(jsonPath("$[0].estado").value("pendiente"))
                .andExpect(jsonPath("$[0].monto").value(80.00));
    }

    @Test
    @DisplayName("GET /api/citas/1 - Buscar cita existente retorna 200 OK")
    void testBuscarPorIdExistente() throws Exception {
        Cita cita = new Cita(1L, LocalDate.of(2026, 10, 27), LocalTime.of(8, 0), "Ana Torres", "pendiente", new BigDecimal("80.00"));
        when(citaService.buscarPorId(1L)).thenReturn(cita);

        mockMvc.perform(get("/api/citas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.paciente").value("Ana Torres"));
    }

    @Test
    @DisplayName("GET /api/citas/999 - Buscar cita inexistente retorna 404 Not Found")
    void testBuscarPorIdInexistente() throws Exception {
        when(citaService.buscarPorId(999L)).thenThrow(new ResourceNotFoundException("No se encontró la cita con el ID: 999"));

        mockMvc.perform(get("/api/citas/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.mensaje").value("No se encontró la cita con el ID: 999"));
    }

    @Test
    @DisplayName("POST /api/citas - Registrar cita con datos válidos retorna 201 Created")
    void testRegistrarCitaValida() throws Exception {
        CitaDTO dto = new CitaDTO(
                LocalDate.of(2026, 11, 1),
                LocalTime.of(10, 30),
                "Carlos Sanchez",
                "pendiente",
                new BigDecimal("150.00")
        );

        Cita citaCreada = new Cita(
                21L,
                dto.getFechaCita(),
                dto.getHoraCita(),
                dto.getPaciente(),
                dto.getEstado(),
                dto.getMonto()
        );

        when(citaService.registrar(any(CitaDTO.class))).thenReturn(citaCreada);

        mockMvc.perform(post("/api/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(21))
                .andExpect(jsonPath("$.paciente").value("Carlos Sanchez"));
    }

    @Test
    @DisplayName("POST /api/citas - Registrar con monto negativo retorna 400 Bad Request")
    void testRegistrarCitaMontoNegativo() throws Exception {
        CitaDTO dto = new CitaDTO(
                LocalDate.of(2026, 11, 1),
                LocalTime.of(10, 30),
                "Carlos Sanchez",
                "pendiente",
                new BigDecimal("-50.00")
        );

        mockMvc.perform(post("/api/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errores.monto").exists());
    }

    @Test
    @DisplayName("POST /api/citas - Registrar con estado inválido retorna 400 Bad Request")
    void testRegistrarCitaEstadoInvalido() throws Exception {
        CitaDTO dto = new CitaDTO(
                LocalDate.of(2026, 11, 1),
                LocalTime.of(10, 30),
                "Carlos Sanchez",
                "cancelado", // Solo 'pendiente' o 'atendido' permitidos
                new BigDecimal("100.00")
        );

        mockMvc.perform(post("/api/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errores.estado").exists());
    }

    @Test
    @DisplayName("PUT /api/citas/1 - Actualizar cita existente retorna 200 OK")
    void testActualizarCita() throws Exception {
        CitaDTO dto = new CitaDTO(
                LocalDate.of(2026, 10, 27),
                LocalTime.of(9, 0),
                "Ana Torres Actualizada",
                "atendido",
                new BigDecimal("95.00")
        );

        Cita citaActualizada = new Cita(
                1L,
                dto.getFechaCita(),
                dto.getHoraCita(),
                dto.getPaciente(),
                dto.getEstado(),
                dto.getMonto()
        );

        when(citaService.actualizar(eq(1L), any(CitaDTO.class))).thenReturn(citaActualizada);

        mockMvc.perform(put("/api/citas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.paciente").value("Ana Torres Actualizada"))
                .andExpect(jsonPath("$.estado").value("atendido"));
    }

    @Test
    @DisplayName("DELETE /api/citas/1 - Eliminar cita existente retorna 200 OK")
    void testEliminarCita() throws Exception {
        doNothing().when(citaService).eliminar(1L);

        mockMvc.perform(delete("/api/citas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.id").value(1));
    }
}
