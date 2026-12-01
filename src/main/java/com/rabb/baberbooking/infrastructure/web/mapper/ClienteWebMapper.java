package com.rabb.barberbooking.infrastructure.web.mapper;

import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.web.dto.response.ClienteResponse;

public final class ClienteWebMapper {

    private ClienteWebMapper() {}

    public static ClienteResponse toResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getTelefono(),
                cliente.getEmail()
        );
    }
}