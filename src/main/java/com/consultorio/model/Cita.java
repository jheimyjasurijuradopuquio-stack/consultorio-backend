package com.consultorio.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Entidad JPA que representa una Cita en el sistema.
 * Mapeada a la tabla existente 'citas' en la base de datos MariaDB 'consultorio'.
 */
@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @JsonProperty("id")
    private Long id;

    @Column(name = "fecha_cita", nullable = false)
    @JsonProperty("fecha_cita")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaCita;

    @Column(name = "hora_cita", nullable = false)
    @JsonProperty("hora_cita")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime horaCita;

    @Column(name = "paciente", nullable = false, length = 100)
    @JsonProperty("paciente")
    private String paciente;

    @Column(name = "estado", nullable = false, length = 20)
    @JsonProperty("estado")
    private String estado;

    @Column(name = "monto", nullable = false, precision = 10, scale = 2)
    @JsonProperty("monto")
    private BigDecimal monto;

    // Constructor por defecto requerido por JPA
    public Cita() {
    }

    // Constructor con campos (sin id)
    public Cita(LocalDate fechaCita, LocalTime horaCita, String paciente, String estado, BigDecimal monto) {
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.paciente = paciente;
        this.estado = estado;
        this.monto = monto;
    }

    // Constructor completo
    public Cita(Long id, LocalDate fechaCita, LocalTime horaCita, String paciente, String estado, BigDecimal monto) {
        this.id = id;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.paciente = paciente;
        this.estado = estado;
        this.monto = monto;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    @Override
    public String toString() {
        return "Cita{" +
                "id=" + id +
                ", fechaCita=" + fechaCita +
                ", horaCita=" + horaCita +
                ", paciente='" + paciente + '\'' +
                ", estado='" + estado + '\'' +
                ", monto=" + monto +
                '}';
    }
}
