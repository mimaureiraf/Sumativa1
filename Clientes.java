package model;

import java.util.List;

public class Clientes {
    private Nombre nombre;
    private String Rut;
    private String telefono;
    private String email;
    private String estadoCivil;
    private List<Hijos> hijos;
    private Direccion direccion;

    public Clientes(Nombre nombre, String rut, String telefono, String email, String estadoCivil, List<Hijos> hijos, Direccion direccion) {
        this.nombre = nombre;
        this.Rut = rut;
        this.telefono = telefono;
        this.email = email;
        this.estadoCivil = estadoCivil;
        this.hijos = hijos;
        this.direccion = direccion;
    }

    public Nombre getNombre() {
        return nombre;
    }

    public void setNombre(Nombre nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return Rut;
    }

    public void setRut(String rut) {
        Rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public List<Hijos> getHijos() {
        return hijos;
    }

    public void setHijos(List<Hijos> hijos) {
        this.hijos = hijos;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // Metodo para mostrar hijos
    public String resumenHijos() {
        if (hijos == null || hijos.isEmpty()) {
            return "El cliente no tiene hijos registrados.";
        }
        StringBuilder acomulador = new StringBuilder("Hijos (" + hijos.size() + "):\n");
        for (Hijos h : hijos) {
            acomulador.append("- ").append(h.toString()).append("\n");
        }
        return acomulador.toString();
    }
}
