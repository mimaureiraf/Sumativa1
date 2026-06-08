package model;

public class Hijos extends Nombre {
    private int edad;

    public Hijos(String nombres, String apellidoPaterno, String apellidoMaterno, int edad) {
        super(nombres, apellidoPaterno, apellidoMaterno);
        this.edad = edad;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return getNombres() + " " + getApellidoPaterno() + " " + getApellidoMaterno() + " (Edad: " + edad + ")";
    }
}

