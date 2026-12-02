package com.rabb.barberbooking.infrastructure.web.mapper;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.web.dto.response.BarberoResponse;

public final class BarberoWebMapper {

    private BarberoWebMapper() {}

    public static BarberoResponse toResponse(Barbero barbero) {
        return new BarberoResponse(
                barbero.getId(),
                barbero.getNombre(),
                barbero.getTelefono()
        );
    }
}