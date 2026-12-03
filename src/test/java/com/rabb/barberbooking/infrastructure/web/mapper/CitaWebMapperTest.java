package com.rabb.barberbooking.infrastructure.web.mapper;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.web.dto.response.CitaResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.CitaWebMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CitaWebMapperTest {

    @Test
    void toResponse_debeConvertirCitaAResponse() {

        UUID id = UUID.randomUUID();
        UUID clienteId = UUID.randomUUID();
        UUID barberoId = UUID.randomUUID();

        LocalDateTime fechaHora = LocalDateTime.now().plusDays(2);

        Cita cita = new Cita(
                id,
                clienteId,
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        );

        CitaResponse response = CitaWebMapper.toResponse(cita);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals(clienteId, response.clienteId());
        assertEquals(barberoId, response.barberoId());
        assertEquals(fechaHora, response.fechaHora());
        assertEquals(EstadoCita.PROGRAMADA, response.estado());
    }

    @Test
    void toResponse_debeConservarEstadoCancelada() {

        Cita cita = new Cita(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.now().plusDays(2),
                EstadoCita.CANCELADA
        );

        CitaResponse response = CitaWebMapper.toResponse(cita);

        assertEquals(EstadoCita.CANCELADA, response.estado());
    }

    @Test
    void toResponse_debeConservarEstadoCompletada() {

        Cita cita = new Cita(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.now().plusDays(2),
                EstadoCita.COMPLETADA
        );

        CitaResponse response = CitaWebMapper.toResponse(cita);

        assertEquals(EstadoCita.COMPLETADA, response.estado());
    }
}
