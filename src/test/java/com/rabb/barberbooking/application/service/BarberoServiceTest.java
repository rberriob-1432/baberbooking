package com.rabb.barberbooking.application.service;
import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.application.service.BarberoService;
import com.rabb.barberbooking.domain.model.Barbero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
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
class BarberoServiceTest {

    @Mock
    private BarberoRepositoryPort barberoRepository;

    @InjectMocks
    private BarberoService barberoService;

    private UUID barberoId;
    private Barbero barbero;

    @BeforeEach
    void setUp() {
        barberoId = UUID.randomUUID();
        barbero = new Barbero(barberoId, "Andrés Gómez", "3001234567");
    }

    @Test
    void debeRegistrarBarbero() {
        when(barberoRepository.guardar(any(Barbero.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Barbero resultado = barberoService.registrar(
                "Andrés Gómez",
                "3001234567"
        );

        assertNotNull(resultado);
        assertNotNull(resultado.getId());
        assertEquals("Andrés Gómez", resultado.getNombre());
        assertEquals("3001234567", resultado.getTelefono());

        verify(barberoRepository).guardar(any(Barbero.class));
    }

    @Test
    void debeBuscarBarberoPorId() {
        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        Barbero resultado = barberoService.buscarPorId(barberoId);

        assertEquals(barbero, resultado);
        verify(barberoRepository).buscarPorId(barberoId);
    }

    @Test
    void debeLanzarExcepcionCuandoBarberoNoExiste() {
        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> barberoService.buscarPorId(barberoId)
        );
    }

    @Test
    void debeRechazarIdNuloAlBuscar() {
        assertThrows(
                NullPointerException.class,
                () -> barberoService.buscarPorId(null)
        );

        verifyNoInteractions(barberoRepository);
    }

    @Test
    void debeListarTodosLosBarberos() {
        when(barberoRepository.buscarTodos())
                .thenReturn(List.of(barbero));

        List<Barbero> resultado = barberoService.buscarTodos();

        assertEquals(1, resultado.size());
        assertEquals(barbero, resultado.get(0));

        verify(barberoRepository).buscarTodos();
    }

    @Test
    void debeActualizarBarbero() {
        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        when(barberoRepository.guardar(any(Barbero.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Barbero resultado = barberoService.actualizar(
                barberoId,
                "Andrés Gómez Actualizado",
                "3109876543"
        );

        assertEquals("Andrés Gómez Actualizado", resultado.getNombre());
        assertEquals("3109876543", resultado.getTelefono());

        verify(barberoRepository).buscarPorId(barberoId);
        verify(barberoRepository).guardar(barbero);
    }

    @Test
    void debeEliminarBarberoExistente() {
        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        assertDoesNotThrow(() -> barberoService.eliminar(barberoId));

        verify(barberoRepository).buscarPorId(barberoId);
        verify(barberoRepository).eliminarPorId(barberoId);
    }

    @Test
    void noDebeEliminarBarberoInexistente() {
        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> barberoService.eliminar(barberoId)
        );

        verify(barberoRepository, never()).eliminarPorId(any());
    }
}
