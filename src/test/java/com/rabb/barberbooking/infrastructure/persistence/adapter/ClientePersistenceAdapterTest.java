package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.persistence.adapter.ClientePersistenceAdapter;
import com.rabb.barberbooking.infrastructure.persistence.entity.ClienteEntity;
import com.rabb.barberbooking.infrastructure.persistence.mapper.ClienteMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.ClienteJpaRepository;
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
class ClientePersistenceAdapterTest {

    @Mock
    private ClienteJpaRepository repository;

    @InjectMocks
    private ClientePersistenceAdapter adapter;

    private UUID clienteId;
    private Cliente cliente;
    private ClienteEntity clienteEntity;

    @BeforeEach
    void setUp() {
        clienteId = UUID.randomUUID();

        cliente = new Cliente(
                clienteId,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        clienteEntity = new ClienteEntity(
                clienteId,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );
    }

    @Test
    void debeGuardarCliente() {
        try (MockedStatic<ClienteMapper> mapper =
                     mockStatic(ClienteMapper.class)) {

            mapper.when(() -> ClienteMapper.toEntity(cliente))
                    .thenReturn(clienteEntity);

            mapper.when(() -> ClienteMapper.toDomain(clienteEntity))
                    .thenReturn(cliente);

            when(repository.save(clienteEntity))
                    .thenReturn(clienteEntity);

            Cliente resultado = adapter.guardar(cliente);

            assertNotNull(resultado);
            assertEquals(clienteId, resultado.getId());
            assertEquals("Carlos Pérez", resultado.getNombre());
            assertEquals("3001234567", resultado.getTelefono());
            assertEquals("carlos@gmail.com", resultado.getEmail());

            mapper.verify(() -> ClienteMapper.toEntity(cliente));
            mapper.verify(() -> ClienteMapper.toDomain(clienteEntity));

            verify(repository).save(clienteEntity);
        }
    }

    @Test
    void debeBuscarClientePorId() {
        try (MockedStatic<ClienteMapper> mapper =
                     mockStatic(ClienteMapper.class)) {

            when(repository.findById(clienteId))
                    .thenReturn(Optional.of(clienteEntity));

            mapper.when(() -> ClienteMapper.toDomain(clienteEntity))
                    .thenReturn(cliente);

            Optional<Cliente> resultado = adapter.buscarPorId(clienteId);

            assertTrue(resultado.isPresent());
            assertEquals(cliente, resultado.get());

            verify(repository).findById(clienteId);
            mapper.verify(() -> ClienteMapper.toDomain(clienteEntity));
        }
    }

    @Test
    void debeRetornarVacioCuandoClienteNoExiste() {
        when(repository.findById(clienteId))
                .thenReturn(Optional.empty());

        Optional<Cliente> resultado = adapter.buscarPorId(clienteId);

        assertTrue(resultado.isEmpty());

        verify(repository).findById(clienteId);
    }

    @Test
    void debeBuscarTodosLosClientes() {
        UUID segundoClienteId = UUID.randomUUID();

        ClienteEntity segundaEntidad = new ClienteEntity(
                segundoClienteId,
                "Laura Gómez",
                "3109876543",
                "laura@gmail.com"
        );

        Cliente segundoCliente = new Cliente(
                segundoClienteId,
                "Laura Gómez",
                "3109876543",
                "laura@gmail.com"
        );

        try (MockedStatic<ClienteMapper> mapper =
                     mockStatic(ClienteMapper.class)) {

            when(repository.findAll())
                    .thenReturn(List.of(clienteEntity, segundaEntidad));

            mapper.when(() -> ClienteMapper.toDomain(clienteEntity))
                    .thenReturn(cliente);

            mapper.when(() -> ClienteMapper.toDomain(segundaEntidad))
                    .thenReturn(segundoCliente);

            List<Cliente> resultado = adapter.buscarTodos();

            assertEquals(2, resultado.size());
            assertEquals(cliente, resultado.get(0));
            assertEquals(segundoCliente, resultado.get(1));

            verify(repository).findAll();

            mapper.verify(() -> ClienteMapper.toDomain(clienteEntity));
            mapper.verify(() -> ClienteMapper.toDomain(segundaEntidad));
        }
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayClientes() {
        when(repository.findAll()).thenReturn(List.of());

        List<Cliente> resultado = adapter.buscarTodos();

        assertTrue(resultado.isEmpty());

        verify(repository).findAll();
    }

    @Test
    void debeEliminarClientePorId() {
        assertDoesNotThrow(() -> adapter.eliminarPorId(clienteId));

        verify(repository).deleteById(clienteId);
    }
}
