package com.rabb.barberbooking.infrastructure.persistence.mapper;

import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.persistence.entity.CitaEntity;

public final class CitaMapper {

    private CitaMapper() {
    }

    public static CitaEntity toEntity(Cita cita) {
        if (cita == null) {
            return null;
        }

        return new CitaEntity(
                cita.getId(),
                cita.getClienteId(),
                cita.getBarberoId(),
                cita.getFechaHora(),
                cita.getEstado()
        );
    }

    public static Cita toDomain(CitaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Cita(
                entity.getId(),
                entity.getClienteId(),
                entity.getBarberoId(),
                entity.getFechaHora(),
                entity.getEstado()
        );
    }
}