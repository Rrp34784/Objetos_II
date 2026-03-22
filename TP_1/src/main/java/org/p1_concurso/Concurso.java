package org.p1_concurso;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Concurso {
    private String nombre;
    private LocalDate primerDiaInscripcion;
    private LocalDate ultimoDiaInscripcion;
    private List<Inscripcion> inscripciones;

    public Concurso(String nombre, LocalDate primerDia, LocalDate ultimoDia) {
        this.nombre = nombre;
        this.primerDiaInscripcion = primerDia;
        this.ultimoDiaInscripcion = ultimoDia;
        this.inscripciones = new ArrayList<>();
    }

    public void inscribirParticipante(Participante p, LocalDate fechaInscripcion) {
        if (fechaInscripcion.isAfter(ultimoDiaInscripcion)) {
            throw new RuntimeException("Fecha fuera de termino");
        }
        if (this.estaInscripto(p)) {
            throw new RuntimeException("Ya inscripto");
        }

        Inscripcion inscripcion = new Inscripcion(p, fechaInscripcion);

        if (fechaInscripcion.equals(primerDiaInscripcion)) {
            inscripcion.darPuntaje(10);
        }

        inscripciones.add(inscripcion);
    }

    public boolean estaInscripto(Participante p) {
        return inscripciones.stream()
                .anyMatch(i -> i.getParticipante().equals(p));
    }

    public int obtenerPuntosDeParticipante(Participante p) {
        return inscripciones.stream()
                .filter(i -> i.getParticipante().equals(p))
                .mapToInt(Inscripcion::getPuntaje)
                .findFirst()
                .orElse(0);
    }
}