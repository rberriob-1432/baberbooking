package com.rabb.barberbooking.infrastructure.web.dto.response;
import java.util.UUID;

public record BarberoResponse(
        UUID id,
        String nombre,
        String telefono
) {}