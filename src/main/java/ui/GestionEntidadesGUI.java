package ui;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorServicios;
import model.Empleado;
import model.GuiaTuristico;
import model.Registrable;
import model.ServicioTuristico;
import model.Tour;
import model.Vehiculo;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestionEntidadesGUI {

    public static void iniciar() {
        GestorDatos gestorDatos = new GestorDatos();
        GestorEntidades gestorEntidades = new GestorEntidades();
        GestorServicios gestorServicios = new GestorServicios();
        ArrayList<Registrable> entidades = new ArrayList<>();

        String[] opciones = {
                "Ingresar guía",
                "Ingresar vehículo",
                "Mostrar entidades ingresadas",
                "Mostrar entidades de la agencia",
                "Ver tours guardados",
                "Ver personal guardado",
                "Ver servicios turísticos",
                "Salir"
        };

        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione qué desea hacer:",
                    "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (opcion == 0) {
                agregarGuia(entidades);
            } else if (opcion == 1) {
                agregarVehiculo(entidades);
            } else if (opcion == 2) {
                mostrarEntidades(gestorEntidades, entidades);
            } else if (opcion == 3) {
                mostrarEntidadesAgencia(gestorEntidades);
            } else if (opcion == 4) {
                mostrarTours(gestorDatos);
            } else if (opcion == 5) {
                mostrarPersonal(gestorDatos);
            } else if (opcion == 6) {
                mostrarServicios(gestorServicios);
            }

        } while (opcion != 7 && opcion != -1);
    }

    private static void agregarGuia(ArrayList<Registrable> entidades) {
        String codigo = JOptionPane.showInputDialog("Código del guía (ejemplo: GUI-001):");
        String nombre = JOptionPane.showInputDialog("Nombre del guía (ejemplo: Ana Puebla):");
        String especialidad = JOptionPane.showInputDialog(
                "Especialidad (ejemplo: Turismo lacustre):");

        if (hayDatoVacio(codigo, nombre, especialidad)) {
            return;
        }

        entidades.add(new GuiaTuristico(codigo, nombre, especialidad));
        JOptionPane.showMessageDialog(null, "Guía ingresado correctamente.");
    }

    private static void agregarVehiculo(ArrayList<Registrable> entidades) {
        String codigo = JOptionPane.showInputDialog("Código del vehículo (ejemplo: VEH-001):");
        String nombre = JOptionPane.showInputDialog(
                "Nombre del vehículo (ejemplo: Minibús turístico):");
        String patente = JOptionPane.showInputDialog("Patente (ejemplo: ABCD-12):");
        String capacidadTexto = JOptionPane.showInputDialog(
                "Capacidad de pasajeros (número entero, ejemplo: 12):");

        if (hayDatoVacio(codigo, nombre, patente, capacidadTexto)) {
            return;
        }

        try {
            int capacidad = Integer.parseInt(capacidadTexto.trim());

            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "La capacidad debe ser mayor que cero.",
                        "Dato inválido",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            entidades.add(new Vehiculo(codigo, nombre, patente, capacidad));
            JOptionPane.showMessageDialog(null, "Vehículo ingresado correctamente.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "La capacidad debe ingresarse como número entero.",
                    "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static boolean hayDatoVacio(String... datos) {
        for (String dato : datos) {
            if (dato == null) {
                return true;
            }

            if (dato.isBlank()) {
                JOptionPane.showMessageDialog(
                        null,
                        "Debe completar todos los datos."
                );
                return true;
            }
        }
        return false;
    }

    private static void mostrarEntidades(
            GestorEntidades gestor,
            ArrayList<Registrable> entidades
    ) {
        if (entidades.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todavía no se han ingresado entidades.");
            return;
        }

        ArrayList<String> resumenes = gestor.resumirPorTipo(entidades);
        mostrarTexto("Entidades ingresadas", String.join("\n\n", resumenes));
    }

    private static void mostrarEntidadesAgencia(GestorEntidades gestor) {
        ArrayList<Registrable> entidadesAgencia = gestor.crearEntidadesDePrueba();
        ArrayList<String> resumenes = gestor.resumirPorTipo(entidadesAgencia);

        mostrarTexto(
                "Entidades de la agencia",
                String.join("\n\n", resumenes)
        );
    }

    private static void mostrarTours(GestorDatos gestorDatos) {
        Path rutaTours = Path.of("src", "main", "resources", "tours.txt");

        try {
            ArrayList<Tour> tours = gestorDatos.leerTours(rutaTours);
            StringBuilder texto = new StringBuilder();

            for (Tour tour : tours) {
                texto.append(tour).append("\n");
            }

            mostrarTexto("Tours guardados", texto.toString());

        } catch (IOException e) {
            mostrarErrorArchivo("No se pudieron leer los tours.", e);
        }
    }

    private static void mostrarPersonal(GestorDatos gestorDatos) {
        Path rutaPersonal = Path.of("src", "main", "resources", "personal.txt");

        try {
            ArrayList<Empleado> empleados = gestorDatos.leerEmpleados(rutaPersonal);
            StringBuilder texto = new StringBuilder();

            for (Empleado empleado : empleados) {
                texto.append(empleado).append("\n");
            }

            mostrarTexto("Personal guardado", texto.toString());

        } catch (IOException e) {
            mostrarErrorArchivo("No se pudo leer el personal.", e);
        }
    }

    private static void mostrarServicios(GestorServicios gestorServicios) {
        List<ServicioTuristico> servicios = gestorServicios.crearServiciosDePrueba();
        StringBuilder texto = new StringBuilder();

        for (ServicioTuristico servicio : servicios) {
            texto.append(servicio.mostrarInformacion()).append("\n\n");
        }

        mostrarTexto("Servicios turísticos", texto.toString());
    }

    private static void mostrarTexto(String titulo, String texto) {
        JTextArea area = new JTextArea(texto, 15, 45);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JOptionPane.showMessageDialog(
                null,
                new JScrollPane(area),
                titulo,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private static void mostrarErrorArchivo(String mensaje, IOException e) {
        JOptionPane.showMessageDialog(
                null,
                mensaje + "\n" + e.getMessage(),
                "Error al leer archivo",
                JOptionPane.ERROR_MESSAGE
        );
    }
}