package app;

import model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner datos = new Scanner(System.in);

        // Datos del cliente
        System.out.print("Ingrese nombres del cliente:");
        String nombres = datos.nextLine();

        System.out.print("Ingrese apellido paterno:");
        String apellidoPaterno = datos.nextLine();

        System.out.print("Ingrese apellido materno:");
        String apellidoMaterno = datos.nextLine();

        Nombre nombreCliente = new Nombre(nombres, apellidoPaterno, apellidoMaterno);

        System.out.print("Ingrese RUT:");
        String rut = datos.nextLine();

        System.out.print("Ingrese teléfono:");
        String telefono = datos.nextLine();

        System.out.print("Ingrese email:");
        String email = datos.nextLine();

        System.out.print("Ingrese estado civil:");
        String estadoCivil = datos.nextLine();

        // Dirección del cliente
        System.out.println("***Ingreso de dirección***");
        System.out.print("Ingrese calle:");
        String calle = datos.nextLine();

        System.out.print("Ingrese número:");
        int numero = datos.nextInt();
        datos.nextLine(); // limpiar buffer

        System.out.print("Ingrese ciudad:");
        String ciudad = datos.nextLine();

        System.out.print("Ingrese país:");
        String pais = datos.nextLine();

        Direccion direccion = new Direccion(calle, numero, ciudad, pais);

        // Datos hijos del cliente
        List<Hijos> listaHijos = new ArrayList<>();
        System.out.print("¿El cliente tiene hijos? (si/no):");
        String respuesta = datos.nextLine();

        if (respuesta.equalsIgnoreCase("si")){
            System.out.print("¿Cuántos hijos tiene?");
            int cantidad = datos.nextInt();
            datos.nextLine(); // limpiar buffer

            for (int i = 0; i < cantidad; i++) {
                System.out.print("Ingrese nombres del hijo " + (i + 1) + ":");
                String nombreHijo = datos.nextLine();

                System.out.print("Ingrese apellido paterno del hijo:");
                String apellidoPHijo = datos.nextLine();

                System.out.print("Ingrese apellido materno del hijo:");
                String apellidoMHijo = datos.nextLine();

                System.out.print("Ingrese edad del hijo:");
                int edadHijo = datos.nextInt();
                datos.nextLine(); // limpiar buffer

                Hijos hijo = new Hijos(nombreHijo, apellidoPHijo, apellidoMHijo, edadHijo);
                listaHijos.add(hijo);
            }

        }

        // Crear cliente
        Clientes cliente = new Clientes(nombreCliente, rut, telefono, email, estadoCivil,listaHijos, direccion);

        // Mostrar datos
        System.out.println("\n*** Datos del Cliente ***");
        System.out.println("Nombre: " + cliente.getNombre());
        System.out.println("RUT: " + cliente.getRut());
        System.out.println("Teléfono: " + cliente.getTelefono());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("Estado Civil: " + cliente.getEstadoCivil());
        System.out.println("Dirección: " + cliente.getDireccion());
        System.out.println(cliente.resumenHijos());
    }
}

