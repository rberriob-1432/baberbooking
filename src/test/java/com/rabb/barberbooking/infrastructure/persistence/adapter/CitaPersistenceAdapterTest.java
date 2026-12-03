package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.persistence.adapter.CitaPersistenceAdapter;
import com.rabb.barberbooking.infrastructure.persistence.entity.CitaEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.CitaMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.CitaJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CitaPersistenceAdapterTest {

    @Mock
    private CitaJpaRepository repository;

    @InjectMocks
    private CitaPersistenceAdapter adapter;

    private UUID citaId;
    private UUID clienteId;
    private UUID barberoId;

    private LocalDateTime fechaHora;

    private Cita cita;
    private CitaEntity citaEntity;

    @BeforeEach
    void setUp() {
        citaId = UUID.randomUUID();
        clienteId = UUID.randomUUID();
        barberoId = UUID.randomUUID();

        fechaHora = LocalDateTime.of(2027, 1, 10, 10, 0);

        cita = new Cita(
                citaId,
                clienteId,
                barberoId,
                fechaHora
        );

        citaEntity = new CitaEntity(
                citaId,
                clienteId,
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        );
    }

    @Test
    void debeGuardarCita() {
        try (MockedStatic<CitaMapper> mapper =
                     mockStatic(CitaMapper.class)) {

            mapper.when(() -> CitaMapper.toEntity(cita))
                    .thenReturn(citaEntity);

            mapper.when(() -> CitaMapper.toDomain(citaEntity))
                    .thenReturn(cita);

            when(repository.save(citaEntity))
                    .thenReturn(citaEntity);

            Cita resultado = adapter.guardar(cita);

            assertNotNull(resultado);
            assertEquals(citaId, resultado.getId());
            assertEquals(clienteId, resultado.getClienteId());
            assertEquals(barberoId, resultado.getBarberoId());
            assertEquals(fechaHora, resultado.getFechaHora());
            assertEquals(EstadoCita.PROGRAMADA, resultado.getEstado());

            mapper.verify(() -> CitaMapper.toEntity(cita));
            mapper.verify(() -> CitaMapper.toDomain(citaEntity));

            verify(repository).save(citaEntity);
        }
    }

    @Test
    void debeBuscarCitaPorId() {
        try (MockedStatic<CitaMapper> mapper =
                     mockStatic(CitaMapper.class)) {

            when(repository.findById(citaId))
                    .thenReturn(Optional.of(citaEntity));

            mapper.when(() -> CitaMapper.toDomain(citaEntity))
                    .thenReturn(cita);

            Optional<Cita> resultado = adapter.buscarPorId(citaId);

            assertTrue(resultado.isPresent());
            assertEquals(cita, resultado.get());

            verify(repository).findById(citaId);
            mapper.verify(() -> CitaMapper.toDomain(citaEntity));
        }
    }

    @Test
    void debeRetornarVacioCuandoCitaNoExiste() {
        when(repository.findById(citaId))
                .thenReturn(Optional.empty());

        Optional<Cita> resultado = adapter.buscarPorId(citaId);

        assertTrue(resultado.isEmpty());

        verify(repository).findById(citaId);
    }

    @Test
    void debeBuscarTodasLasCitas() {
        UUID segundaCitaId = UUID.randomUUID();

        CitaEntity segundaEntidad = new CitaEntity(
                segundaCitaId,
                clienteId,
                barberoId,
                fechaHora.plusDays(1),
                EstadoCita.PROGRAMADA
        );

        Cita segundaCita = new Cita(
                segundaCitaId,
                clienteId,
                barberoId,
                fechaHora.plusDays(1)
        );

        try (MockedStatic<CitaMapper> mapper =
                     mockStatic(CitaMapper.class)) {

            when(repository.findAll())
                    .thenReturn(List.of(citaEntity, segundaEntidad));

            mapper.when(() -> CitaMapper.toDomain(citaEntity))
                    .thenReturn(cita);

            mapper.when(() -> CitaMapper.toDomain(segundaEntidad))
                    .thenReturn(segundaCita);

            List<Cita> resultado = adapter.buscarTodos();

            assertEquals(2, resultado.size());
            assertEquals(cita, resultado.get(0));
            assertEquals(segundaCita, resultado.get(1));

            verify(repository).findAll();

            mapper.verify(() -> CitaMapper.toDomain(citaEntity));
            mapper.verify(() -> CitaMapper.toDomain(segundaEntidad));
        }
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayCitas() {
        when(repository.findAll()).thenReturn(List.of());

        List<Cita> resultado = adapter.buscarTodos();

        assertTrue(resultado.isEmpty());

        verify(repository).findAll();
    }

    @Test
    void debeEliminarCitaPorId() {
        assertDoesNotThrow(() -> adapter.eliminarPorId(citaId));

        verify(repository).deleteById(citaId);
    }

    @Test
    void debeVerificarDisponibilidadDeBarbero() {
        when(repository.existsByBarberoIdAndFechaHoraAndEstado(
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        )).thenReturn(true);

        boolean resultado =
                adapter.existeCitaActivaPorBarberoYFecha(
                        barberoId,
                        fechaHora
                );

        assertTrue(resultado);

        verify(repository).existsByBarberoIdAndFechaHoraAndEstado(
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        );
    }

    @Test
    void debeRetornarFalseCuandoNoExisteCitaActiva() {
        when(repository.existsByBarberoIdAndFechaHoraAndEstado(
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        )).thenReturn(false);

        boolean resultado =
                adapter.existeCitaActivaPorBarberoYFecha(
                        barberoId,
                        fechaHora
                );

        assertFalse(resultado);

        verify(repository).existsByBarberoIdAndFechaHoraAndEstado(
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        );
    }
}
