package com.rabb.barberbooking.domain.model;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CitaTest {

    private Cita crearCita() {
        return new Cita(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.of(2027, 1, 10, 10, 0)
        );
    }

    @Test
    void debeCrearCitaCorrectamente() {
        Cita cita = crearCita();

        assertNotNull(cita.getId());
        assertNotNull(cita.getClienteId());
        assertNotNull(cita.getBarberoId());
        assertNotNull(cita.getFechaHora());
        assertEquals(EstadoCita.PROGRAMADA, cita.getEstado());
    }

    @Test
    void noDebePermitirIdNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Cita(
                        null,
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void noDebePermitirClienteNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Cita(
                        UUID.randomUUID(),
                        null,
                        UUID.randomUUID(),
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void noDebePermitirBarberoNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Cita(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        null,
                        LocalDateTime.now()
                )
        );
    }

    @Test
    void noDebePermitirFechaNula() {
        assertThrows(
                NullPointerException.class,
                () -> new Cita(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        null
                )
        );
    }

    @Test
    void debePermitirReprogramarCita() {
        Cita cita = crearCita();
        LocalDateTime nuevaFecha = LocalDateTime.of(2027, 1, 15, 15, 30);

        cita.reprogramar(nuevaFecha);

        assertEquals(nuevaFecha, cita.getFechaHora());
        assertEquals(EstadoCita.PROGRAMADA, cita.getEstado());
    }

    @Test
    void noDebeReprogramarConFechaNula() {
        Cita cita = crearCita();

        assertThrows(
                NullPointerException.class,
                () -> cita.reprogramar(null)
        );
    }

    @Test
    void debePermitirCancelarCita() {
        Cita cita = crearCita();

        cita.cancelar();

        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
    }

    @Test
    void noDebeCancelarCitaDosVeces() {
        Cita cita = crearCita();

        cita.cancelar();

        assertThrows(
                IllegalStateException.class,
                cita::cancelar
        );
    }

    @Test
    void debePermitirCompletarCita() {
        Cita cita = crearCita();

        cita.completar();

        assertEquals(EstadoCita.COMPLETADA, cita.getEstado());
    }

    @Test
    void noDebeCompletarCitaDosVeces() {
        Cita cita = crearCita();

        cita.completar();

        assertThrows(
                IllegalStateException.class,
                cita::completar
        );
    }

    @Test
    void noDebeCompletarUnaCitaCancelada() {
        Cita cita = crearCita();

        cita.cancelar();

        assertThrows(
                IllegalStateException.class,
                cita::completar
        );
    }

    @Test
    void noDebeCancelarUnaCitaCompletada() {
        Cita cita = crearCita();

        cita.completar();

        assertThrows(
                IllegalStateException.class,
                cita::cancelar
        );
    }

    @Test
    void noDebeReprogramarUnaCitaCancelada() {
        Cita cita = crearCita();

        cita.cancelar();

        assertThrows(
                IllegalStateException.class,
                () -> cita.reprogramar(LocalDateTime.of(2027, 1, 20, 10, 0))
        );
    }

    @Test
    void noDebeReprogramarUnaCitaCompletada() {
        Cita cita = crearCita();

        cita.completar();

        assertThrows(
                IllegalStateException.class,
                () -> cita.reprogramar(LocalDateTime.of(2027, 1, 20, 10, 0))
        );
    }

    @Test
    void debeCrearCitaConEstadoExistente() {
        Cita cita = new Cita(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                LocalDateTime.of(2027, 1, 10, 10, 0),
                EstadoCita.CANCELADA
        );

        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
    }

    @Test
    void noDebeCrearCitaConEstadoNulo() {
        assertThrows(
                NullPointerException.class,
                () -> new Cita(
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        UUID.randomUUID(),
                        LocalDateTime.now(),
                        null
                )
        );
    }
}