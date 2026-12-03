package com.rabb.barberbooking.domain.model;
import com.rabb.barberbooking.domain.model.Barbero;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BarberoTest {

    @Test
    void debeCrearBarberoCorrectamente() {
        UUID id = UUID.randomUUID();

        Barbero barbero = new Barbero(id, "Andrés Gómez", "3001234567");

        assertEquals(id, barbero.getId());
        assertEquals("Andrés Gómez", barbero.getNombre());
        assertEquals("3001234567", barbero.getTelefono());
    }

    @Test
    void noDebePermitirIdNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Barbero(null, "Andrés", "3001234567")
        );
    }

    @Test
    void noDebePermitirNombreNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Barbero(UUID.randomUUID(), null, "3001234567")
        );
    }

    @Test
    void noDebePermitirNombreVacio() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Barbero(UUID.randomUUID(), " ", "3001234567")
        );
    }

    @Test
    void noDebePermitirTelefonoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Barbero(UUID.randomUUID(), "Andrés", null)
        );
    }

    @Test
    void debeEliminarEspaciosAlCrearBarbero() {
        Barbero barbero = new Barbero(
                UUID.randomUUID(),
                " Andrés Gómez ",
                " 3001234567 "
        );

        assertEquals("Andrés Gómez", barbero.getNombre());
        assertEquals("3001234567", barbero.getTelefono());
    }

    @Test
    void debeActualizarDatosDelBarbero() {
        Barbero barbero = new Barbero(
                UUID.randomUUID(),
                "Andrés",
                "3001234567"
        );

        barbero.actualizarDatos("Carlos", "3109876543");

        assertEquals("Carlos", barbero.getNombre());
        assertEquals("3109876543", barbero.getTelefono());
    }

    @Test
    void noDebeActualizarDatosConNombreVacio() {
        Barbero barbero = new Barbero(
                UUID.randomUUID(),
                "Andrés",
                "3001234567"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> barbero.actualizarDatos(" ", "3109876543")
        );
    }
}