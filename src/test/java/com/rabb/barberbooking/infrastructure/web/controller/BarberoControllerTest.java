
package com.rabb.barberbooking.infrastructure.web.controller;

import com.rabb.barberbooking.application.port.in.BarberoUseCase;
import com.rabb.barberbooking.domain.model.Barbero;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BarberoController.class)
class BarberoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BarberoUseCase barberoUseCase;

    @Test
    void debeRegistrarBarbero() throws Exception {
        UUID id = UUID.randomUUID();

        Barbero barbero = new Barbero(id, "Andrés Gómez", "3001234567");

        when(barberoUseCase.registrar("Andrés Gómez", "3001234567"))
                .thenReturn(barbero);

        String request = """
                {
                    "nombre": "Andrés Gómez",
                    "telefono": "3001234567"
                }
                """;

        mockMvc.perform(post("/api/v1/barberos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nombre").value("Andrés Gómez"))
                .andExpect(jsonPath("$.telefono").value("3001234567"));

        verify(barberoUseCase).registrar("Andrés Gómez", "3001234567");
    }

    @Test
    void debeBuscarBarberoPorId() throws Exception {
        UUID id = UUID.randomUUID();

        Barbero barbero = new Barbero(id, "Andrés Gómez", "3001234567");

        when(barberoUseCase.buscarPorId(id)).thenReturn(barbero);

        mockMvc.perform(get("/api/v1/barberos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nombre").value("Andrés Gómez"));

        verify(barberoUseCase).buscarPorId(id);
    }

    @Test
    void debeBuscarTodosLosBarberos() throws Exception {
        Barbero primero = new Barbero(
                UUID.randomUUID(), "Andrés Gómez", "3001234567"
        );

        Barbero segundo = new Barbero(
                UUID.randomUUID(), "Carlos Pérez", "3019876543"
        );

        when(barberoUseCase.buscarTodos())
                .thenReturn(List.of(primero, segundo));

        mockMvc.perform(get("/api/v1/barberos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Andrés Gómez"))
                .andExpect(jsonPath("$[1].nombre").value("Carlos Pérez"));

        verify(barberoUseCase).buscarTodos();
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayBarberos() throws Exception {
        when(barberoUseCase.buscarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/barberos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(barberoUseCase).buscarTodos();
    }

    @Test
    void debeActualizarBarbero() throws Exception {
        UUID id = UUID.randomUUID();

        Barbero barbero = new Barbero(
                id, "Andrés Gómez Actualizado", "3005555555"
        );

        when(barberoUseCase.actualizar(
                id, "Andrés Gómez Actualizado", "3005555555"
        )).thenReturn(barbero);

        String request = """
                {
                    "nombre": "Andrés Gómez Actualizado",
                    "telefono": "3005555555"
                }
                """;

        mockMvc.perform(put("/api/v1/barberos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Andrés Gómez Actualizado"));

        verify(barberoUseCase).actualizar(
                id, "Andrés Gómez Actualizado", "3005555555"
        );
    }

    @Test
    void debeEliminarBarbero() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/v1/barberos/{id}", id))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(barberoUseCase).eliminar(id);
    }

    @Test
    void debeRechazarRegistroConDatosInvalidos() throws Exception {
        String request = """
                {
                    "nombre": "",
                    "telefono": ""
                }
                """;

        mockMvc.perform(post("/api/v1/barberos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(barberoUseCase);
    }

    @Test
    void debeRechazarActualizacionConDatosInvalidos() throws Exception {
        UUID id = UUID.randomUUID();

        String request = """
                {
                    "nombre": "",
                    "telefono": ""
                }
                """;

        mockMvc.perform(put("/api/v1/barberos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(barberoUseCase);
    }

    @Test
    void debeRechazarIdentificadorConFormatoInvalido() throws Exception {
        mockMvc.perform(get("/api/v1/barberos/identificador-invalido"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(barberoUseCase);
    }
}
