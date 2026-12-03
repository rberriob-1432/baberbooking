package com.rabb.barberbooking.infrastructure.web.mapper;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.web.dto.response.BarberoResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.BarberoWebMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BarberoWebMapperTest {

    @Test
    void toResponse_debeConvertirBarberoAResponse() {

        UUID id = UUID.randomUUID();

        Barbero barbero = new Barbero(
                id,
                "Andrés Gómez",
                "3001234567"
        );

        BarberoResponse response = BarberoWebMapper.toResponse(barbero);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals("Andrés Gómez", response.nombre());
        assertEquals("3001234567", response.telefono());
    }

}
