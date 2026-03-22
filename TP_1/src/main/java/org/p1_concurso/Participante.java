package org.p1_concurso;

public class Participante {
    private String nombre;
    private String apellido;
    private int dni;

    public Participante(String nombre, String apellido, int dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Participante that)) return false;
        return this.dni == that.dni;
    }

}