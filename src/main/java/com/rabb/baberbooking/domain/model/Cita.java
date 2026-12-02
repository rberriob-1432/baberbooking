package com.rabb.barberbooking.domain.model;
import com.rabb.barberbooking.domain.enums.EstadoCita;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Cita {

    private final UUID id;
    private final UUID clienteId;
    private final UUID barberoId;
    private LocalDateTime fechaHora;
    private EstadoCita estado;

    public Cita(
            UUID id,
            UUID clienteId,
            UUID barberoId,
            LocalDateTime fechaHora
    ) {
        this.id = Objects.requireNonNull(id, "El id no puede ser null");
        this.clienteId = Objects.requireNonNull(clienteId, "El cliente es obligatorio");
        this.barberoId = Objects.requireNonNull(barberoId, "El barbero es obligatorio");
        this.fechaHora = validarFecha(fechaHora);
        this.estado = EstadoCita.PROGRAMADA;
    }

    public Cita(
            UUID id,
            UUID clienteId,
            UUID barberoId,
            LocalDateTime fechaHora,
            EstadoCita estado
    ) {
        this.id = Objects.requireNonNull(id, "El id no puede ser null");
        this.clienteId = Objects.requireNonNull(clienteId, "El cliente es obligatorio");
        this.barberoId = Objects.requireNonNull(barberoId, "El barbero es obligatorio");
        this.fechaHora = validarFecha(fechaHora);
        this.estado = Objects.requireNonNull(estado, "El estado es obligatorio");
    }

    public void reprogramar(LocalDateTime nuevaFechaHora) {
        validarEstadoProgramado();
        this.fechaHora = validarFecha(nuevaFechaHora);
    }

    public void cancelar() {
        validarEstadoProgramado();
        this.estado = EstadoCita.CANCELADA;
    }

    public void completar() {
        validarEstadoProgramado();
        this.estado = EstadoCita.COMPLETADA;
    }

    private void validarEstadoProgramado() {
        if (estado != EstadoCita.PROGRAMADA) {
            throw new IllegalStateException(
                    "La cita no se encuentra en estado PROGRAMADA"
            );
        }
    }

    private LocalDateTime validarFecha(LocalDateTime fecha) {
        return Objects.requireNonNull(fecha, "La fecha y hora son obligatorias");
    }

    public UUID getId() {
        return id;
    }

    public UUID getClienteId() {
        return clienteId;
    }

    public UUID getBarberoId() {
        return barberoId;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public EstadoCita getEstado() {
        return estado;
    }
}
