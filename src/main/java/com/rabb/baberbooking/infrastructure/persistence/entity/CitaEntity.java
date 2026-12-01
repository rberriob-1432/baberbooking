package com.rabb.barberbooking.infrastructure.persistence.entity;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "citas")
public class CitaEntity {

    @Id
    private UUID id;

    @Column(name = "cliente_id", nullable = false)
    private UUID clienteId;

    @Column(name = "barbero_id", nullable = false)
    private UUID barberoId;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoCita estado;

    protected CitaEntity() {
    }

    public CitaEntity(
            UUID id,
            UUID clienteId,
            UUID barberoId,
            LocalDateTime fechaHora,
            EstadoCita estado
    ) {
        this.id = id;
        this.clienteId = clienteId;
        this.barberoId = barberoId;
        this.fechaHora = fechaHora;
        this.estado = estado;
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

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }
}