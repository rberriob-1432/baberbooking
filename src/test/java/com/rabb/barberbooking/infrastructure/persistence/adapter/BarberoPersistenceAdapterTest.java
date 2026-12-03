package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.persistence.adapter.BarberoPersistenceAdapter;
import com.rabb.barberbooking.infrastructure.persistence.entity.BarberoEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.BarberoMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.BarberoJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BarberoPersistenceAdapterTest {

    @Mock
    private BarberoJpaRepository repository;

    @InjectMocks
    private BarberoPersistenceAdapter adapter;

    private UUID barberoId;
    private Barbero barbero;
    private BarberoEntity barberoEntity;

    @BeforeEach
    void setUp() {
        barberoId = UUID.randomUUID();

        barbero = new Barbero(
                barberoId,
                "Andrés Gómez",
                "3001234567"
        );

        barberoEntity = new BarberoEntity(
                barberoId,
                "Andrés Gómez",
                "3001234567"
        );
    }

    @Test
    void debeGuardarBarbero() {
        try (MockedStatic<BarberoMapper> mapper =
                     mockStatic(BarberoMapper.class)) {

            mapper.when(() -> BarberoMapper.toEntity(barbero))
                    .thenReturn(barberoEntity);

            mapper.when(() -> BarberoMapper.toDomain(barberoEntity))
                    .thenReturn(barbero);

            when(repository.save(barberoEntity))
                    .thenReturn(barberoEntity);

            Barbero resultado = adapter.guardar(barbero);

            assertNotNull(resultado);
            assertEquals(barberoId, resultado.getId());
            assertEquals("Andrés Gómez", resultado.getNombre());
            assertEquals("3001234567", resultado.getTelefono());

            mapper.verify(() -> BarberoMapper.toEntity(barbero));
            mapper.verify(() -> BarberoMapper.toDomain(barberoEntity));

            verify(repository).save(barberoEntity);
        }
    }

    @Test
    void debeBuscarBarberoPorId() {
        try (MockedStatic<BarberoMapper> mapper =
                     mockStatic(BarberoMapper.class)) {

            when(repository.findById(barberoId))
                    .thenReturn(Optional.of(barberoEntity));

            mapper.when(() -> BarberoMapper.toDomain(barberoEntity))
                    .thenReturn(barbero);

            Optional<Barbero> resultado = adapter.buscarPorId(barberoId);

            assertTrue(resultado.isPresent());
            assertEquals(barbero, resultado.get());

            verify(repository).findById(barberoId);
            mapper.verify(() -> BarberoMapper.toDomain(barberoEntity));
        }
    }

    @Test
    void debeRetornarVacioCuandoBarberoNoExiste() {
        when(repository.findById(barberoId))
                .thenReturn(Optional.empty());

        Optional<Barbero> resultado = adapter.buscarPorId(barberoId);

        assertTrue(resultado.isEmpty());

        verify(repository).findById(barberoId);
    }

    @Test
    void debeBuscarTodosLosBarberos() {
        BarberoEntity segundaEntidad = new BarberoEntity(
                UUID.randomUUID(),
                "Carlos Pérez",
                "3101234567"
        );

        Barbero segundoBarbero = new Barbero(
                segundaEntidad.getId(),
                "Carlos Pérez",
                "3101234567"
        );

        try (MockedStatic<BarberoMapper> mapper =
                     mockStatic(BarberoMapper.class)) {

            when(repository.findAll())
                    .thenReturn(List.of(barberoEntity, segundaEntidad));

            mapper.when(() -> BarberoMapper.toDomain(barberoEntity))
                    .thenReturn(barbero);

            mapper.when(() -> BarberoMapper.toDomain(segundaEntidad))
                    .thenReturn(segundoBarbero);

            List<Barbero> resultado = adapter.buscarTodos();

            assertEquals(2, resultado.size());
            assertEquals(barbero, resultado.get(0));
            assertEquals(segundoBarbero, resultado.get(1));

            verify(repository).findAll();

            mapper.verify(() -> BarberoMapper.toDomain(barberoEntity));
            mapper.verify(() -> BarberoMapper.toDomain(segundaEntidad));
        }
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayBarberos() {
        when(repository.findAll()).thenReturn(List.of());

        List<Barbero> resultado = adapter.buscarTodos();

        assertTrue(resultado.isEmpty());

        verify(repository).findAll();
    }

    @Test
    void debeEliminarBarberoPorId() {
        assertDoesNotThrow(() -> adapter.eliminarPorId(barberoId));

        verify(repository).deleteById(barberoId);
    }
}
