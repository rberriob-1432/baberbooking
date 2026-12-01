package com.rabb.barberbooking.infrastructure.web.dto.request;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReprogramarCitaRequest(

        @NotNull(message = "La nueva fecha y hora son obligatorias")
        @Future(message = "La cita debe programarse en el futuro")
        LocalDateTime nuevaFechaHora

) {}