package com.rabb.barberbooking.infrastructure.web.dto.request;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record RegistrarCitaRequest(

        @NotNull(message = "El cliente es obligatorio")
        UUID clienteId,

        @NotNull(message = "El barbero es obligatorio")
        UUID barberoId,

        @NotNull(message = "La fecha y hora son obligatorias")
        @Future(message = "La cita debe programarse en el futuro")
        LocalDateTime fechaHora

) {}