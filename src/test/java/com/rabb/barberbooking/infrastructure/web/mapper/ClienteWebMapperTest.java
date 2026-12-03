package com.rabb.barberbooking.infrastructure.web.mapper;
import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.web.dto.response.ClienteResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.ClienteWebMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClienteWebMapperTest {

    @Test
    void toResponse_debeConvertirClienteAResponse() {

        UUID id = UUID.randomUUID();

        Cliente cliente = new Cliente(
                id,
                "Carlos Pérez",
                "3001234567",
                "carlos@example.com"
        );

        ClienteResponse response = ClienteWebMapper.toResponse(cliente);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals("Carlos Pérez", response.nombre());
        assertEquals("3001234567", response.telefono());
        assertEquals("carlos@example.com", response.email());
    }
}
