
package com.rabb.barberbooking.infrastructure.web.controller;

import com.rabb.barberbooking.application.port.in.ClienteUseCase;
import com.rabb.barberbooking.domain.model.Cliente;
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

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClienteUseCase clienteUseCase;

    private Cliente crearCliente(UUID id) {
        return new Cliente(
                id,
                "Carlos Pérez",
                "3001234567",
                "carlos@example.com"
        );
    }

    @Test
    void debeRegistrarCliente() throws Exception {
        UUID id = UUID.randomUUID();

        when(clienteUseCase.registrar(
                "Carlos Pérez", "3001234567", "carlos@example.com"
        )).thenReturn(crearCliente(id));

        String request = """
                {
                    "nombre": "Carlos Pérez",
                    "telefono": "3001234567",
                    "email": "carlos@example.com"
                }
                """;

        mockMvc.perform(post("/api/v1/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nombre").value("Carlos Pérez"))
                .andExpect(jsonPath("$.email").value("carlos@example.com"));

        verify(clienteUseCase).registrar(
                "Carlos Pérez", "3001234567", "carlos@example.com"
        );
    }

    @Test
    void debeRechazarRegistroConNombreVacio() throws Exception {
        String request = """
                {
                    "nombre": "",
                    "telefono": "3001234567",
                    "email": "carlos@example.com"
                }
                """;

        mockMvc.perform(post("/api/v1/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(clienteUseCase);
    }

    @Test
    void debeRechazarRegistroConEmailInvalido() throws Exception {
        String request = """
                {
                    "nombre": "Carlos Pérez",
                    "telefono": "3001234567",
                    "email": "correo-invalido"
                }
                """;

        mockMvc.perform(post("/api/v1/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(clienteUseCase);
    }

    @Test
    void debeBuscarClientePorId() throws Exception {
        UUID id = UUID.randomUUID();

        when(clienteUseCase.buscarPorId(id)).thenReturn(crearCliente(id));

        mockMvc.perform(get("/api/v1/clientes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.nombre").value("Carlos Pérez"));

        verify(clienteUseCase).buscarPorId(id);
    }

    @Test
    void debeRechazarIdentificadorInvalido() throws Exception {
        mockMvc.perform(get("/api/v1/clientes/identificador-invalido"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(clienteUseCase);
    }

    @Test
    void debeBuscarTodosLosClientes() throws Exception {
        Cliente primero = crearCliente(UUID.randomUUID());

        Cliente segundo = new Cliente(
                UUID.randomUUID(),
                "Ana Gómez",
                "3109876543",
                "ana@example.com"
        );

        when(clienteUseCase.buscarTodos())
                .thenReturn(List.of(primero, segundo));

        mockMvc.perform(get("/api/v1/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Carlos Pérez"))
                .andExpect(jsonPath("$[1].nombre").value("Ana Gómez"));

        verify(clienteUseCase).buscarTodos();
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayClientes() throws Exception {
        when(clienteUseCase.buscarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(clienteUseCase).buscarTodos();
    }

    @Test
    void debeActualizarCliente() throws Exception {
        UUID id = UUID.randomUUID();

        Cliente actualizado = new Cliente(
                id,
                "Carlos Pérez Actualizado",
                "3007654321",
                "actualizado@example.com"
        );

        when(clienteUseCase.actualizar(
                id,
                "Carlos Pérez Actualizado",
                "3007654321",
                "actualizado@example.com"
        )).thenReturn(actualizado);

        String request = """
                {
                    "nombre": "Carlos Pérez Actualizado",
                    "telefono": "3007654321",
                    "email": "actualizado@example.com"
                }
                """;

        mockMvc.perform(put("/api/v1/clientes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Carlos Pérez Actualizado"))
                .andExpect(jsonPath("$.email").value("actualizado@example.com"));

        verify(clienteUseCase).actualizar(
                id,
                "Carlos Pérez Actualizado",
                "3007654321",
                "actualizado@example.com"
        );
    }

    @Test
    void debeRechazarActualizacionConEmailInvalido() throws Exception {
        UUID id = UUID.randomUUID();

        String request = """
                {
                    "nombre": "Carlos Pérez",
                    "telefono": "3001234567",
                    "email": "correo-invalido"
                }
                """;

        mockMvc.perform(put("/api/v1/clientes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(clienteUseCase);
    }

    @Test
    void debeEliminarCliente() throws Exception {
        UUID id = UUID.randomUUID();

        mockMvc.perform(delete("/api/v1/clientes/{id}", id))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(clienteUseCase).eliminar(id);
    }
}
