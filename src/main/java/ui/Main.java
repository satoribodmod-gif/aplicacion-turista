package ui;

import data.GestorDatos;
import model.Tour;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import model.Empleado;

import java.util.Scanner;
import service.PersonalService;
import service.TourService;

import data.GestorServicios;
import model.ServicioTuristico;

import java.util.List;

import data.GestorEntidades;
import model.Registrable;

public class Main {

    public static void main(String[] args){

        Path ruta = Path.of("src", "main", "resources", "tours.txt");
        Path rutaPersonal = Path.of("src", "main", "resources", "personal.txt");
        GestorDatos gestor = new GestorDatos();
        PersonalService servicioPersonal = new PersonalService();
        TourService servicioTour = new TourService();
        GestorServicios gestorServicios = new GestorServicios();
        GestorEntidades gestorEntidades = new GestorEntidades();

        try {
            ArrayList<Tour> tours = gestor.leerTours(ruta);

            System.out.println("Todos los tours: ");
            for (Tour tour : tours) {
                System.out.println(tour);
            }

            System.out.println("\nTours gastronómicos: ");
            ArrayList<Tour> tourGastronomicos = servicioTour.filtrarPorTipo(tours, "Gastronómico");

            for (Tour tour : tourGastronomicos) {
                System.out.println(tour);
            }



            System.out.println("\nServicios turísticos de ejemplo: ");

            List<ServicioTuristico> servicios = gestorServicios.crearServiciosDePrueba();

            for (ServicioTuristico servicio : servicios) {
                System.out.println(servicio.mostrarInformacion());
            }

            System.out.println("\nServicios con duración mayor a 2 horas: ");

            for (ServicioTuristico servicio : servicios) {
                if (servicio.getDuracionHoras() > 2) {
                    System.out.println(servicio.mostrarInformacion());
                }
            }

            ArrayList<Registrable> entidades = gestorEntidades.crearEntidadesDePrueba();
            ArrayList<String> resumenes = gestorEntidades.resumirPorTipo(entidades);

            System.out.println("\nEntidades de la agencia: ");

            for (String resumen : resumenes) {
                System.out.println(resumen);
            }

            ArrayList<Empleado> empleados = gestor.leerEmpleados(rutaPersonal);

            System.out.println("\nPersonal de Llanquihue Tour:");
            for (Empleado empleado : empleados) {
                System.out.println(empleado);
            }

            System.out.println("\nEmpleados con cargo de guía: ");
            ArrayList<Empleado> guias = servicioPersonal.filtrarPorCargo(empleados, "Guía turístico");

            for (Empleado guia : guias) {
                System.out.println(guia);
            }

            Scanner entrada = new Scanner(System.in);
            System.out.println("\nIngrese el nombre que desea buscar: ");
            String nombreBuscado = entrada.nextLine().trim();

            ArrayList<Empleado> encontrados = servicioPersonal.buscarPorNombre(empleados, nombreBuscado);

            if (encontrados.isEmpty()) {
                System.out.println("No se encontró una persona con ese nombre.");
            } else {
                for (Empleado empleado : encontrados) {
                    System.out.println(empleado);
                }

            }


        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
    }

}
