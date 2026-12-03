package com.rabb.barberbooking.infrastructure.web.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabb.barberbooking.application.port.in.CitaUseCase;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.web.controller.CitaController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CitaController.class)
class CitaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CitaUseCase citaUseCase;

    private final UUID citaId = UUID.randomUUID();
    private final UUID clienteId = UUID.randomUUID();
    private final UUID barberoId = UUID.randomUUID();

    private Cita crearCita() {
        return new Cita(
                citaId,
                clienteId,
                barberoId,
                LocalDateTime.now().plusDays(2),
                EstadoCita.PROGRAMADA
        );
    }

    // REGISTRAR

    @Test
    void registrar_debeRetornar201() throws Exception {

        Cita cita = crearCita();

        when(citaUseCase.registrar(
                eq(clienteId),
                eq(barberoId),
                any(LocalDateTime.class)
        )).thenReturn(cita);

        String json = """
                {
                    "clienteId": "%s",
                    "barberoId": "%s",
                    "fechaHora": "%s"
                }
                """.formatted(
                clienteId,
                barberoId,
                LocalDateTime.now().plusDays(3)
        );

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(citaId.toString()))
                .andExpect(jsonPath("$.clienteId").value(clienteId.toString()))
                .andExpect(jsonPath("$.barberoId").value(barberoId.toString()))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"));

        verify(citaUseCase).registrar(
                eq(clienteId),
                eq(barberoId),
                any(LocalDateTime.class)
        );
    }

    @Test
    void registrar_sinCliente_debeRetornar400() throws Exception {

        String json = """
                {
                    "barberoId": "%s",
                    "fechaHora": "%s"
                }
                """.formatted(
                barberoId,
                LocalDateTime.now().plusDays(2)
        );

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    @Test
    void registrar_sinBarbero_debeRetornar400() throws Exception {

        String json = """
                {
                    "clienteId": "%s",
                    "fechaHora": "%s"
                }
                """.formatted(
                clienteId,
                LocalDateTime.now().plusDays(2)
        );

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    @Test
    void registrar_conFechaPasada_debeRetornar400() throws Exception {

        String json = """
                {
                    "clienteId": "%s",
                    "barberoId": "%s",
                    "fechaHora": "%s"
                }
                """.formatted(
                clienteId,
                barberoId,
                LocalDateTime.now().minusDays(1)
        );

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    // BUSCAR POR ID

    @Test
    void buscarPorId_debeRetornar200() throws Exception {

        when(citaUseCase.buscarPorId(citaId))
                .thenReturn(crearCita());

        mockMvc.perform(get("/api/v1/citas/{id}", citaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(citaId.toString()))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"));

        verify(citaUseCase).buscarPorId(citaId);
    }

    @Test
    void buscarPorId_conUUIDInvalido_debeRetornar400() throws Exception {

        mockMvc.perform(get("/api/v1/citas/{id}", "invalido"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    // BUSCAR TODOS

    @Test
    void buscarTodos_debeRetornarListaDeCitas() throws Exception {

        Cita cita = crearCita();

        when(citaUseCase.buscarTodos())
                .thenReturn(List.of(cita, cita));

        mockMvc.perform(get("/api/v1/citas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

        verify(citaUseCase).buscarTodos();
    }

    @Test
    void buscarTodos_sinCitas_debeRetornarListaVacia() throws Exception {

        when(citaUseCase.buscarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/citas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(citaUseCase).buscarTodos();
    }

    // REPROGRAMAR

    @Test
    void reprogramar_debeRetornar200() throws Exception {

        Cita cita = crearCita();
        LocalDateTime nuevaFecha = LocalDateTime.now().plusDays(5);

        when(citaUseCase.reprogramar(citaId, nuevaFecha))
                .thenReturn(cita);

        String json = """
                {
                    "nuevaFechaHora": "%s"
                }
                """.formatted(nuevaFecha);

        mockMvc.perform(patch("/api/v1/citas/{id}/reprogramar", citaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(citaId.toString()));

        verify(citaUseCase).reprogramar(citaId, nuevaFecha);
    }

    @Test
    void reprogramar_conFechaPasada_debeRetornar400() throws Exception {

        String json = """
                {
                    "nuevaFechaHora": "%s"
                }
                """.formatted(LocalDateTime.now().minusDays(1));

        mockMvc.perform(patch("/api/v1/citas/{id}/reprogramar", citaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    @Test
    void reprogramar_sinFecha_debeRetornar400() throws Exception {

        mockMvc.perform(patch("/api/v1/citas/{id}/reprogramar", citaId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(citaUseCase);
    }

    // CANCELAR

    @Test
    void cancelar_debeRetornar200() throws Exception {

        Cita cita = new Cita(
                citaId,
                clienteId,
                barberoId,
                LocalDateTime.now().plusDays(2),
                EstadoCita.CANCELADA
        );

        when(citaUseCase.cancelar(citaId)).thenReturn(cita);

        mockMvc.perform(patch("/api/v1/citas/{id}/cancelar", citaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("CANCELADA"));

        verify(citaUseCase).cancelar(citaId);
    }

    // COMPLETAR

    @Test
    void completar_debeRetornar200() throws Exception {

        Cita cita = new Cita(
                citaId,
                clienteId,
                barberoId,
                LocalDateTime.now().plusDays(2),
                EstadoCita.COMPLETADA
        );

        when(citaUseCase.completar(citaId)).thenReturn(cita);

        mockMvc.perform(patch("/api/v1/citas/{id}/completar", citaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("COMPLETADA"));

        verify(citaUseCase).completar(citaId);
    }

    // ELIMINAR

    @Test
    void eliminar_debeRetornar204() throws Exception {

        doNothing().when(citaUseCase).eliminar(citaId);

        mockMvc.perform(delete("/api/v1/citas/{id}", citaId))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(citaUseCase).eliminar(citaId);
    }
}
