package com.rabb.barberbooking.application.service;
import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.application.service.ClienteService;
import com.rabb.barberbooking.domain.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepositoryPort clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    private UUID clienteId;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        clienteId = UUID.randomUUID();
        cliente = new Cliente(
                clienteId,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );
    }

    @Test
    void debeRegistrarCliente() {
        when(clienteRepository.guardar(any(Cliente.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cliente resultado = clienteService.registrar(
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        assertNotNull(resultado);
        assertNotNull(resultado.getId());
        assertEquals("Carlos Pérez", resultado.getNombre());
        assertEquals("3001234567", resultado.getTelefono());
        assertEquals("carlos@gmail.com", resultado.getEmail());

        verify(clienteRepository).guardar(any(Cliente.class));
    }

    @Test
    void debeBuscarClientePorId() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        Cliente resultado = clienteService.buscarPorId(clienteId);

        assertEquals(cliente, resultado);
        verify(clienteRepository).buscarPorId(clienteId);
    }

    @Test
    void debeLanzarExcepcionCuandoClienteNoExiste() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> clienteService.buscarPorId(clienteId)
        );
    }

    @Test
    void debeRechazarIdNuloAlBuscar() {
        assertThrows(
                NullPointerException.class,
                () -> clienteService.buscarPorId(null)
        );

        verifyNoInteractions(clienteRepository);
    }

    @Test
    void debeListarTodosLosClientes() {
        when(clienteRepository.buscarTodos())
                .thenReturn(List.of(cliente));

        List<Cliente> resultado = clienteService.buscarTodos();

        assertEquals(1, resultado.size());
        assertEquals(cliente, resultado.get(0));

        verify(clienteRepository).buscarTodos();
    }

    @Test
    void debeActualizarCliente() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(clienteRepository.guardar(any(Cliente.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cliente resultado = clienteService.actualizar(
                clienteId,
                "Carlos Pérez Actualizado",
                "3109876543",
                "carlos.actualizado@gmail.com"
        );

        assertEquals("Carlos Pérez Actualizado", resultado.getNombre());
        assertEquals("3109876543", resultado.getTelefono());
        assertEquals("carlos.actualizado@gmail.com", resultado.getEmail());

        verify(clienteRepository).buscarPorId(clienteId);
        verify(clienteRepository).guardar(cliente);
    }

    @Test
    void debeEliminarClienteExistente() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        assertDoesNotThrow(() -> clienteService.eliminar(clienteId));

        verify(clienteRepository).buscarPorId(clienteId);
        verify(clienteRepository).eliminarPorId(clienteId);
    }

    @Test
    void noDebeEliminarClienteInexistente() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> clienteService.eliminar(clienteId)
        );

        verify(clienteRepository, never()).eliminarPorId(any());
    }
}
