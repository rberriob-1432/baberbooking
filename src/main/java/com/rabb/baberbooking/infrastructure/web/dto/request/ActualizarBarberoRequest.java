package com.rabb.barberbooking.infrastructure.web.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ActualizarBarberoRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 150)
        String nombre,

        @NotBlank(message = "El teléfono es obligatorio")
        @Size(max = 30)
        String telefono

) {}