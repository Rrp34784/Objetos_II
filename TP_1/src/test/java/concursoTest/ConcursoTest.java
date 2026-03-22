package concursoTest;

import org.junit.jupiter.api.Test;
import org.p1_concurso.Concurso;
import org.p1_concurso.Participante;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ConcursoTest {
    private Concurso unConcurso() {
        return new Concurso("Ajedrez",
                LocalDate.of(2026, 3, 20),
                LocalDate.of(2026, 3, 30));
    }

    @Test
    public void testInscripcionExitosa() {
        var concurso = unConcurso();
        var participante = new Participante("Abi", "Pain", 12345678);
        LocalDate fechaInscripcion = LocalDate.of(2026, 3, 25);
        concurso.inscribirParticipante(participante, fechaInscripcion);

        assertEquals(0, concurso.obtenerPuntosDeParticipante(participante),
                "Sin puntos");
    }

    @Test
    public void testInscripcionPrimerDia() {
        var concurso = unConcurso();
        var participante = new Participante("Abi", "Pain", 12345678);
        LocalDate inicio = LocalDate.of(2026, 3, 20);
        concurso.inscribirParticipante(participante, inicio);

        assertEquals(10, concurso.obtenerPuntosDeParticipante(participante),
                "+10 puntos por inscribirse el primer día :)");
    }

    @Test
    public void testInscripcionFueraDeRangoTardia() {
        var concurso = unConcurso();
        var participante = new Participante("Abi", "Pain", 12345678);
        LocalDate fechaTardia = LocalDate.of(2026, 3, 31);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            concurso.inscribirParticipante(participante, fechaTardia);
        });

        assertEquals("Fecha fuera de termino", exception.getMessage());
    }

    @Test
    public void testNoPermitirDobleInscripcion() {
        var concurso = unConcurso();
        var participante = new Participante("Abi", "Pain", 12345678);
        LocalDate fechaValida = LocalDate.of(2026, 3, 22);
        concurso.inscribirParticipante(participante, fechaValida);
        Exception exception = assertThrows(RuntimeException.class, () -> {
            concurso.inscribirParticipante(participante, fechaValida);
        });

        assertEquals("Ya inscripto" +
                "", exception.getMessage());
    }

    @Test
    public void testEqualsCompletoParticipante() {
        Participante p1 = new Participante("Abi", "pain", 1234);
        Participante p2 = new Participante("Ale", "Dai", 1234);
        Participante p3 = new Participante("Bel", "Sosa", 9999);
        assertTrue(p1.equals(p1));
        assertFalse(p1.equals(null));
        assertFalse(p1.equals("No soy un participante"));
        assertTrue(p1.equals(p2));
        assertFalse(p1.equals(p3));
    }
}