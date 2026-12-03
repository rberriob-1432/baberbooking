package com.rabb.barberbooking.infrastructure.persistence.mapper;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.persistence.entity.BarberoEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.BarberoMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BarberoMapperTest {

    @Test
    void debeConvertirDominioAEntidad() {
        UUID id = UUID.randomUUID();
        Barbero barbero = new Barbero(id, "Andrés Gómez", "3001234567");

        BarberoEntity entity = BarberoMapper.toEntity(barbero);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals("Andrés Gómez", entity.getNombre());
        assertEquals("3001234567", entity.getTelefono());
    }

    @Test
    void debeConvertirEntidadADominio() {
        UUID id = UUID.randomUUID();
        BarberoEntity entity =
                new BarberoEntity(id, "Andrés Gómez", "3001234567");

        Barbero barbero = BarberoMapper.toDomain(entity);

        assertNotNull(barbero);
        assertEquals(id, barbero.getId());
        assertEquals("Andrés Gómez", barbero.getNombre());
        assertEquals("3001234567", barbero.getTelefono());
    }

    @Test
    void debeRetornarNullCuandoDominioEsNull() {
        assertNull(BarberoMapper.toEntity(null));
    }

    @Test
    void debeRetornarNullCuandoEntidadEsNull() {
        assertNull(BarberoMapper.toDomain(null));
    }
}

