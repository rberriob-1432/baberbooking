package com.rabb.barberbooking.infrastructure.persistence.mapper;

import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.persistence.entity.ClienteEntity;

public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static ClienteEntity toEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        return new ClienteEntity(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getTelefono(),
                cliente.getEmail()
        );
    }

    public static Cliente toDomain(ClienteEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Cliente(
                entity.getId(),
                entity.getNombre(),
                entity.getTelefono(),
                entity.getEmail()
        );
    }
}