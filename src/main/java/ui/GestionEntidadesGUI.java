package ui;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorServicios;
import model.Empleado;
import model.GuiaTuristico;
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

import model.ColaboradorExterno;

public class GestionEntidadesGUI {

    public static void iniciar() {
        GestorDatos gestorDatos = new GestorDatos();
        GestorEntidades gestorEntidades = new GestorEntidades();
        GestorServicios gestorServicios = new GestorServicios();


        String[] opciones = {
                "Ingresar guía",
                "Ingresar vehículo",
                "Ingresar colaborador externo",
                "Mostrar entidades ingresadas",
                "Mostrar entidades de la agencia",
                "Ver tours guardados",
                "Ver personal guardado",
                "Ver servicios turísticos",
                "Salir"
        };

        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione qué desea hacer:",
                    "Llanquihue Tour", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null,
                    opciones, opciones[0]
            );

            if (opcion == 0) {
                agregarGuia(gestorEntidades);
            } else if (opcion == 1) {
                agregarVehiculo(gestorEntidades);
            } else if (opcion == 2) {
                agregarColaboradorExterno(gestorEntidades);
            } else if (opcion == 3) {
                mostrarEntidades(gestorEntidades);
            } else if (opcion == 4) {
                mostrarEntidadesAgencia(gestorEntidades);
            } else if (opcion == 5) {
                mostrarTours(gestorDatos);
            } else if (opcion == 6) {
                mostrarPersonal(gestorDatos);
            } else if (opcion == 7) {
                mostrarServicios(gestorServicios);
            }

        } while (opcion != 8 && opcion != -1);
    }

    private static void agregarGuia(GestorEntidades gestor) {
        String codigo = JOptionPane.showInputDialog("Código del guía (ejemplo: GUI-001):");
        if (codigo == null) {
            return;
        } if (hayDatoVacio(codigo)) {
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre del guía (ejemplo: Ana Puebla):");
        if (nombre == null) {
            return;
        } if (hayDatoVacio(nombre)) {
            return;
        }
        String especialidad = JOptionPane.showInputDialog(
                "Especialidad (ejemplo: Turismo lacustre):");
        if (especialidad == null) {
            return;
        } if (hayDatoVacio(especialidad)) {
            return;
        }



        try {
            gestor.agregar(new GuiaTuristico(codigo, nombre, especialidad));
            JOptionPane.showMessageDialog(null, "Guía ingresado correctamente.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static void agregarVehiculo(GestorEntidades gestor) {
        String codigo = JOptionPane.showInputDialog("Código del vehículo (ejemplo: VEH-001):");
        if (codigo == null) {
            return;
        }
        if (hayDatoVacio(codigo)) {
            return;
        }
        String nombre = JOptionPane.showInputDialog(
                "Nombre del vehículo (ejemplo: Minibús turístico):");
        if (nombre == null) {
            return;
        }
        if (hayDatoVacio(nombre)) {
            return;
        }
        String patente = JOptionPane.showInputDialog("Patente (ejemplo: ABCD-12):");
        if (patente == null) {
            return;
        }
        if (hayDatoVacio(patente)) {
            return;
        }
        String capacidadTexto = JOptionPane.showInputDialog(
                "Capacidad de pasajeros (número entero, ejemplo: 12):");
        if (capacidadTexto == null) {
            return;
        }
        if (hayDatoVacio(capacidadTexto)) {
            return;
        }



        try {
            int capacidad = Integer.parseInt(capacidadTexto.trim());

            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor que cero.",
                        "Dato inválido", JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            gestor.agregar(new Vehiculo(codigo, nombre, patente, capacidad));
            JOptionPane.showMessageDialog(null, "Vehículo ingresado correctamente.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La capacidad debe ingresarse como número entero.",
                    "Dato inválido", JOptionPane.ERROR_MESSAGE
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static void agregarColaboradorExterno(GestorEntidades gestor) {
        String codigo = JOptionPane.showInputDialog("Código del colaborador (ejemplo: COL-001):");
        if (codigo == null) {
            return;
        }
        if (hayDatoVacio(codigo)) {
            return;
        }
        String nombre = JOptionPane.showInputDialog("Nombre del colaborador (ejemplo: María Cardenas):");
        if (nombre == null) {
            return;
        }
        if (hayDatoVacio(nombre)) {
            return;
        }
        String empresa = JOptionPane.showInputDialog("Empresa (ejemplo: Lago SUR):");
        if (empresa == null) {
            return;
        }
        if (hayDatoVacio(empresa)) {
            return;
        }
        String servicioPrestado = JOptionPane.showInputDialog("Servicio que presta (ejemplo: Traslados Lacustres)");
        if (servicioPrestado == null) {
            return;
        }
        if (hayDatoVacio(servicioPrestado)) {
            return;
        }


        try { gestor.agregar(new ColaboradorExterno(codigo, nombre, empresa, servicioPrestado));

            JOptionPane.showMessageDialog(null, "Colaborador externo ingresado correctamente."
            );
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido",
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

    private static void mostrarEntidades(GestorEntidades gestor) {
        if (gestor.obtenerEntidades().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Todavía no se han ingresado entidades.");
            return;
        }

        ArrayList<String> resumenes = gestor.resumirPorTipo();

        mostrarTexto("Entidades ingresadas", String.join("\n\n", resumenes));
    }

    private static void mostrarEntidadesAgencia(GestorEntidades gestor) {
        gestor.crearEntidadesDePrueba();
        ArrayList<String> resumenes = gestor.resumirPorTipo();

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