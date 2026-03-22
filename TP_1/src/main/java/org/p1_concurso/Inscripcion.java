package org.p1_concurso;

import java.time.LocalDate;

public class Inscripcion {
    private Participante participante;
    private int puntaje;

    public Inscripcion(Participante participante, LocalDate fechaInscripcion) {
        this.participante = participante;

        this.puntaje = 0;
    }

    public void darPuntaje(int puntos) {
        this.puntaje += puntos;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public Participante getParticipante() {
        return participante;
    }

}