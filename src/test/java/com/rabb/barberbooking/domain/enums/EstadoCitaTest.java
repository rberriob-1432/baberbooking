package com.rabb.barberbooking.domain.enums;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoCitaTest {

    @Test
    void debeContenerTodosLosEstadosDeCita() {
        assertArrayEquals(
                new EstadoCita[]{
                        EstadoCita.PROGRAMADA,
                        EstadoCita.CANCELADA,
                        EstadoCita.COMPLETADA
                },
                EstadoCita.values()
        );
    }

    @Test
    void debeConvertirTextoAEstadoCita() {
        assertEquals(
                EstadoCita.PROGRAMADA,
                EstadoCita.valueOf("PROGRAMADA")
        );
    }
}
