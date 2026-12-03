package com.rabb.barberbooking.infrastructure.persistence.mapper;
import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.persistence.entity.ClienteEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.ClienteMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClienteMapperTest {

    @Test
    void debeConvertirDominioAEntidad() {
        UUID id = UUID.randomUUID();

        Cliente cliente = new Cliente(
                id,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        ClienteEntity entity = ClienteMapper.toEntity(cliente);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals("Carlos Pérez", entity.getNombre());
        assertEquals("3001234567", entity.getTelefono());
        assertEquals("carlos@gmail.com", entity.getEmail());
    }

    @Test
    void debeConvertirEntidadADominio() {
        UUID id = UUID.randomUUID();

        ClienteEntity entity = new ClienteEntity(
                id,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        Cliente cliente = ClienteMapper.toDomain(entity);

        assertNotNull(cliente);
        assertEquals(id, cliente.getId());
        assertEquals("Carlos Pérez", cliente.getNombre());
        assertEquals("3001234567", cliente.getTelefono());
        assertEquals("carlos@gmail.com", cliente.getEmail());
    }

    @Test
    void debeRetornarNullCuandoDominioEsNull() {
        assertNull(ClienteMapper.toEntity(null));
    }

    @Test
    void debeRetornarNullCuandoEntidadEsNull() {
        assertNull(ClienteMapper.toDomain(null));
    }
}
