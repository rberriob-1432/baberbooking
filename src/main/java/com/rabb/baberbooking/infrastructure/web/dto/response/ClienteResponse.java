package com.rabb.barberbooking.infrastructure.web.dto.response;
import java.util.UUID;

public record ClienteResponse(
        UUID id,
        String nombre,
        String telefono,
        String email
) {}