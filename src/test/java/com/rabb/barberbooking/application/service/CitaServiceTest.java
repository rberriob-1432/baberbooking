package com.rabb.barberbooking.application.service;
import com.rabb.barberbooking.application.exception.BusinessConflictException;
import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.application.port.out.CitaRepositoryPort;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.application.service.CitaService;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.domain.model.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CitaServiceTest {

    @Mock
    private CitaRepositoryPort citaRepository;

    @Mock
    private ClienteRepositoryPort clienteRepository;

    @Mock
    private BarberoRepositoryPort barberoRepository;

    @InjectMocks
    private CitaService citaService;

    private UUID citaId;
    private UUID clienteId;
    private UUID barberoId;

    private Cliente cliente;
    private Barbero barbero;
    private Cita cita;

    private LocalDateTime fechaFutura;

    @BeforeEach
    void setUp() {
        citaId = UUID.randomUUID();
        clienteId = UUID.randomUUID();
        barberoId = UUID.randomUUID();

        fechaFutura = LocalDateTime.now().plusDays(2);

        cliente = new Cliente(
                clienteId,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        barbero = new Barbero(
                barberoId,
                "Andrés Gómez",
                "3101234567"
        );

        cita = new Cita(
                citaId,
                clienteId,
                barberoId,
                fechaFutura
        );
    }

    @Test
    void debeRegistrarCita() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        when(citaRepository.existeCitaActivaPorBarberoYFecha(
                barberoId, fechaFutura
        )).thenReturn(false);

        when(citaRepository.guardar(any(Cita.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.registrar(
                clienteId,
                barberoId,
                fechaFutura
        );

        assertNotNull(resultado);
        assertNotNull(resultado.getId());
        assertEquals(clienteId, resultado.getClienteId());
        assertEquals(barberoId, resultado.getBarberoId());
        assertEquals(fechaFutura, resultado.getFechaHora());
        assertEquals(EstadoCita.PROGRAMADA, resultado.getEstado());

        verify(clienteRepository).buscarPorId(clienteId);
        verify(barberoRepository).buscarPorId(barberoId);
        verify(citaRepository).guardar(any(Cita.class));
    }

    @Test
    void noDebeRegistrarCitaConClienteInexistente() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> citaService.registrar(
                        clienteId,
                        barberoId,
                        fechaFutura
                )
        );

        verifyNoInteractions(barberoRepository);
        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeRegistrarCitaConBarberoInexistente() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> citaService.registrar(
                        clienteId,
                        barberoId,
                        fechaFutura
                )
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeRegistrarCitaConFechaPasada() {
        LocalDateTime fechaPasada = LocalDateTime.now().minusDays(1);

        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        assertThrows(
                IllegalArgumentException.class,
                () -> citaService.registrar(
                        clienteId,
                        barberoId,
                        fechaPasada
                )
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeRegistrarCitaConFechaActual() {
        LocalDateTime fechaActual = LocalDateTime.now();

        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        assertThrows(
                IllegalArgumentException.class,
                () -> citaService.registrar(
                        clienteId,
                        barberoId,
                        fechaActual
                )
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeRegistrarCitaSiBarberoNoEstaDisponible() {
        when(clienteRepository.buscarPorId(clienteId))
                .thenReturn(Optional.of(cliente));

        when(barberoRepository.buscarPorId(barberoId))
                .thenReturn(Optional.of(barbero));

        when(citaRepository.existeCitaActivaPorBarberoYFecha(
                barberoId, fechaFutura
        )).thenReturn(true);

        assertThrows(
                BusinessConflictException.class,
                () -> citaService.registrar(
                        clienteId,
                        barberoId,
                        fechaFutura
                )
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void debeBuscarCitaPorId() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        Cita resultado = citaService.buscarPorId(citaId);

        assertEquals(cita, resultado);
        verify(citaRepository).buscarPorId(citaId);
    }

    @Test
    void debeLanzarExcepcionCuandoCitaNoExiste() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> citaService.buscarPorId(citaId)
        );
    }

    @Test
    void debeRechazarIdNuloAlBuscar() {
        assertThrows(
                NullPointerException.class,
                () -> citaService.buscarPorId(null)
        );

        verifyNoInteractions(citaRepository);
    }

    @Test
    void debeListarTodasLasCitas() {
        when(citaRepository.buscarTodos())
                .thenReturn(List.of(cita));

        List<Cita> resultado = citaService.buscarTodos();

        assertEquals(1, resultado.size());
        assertEquals(cita, resultado.get(0));

        verify(citaRepository).buscarTodos();
    }

    @Test
    void debeReprogramarCita() {
        LocalDateTime nuevaFecha = fechaFutura.plusDays(1);

        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        when(citaRepository.existeCitaActivaPorBarberoYFecha(
                barberoId, nuevaFecha
        )).thenReturn(false);

        when(citaRepository.guardar(any(Cita.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.reprogramar(citaId, nuevaFecha);

        assertEquals(nuevaFecha, resultado.getFechaHora());

        verify(citaRepository).existeCitaActivaPorBarberoYFecha(
                barberoId, nuevaFecha
        );
        verify(citaRepository).guardar(cita);
    }

    @Test
    void noDebeReprogramarCitaConFechaPasada() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        LocalDateTime fechaPasada = LocalDateTime.now().minusDays(1);

        assertThrows(
                IllegalArgumentException.class,
                () -> citaService.reprogramar(citaId, fechaPasada)
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeReprogramarCitaSiBarberoNoEstaDisponible() {
        LocalDateTime nuevaFecha = fechaFutura.plusDays(1);

        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        when(citaRepository.existeCitaActivaPorBarberoYFecha(
                barberoId, nuevaFecha
        )).thenReturn(true);

        assertThrows(
                BusinessConflictException.class,
                () -> citaService.reprogramar(citaId, nuevaFecha)
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeConsultarDisponibilidadSiLaFechaNoCambia() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        when(citaRepository.guardar(any(Cita.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.reprogramar(citaId, fechaFutura);

        assertEquals(fechaFutura, resultado.getFechaHora());

        verify(citaRepository, never())
                .existeCitaActivaPorBarberoYFecha(any(), any());

        verify(citaRepository).guardar(cita);
    }

    @Test
    void debeCancelarCita() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        when(citaRepository.guardar(any(Cita.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.cancelar(citaId);

        assertEquals(EstadoCita.CANCELADA, resultado.getEstado());
        verify(citaRepository).guardar(cita);
    }

    @Test
    void debeCompletarCita() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        when(citaRepository.guardar(any(Cita.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Cita resultado = citaService.completar(citaId);

        assertEquals(EstadoCita.COMPLETADA, resultado.getEstado());
        verify(citaRepository).guardar(cita);
    }

    @Test
    void noDebeCancelarUnaCitaYaCancelada() {
        cita.cancelar();

        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        assertThrows(
                IllegalStateException.class,
                () -> citaService.cancelar(citaId)
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void noDebeCompletarUnaCitaYaCompletada() {
        cita.completar();

        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        assertThrows(
                IllegalStateException.class,
                () -> citaService.completar(citaId)
        );

        verify(citaRepository, never()).guardar(any());
    }

    @Test
    void debeEliminarCitaExistente() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.of(cita));

        assertDoesNotThrow(() -> citaService.eliminar(citaId));

        verify(citaRepository).buscarPorId(citaId);
        verify(citaRepository).eliminarPorId(citaId);
    }

    @Test
    void noDebeEliminarCitaInexistente() {
        when(citaRepository.buscarPorId(citaId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> citaService.eliminar(citaId)
        );

        verify(citaRepository, never()).eliminarPorId(any());
    }
}
