package com.consultorio.dto;

import com.consultorio.util.FlexibleLocalTimeDeserializer;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Objeto de Transferencia de Datos (DTO) para registrar y actualizar citas.
 * Contiene las validaciones de negocio requeridas.
 */
public class CitaDTO {

    @NotNull(message = "La fecha de la cita (fecha_cita) es obligatoria y debe tener formato YYYY-MM-DD")
    @JsonProperty("fecha_cita")
    @JsonAlias({"fechaCita", "fecha_cita"})
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCita;

    @NotNull(message = "La hora de la cita (hora_cita) es obligatoria y debe tener formato HH:mm:ss o HH:mm")
    @JsonProperty("hora_cita")
    @JsonAlias({"horaCita", "hora_cita"})
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    @JsonDeserialize(using = FlexibleLocalTimeDeserializer.class)
    private LocalTime horaCita;

    @NotBlank(message = "El nombre del paciente es obligatorio")
    @Size(max = 100, message = "El nombre del paciente no puede exceder los 100 caracteres")
    @JsonProperty("paciente")
    private String paciente;

    @NotBlank(message = "El estado de la cita es obligatorio")
    @Pattern(regexp = "^(?i)(pendiente|atendido)$", message = "El estado únicamente puede ser 'pendiente' o 'atendido'")
    @JsonProperty("estado")
    private String estado;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.00", inclusive = true, message = "El monto no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "El monto no puede tener más de 8 dígitos enteros y 2 decimales")
    @JsonProperty("monto")
    private BigDecimal monto;

    public CitaDTO() {
    }

    public CitaDTO(LocalDate fechaCita, LocalTime horaCita, String paciente, String estado, BigDecimal monto) {
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.paciente = paciente;
        this.estado = estado;
        this.monto = monto;
    }

    public LocalDate getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(LocalDate fechaCita) {
        this.fechaCita = fechaCita;
    }

    public LocalTime getHoraCita() {
        return horaCita;
    }

    public void setHoraCita(LocalTime horaCita) {
        this.horaCita = horaCita;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}
