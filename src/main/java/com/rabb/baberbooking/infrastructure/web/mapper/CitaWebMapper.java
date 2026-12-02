package com.rabb.barberbooking.infrastructure.web.mapper;

import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.web.dto.response.CitaResponse;

public final class CitaWebMapper {

    private CitaWebMapper() {}

    public static CitaResponse toResponse(Cita cita) {
        return new CitaResponse(
                cita.getId(),
                cita.getClienteId(),
                cita.getBarberoId(),
                cita.getFechaHora(),
                cita.getEstado()
        );
    }
}