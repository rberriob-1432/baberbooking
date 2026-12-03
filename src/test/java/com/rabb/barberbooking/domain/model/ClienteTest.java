package com.rabb.barberbooking.domain.model;
import com.rabb.barberbooking.domain.model.Cliente;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void debeCrearClienteCorrectamente() {
        UUID id = UUID.randomUUID();

        Cliente cliente = new Cliente(
                id,
                "Carlos Pérez",
                "3001234567",
                "carlos@gmail.com"
        );

        assertEquals(id, cliente.getId());
        assertEquals("Carlos Pérez", cliente.getNombre());
        assertEquals("3001234567", cliente.getTelefono());
        assertEquals("carlos@gmail.com", cliente.getEmail());
    }

    @Test
    void noDebePermitirIdNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Cliente(null, "Carlos", "3001234567", "carlos@gmail.com")
        );
    }

    @Test
    void noDebePermitirNombreNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente(UUID.randomUUID(), null, "3001234567", "carlos@gmail.com")
        );
    }

    @Test
    void noDebePermitirNombreVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente(UUID.randomUUID(), " ", "3001234567", "carlos@gmail.com")
        );
    }

    @Test
    void noDebePermitirTelefonoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente(UUID.randomUUID(), "Carlos", null, "carlos@gmail.com")
        );
    }

    @Test
    void noDebePermitirEmailNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente(UUID.randomUUID(), "Carlos", "3001234567", null)
        );
    }

    @Test
    void noDebePermitirEmailVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Cliente(UUID.randomUUID(), "Carlos", "3001234567", " ")
        );
    }

    @Test
    void debeEliminarEspaciosAlCrearCliente() {
        Cliente cliente = new Cliente(
                UUID.randomUUID(),
                " Carlos Pérez ",
                " 3001234567 ",
                " carlos@gmail.com "
        );

        assertEquals("Carlos Pérez", cliente.getNombre());
        assertEquals("3001234567", cliente.getTelefono());
        assertEquals("carlos@gmail.com", cliente.getEmail());
    }

    @Test
    void debeActualizarDatosDelCliente() {
        Cliente cliente = new Cliente(
                UUID.randomUUID(),
                "Carlos",
                "3001234567",
                "carlos@gmail.com"
        );

        cliente.actualizarDatos(
                "Carlos Pérez",
                "3109876543",
                "carlos.perez@gmail.com"
        );

        assertEquals("Carlos Pérez", cliente.getNombre());
        assertEquals("3109876543", cliente.getTelefono());
        assertEquals("carlos.perez@gmail.com", cliente.getEmail());
    }

    @Test
    void noDebeActualizarClienteConEmailVacio() {
        Cliente cliente = new Cliente(
                UUID.randomUUID(),
                "Carlos",
                "3001234567",
                "carlos@gmail.com"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> cliente.actualizarDatos("Carlos", "3109876543", " ")
        );
    }
}