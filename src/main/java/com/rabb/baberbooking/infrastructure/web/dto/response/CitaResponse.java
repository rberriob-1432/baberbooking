package com.rabb.barberbooking.infrastructure.web.dto.response;
import com.rabb.barberbooking.domain.enums.EstadoCita;

import java.time.LocalDateTime;
import java.util.UUID;

public record CitaResponse(
        UUID id,
        UUID clienteId,
        UUID barberoId,
        LocalDateTime fechaHora,
        EstadoCita estado
) {}