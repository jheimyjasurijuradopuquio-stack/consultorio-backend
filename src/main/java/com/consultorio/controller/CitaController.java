package com.consultorio.controller;

import com.consultorio.dto.CitaDTO;
import com.consultorio.model.Cita;
import com.consultorio.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar las operaciones de citas odontológicas.
 * Expone las rutas bajo el prefijo '/api/citas'.
 */
@RestController
@RequestMapping("/api/citas")
@CrossOrigin(origins = "*")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    /**
     * 1. GET /api/citas
     * Lista todas las citas existentes.
     * @return 200 OK con la lista de citas en formato JSON.
     */
    @GetMapping
    public ResponseEntity<List<Cita>> listarTodas() {
        List<Cita> citas = citaService.listarTodas();
        return ResponseEntity.ok(citas);
    }

    /**
     * 2. GET /api/citas/{id}
     * Busca y retorna una cita por su ID.
     * @param id Identificador de la cita.
     * @return 200 OK con la cita encontrada, o 404 Not Found si no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cita> buscarPorId(@PathVariable Long id) {
        Cita cita = citaService.buscarPorId(id);
        return ResponseEntity.ok(cita);
    }

    /**
     * 3. POST /api/citas
     * Registra una nueva cita médica.
     * @param citaDTO Datos de la nueva cita con validaciones.
     * @return 201 Created con la cita creada y cabecera Location.
     */
    @PostMapping
    public ResponseEntity<Cita> registrar(@Valid @RequestBody CitaDTO citaDTO) {
        Cita nuevaCita = citaService.registrar(citaDTO);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(nuevaCita.getId())
                .toUri();

        return ResponseEntity.created(location).body(nuevaCita);
    }

    /**
     * 4. PUT /api/citas/{id}
     * Actualiza una cita existente por su ID.
     * @param id Identificador de la cita a actualizar.
     * @param citaDTO Nuevos datos validados.
     * @return 200 OK con la cita actualizada, o 404 Not Found si no existe.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CitaDTO citaDTO) {
        Cita citaActualizada = citaService.actualizar(id, citaDTO);
        return ResponseEntity.ok(citaActualizada);
    }

    /**
     * 5. DELETE /api/citas/{id}
     * Elimina una cita existente por su ID.
     * @param id Identificador de la cita a eliminar.
     * @return 200 OK con mensaje de confirmación, o 404 Not Found si no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        citaService.eliminar(id);

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("mensaje", "La cita con ID " + id + " ha sido eliminada exitosamente");
        respuesta.put("id", id);
        respuesta.put("status", HttpStatus.OK.value());

        return ResponseEntity.ok(respuesta);
    }
}
