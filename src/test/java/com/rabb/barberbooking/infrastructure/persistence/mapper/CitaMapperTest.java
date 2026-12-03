package com.rabb.barberbooking.infrastructure.persistence.mapper;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.persistence.entity.CitaEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.CitaMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CitaMapperTest {

    @Test
    void debeConvertirDominioAEntidad() {
        UUID id = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID barberoId = UUID.randomUUID();
        LocalDateTime fechaHora = LocalDateTime.now().plusDays(2);

        Cita cita = new Cita(id, clienteId, barberoId, fechaHora);

        CitaEntity entity = CitaMapper.toEntity(cita);

        assertNotNull(entity);
        assertEquals(id, entity.getId());
        assertEquals(clienteId, entity.getClienteId());
        assertEquals(barberoId, entity.getBarberoId());
        assertEquals(fechaHora, entity.getFechaHora());
        assertEquals(EstadoCita.PROGRAMADA, entity.getEstado());
    }

    @Test
    void debeConvertirEntidadADominio() {
        UUID id = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID barberoId = UUID.randomUUID();
        LocalDateTime fechaHora = LocalDateTime.now().plusDays(2);

        CitaEntity entity = new CitaEntity(
                id,
                clienteId,
                barberoId,
                fechaHora,
                EstadoCita.CANCELADA
        );

        Cita cita = CitaMapper.toDomain(entity);

        assertNotNull(cita);
        assertEquals(id, cita.getId());
        assertEquals(clienteId, cita.getClienteId());
        assertEquals(barberoId, cita.getBarberoId());
        assertEquals(fechaHora, cita.getFechaHora());
        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
    }

    @Test
    void debeRetornarNullCuandoDominioEsNull() {
        assertNull(CitaMapper.toEntity(null));
    }

    @Test
    void debeRetornarNullCuandoEntidadEsNull() {
        assertNull(CitaMapper.toDomain(null));
    }
}
