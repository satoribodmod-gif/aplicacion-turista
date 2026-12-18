package ui;

import data.GestorTours;

import javax.swing.*;
import java.awt.*;
import java.awt.CardLayout;

import data.GestorDatos;

import data.GestorEntidades;
import data.GestorReservas;

import java.io.IOException;
import java.nio.file.Path;

import model.Tour;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import exception.RutInvalidoException;
import model.Cliente;
import model.Direccion;
import model.Reserva;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import data.GestorItinerarios;
import model.Itinerario;

import java.util.ArrayList;

public class SistemaLlanquihueGUI extends JFrame {

    private final GestorItinerarios gestorItinerarios = new GestorItinerarios();

    private final GestorTours gestorTours = new GestorTours();

    private final GestorReservas gestorReservas = new GestorReservas();

    private final GestorEntidades gestorEntidades = new GestorEntidades();

    public SistemaLlanquihueGUI() {
        setTitle("Llanquihue tour");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        /*
        /Carga los tours del archivo
         */

        GestorDatos gestorDatos = new GestorDatos();

        try {
            Path rutaTours = Path.of("src", "main", "resources", "tours.txt");
            gestorTours.cargarTours(gestorDatos.leerTours(rutaTours));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron cargar los tours: "
                            + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        JTabbedPane pestanas = new JTabbedPane();

        /*
        /Pestaña para el cliente
         */

        JPanel panelCliente = new JPanel(new BorderLayout(10,10));
        panelCliente.add(new JLabel("Servicios para clientes", SwingConstants.CENTER),
                BorderLayout.NORTH);

        JPanel accionesCliente = new JPanel(new GridLayout(0, 1, 8, 8));
        JButton botonVerTours = new JButton("Ver tours disponibles"); accionesCliente.add(botonVerTours);
        JButton botonVerItinerariosCliente = new JButton("Ver itinerarios disponibles");
        accionesCliente.add(botonVerItinerariosCliente);

        JButton botonReservarTour = new JButton("Reservar tour");
        accionesCliente.add(botonReservarTour);

        JButton botonMisReservas = new JButton("Ver mis reservas");
        accionesCliente.add(botonMisReservas);

        JTextArea resultadoCliente = new JTextArea();
        resultadoCliente.setEditable(false);

        CardLayout tarjetasCliente = new CardLayout();
        JPanel contenidoCliente = new JPanel(tarjetasCliente);

        contenidoCliente.add(
                new JScrollPane(resultadoCliente),
                "inicio"
        );

        JPanel formularioReserva = new JPanel(new GridLayout(0, 2, 8, 8));

        JComboBox<Tour> selectorTour = new JComboBox<>();

        JTextField campoCodigoCliente = new JTextField();
        JTextField campoNombres = new JTextField();
        JTextField campoApellidos = new JTextField();
        JTextField campoRut = new JTextField();
        JTextField campoCorreo = new JTextField();
        JTextField campoCalle = new JTextField();
        JTextField campoNumero = new JTextField();
        JTextField campoComuna = new JTextField();
        JTextField campoRegion = new JTextField();
        JTextField campoFechaTour = new JTextField();
        JTextField campoCantidadPasajeros = new JTextField();

        formularioReserva.add(new JLabel("Tour:"));
        formularioReserva.add(selectorTour);

        formularioReserva.add(new JLabel("Código de cliente:"));
        formularioReserva.add(campoCodigoCliente);

        formularioReserva.add(new JLabel("Nombres:"));
        formularioReserva.add(campoNombres);

        formularioReserva.add(new JLabel("Apellidos:"));
        formularioReserva.add(campoApellidos);

        formularioReserva.add(new JLabel("RUT (formato 12345678-9):"));
        formularioReserva.add(campoRut);

        formularioReserva.add(new JLabel("Correo:"));
        formularioReserva.add(campoCorreo);

        formularioReserva.add(new JLabel("Calle:"));
        formularioReserva.add(campoCalle);

        formularioReserva.add(new JLabel("Número:"));
        formularioReserva.add(campoNumero);

        formularioReserva.add(new JLabel("Comuna:"));
        formularioReserva.add(campoComuna);

        formularioReserva.add(new JLabel("Región:"));
        formularioReserva.add(campoRegion);

        formularioReserva.add(new JLabel("Fecha del tour (AAAA-MM-DD):"));
        formularioReserva.add(campoFechaTour);

        formularioReserva.add(new JLabel("Cantidad de pasajeros:"));
        formularioReserva.add(campoCantidadPasajeros);

        JButton botonConfirmarReserva = new JButton("Confirmar reserva");
        JButton botonCancelarReserva = new JButton("Cancelar");

        JPanel botonesReserva = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesReserva.add(botonConfirmarReserva);
        botonesReserva.add(botonCancelarReserva);

        formularioReserva.add(new JLabel(""));
        formularioReserva.add(botonesReserva);

        JLabel estadoReserva = new JLabel(" ");
        formularioReserva.add(new JLabel("Estado:"));
        formularioReserva.add(estadoReserva);

        contenidoCliente.add(
                new JScrollPane(formularioReserva),
                "formularioReserva"
        );

        JPanel formularioConsulta = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoRutConsulta = new JTextField();
        JLabel estadoConsulta = new JLabel(" ");

        formularioConsulta.add(new JLabel("RUT del cliente:"));
        formularioConsulta.add(campoRutConsulta);

        JButton botonBuscarReservas = new JButton("Buscar");
        JButton botonCancelarConsulta = new JButton("Cancelar");

        JPanel botonesConsulta = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesConsulta.add(botonBuscarReservas);
        botonesConsulta.add(botonCancelarConsulta);

        formularioConsulta.add(new JLabel(""));
        formularioConsulta.add(botonesConsulta);

        formularioConsulta.add(new JLabel("Estado:"));
        formularioConsulta.add(estadoConsulta);

        contenidoCliente.add(
                formularioConsulta, "formularioConsulta"
        );

        botonVerTours.addActionListener(_ -> {
            StringBuilder texto = new StringBuilder();

            for (Tour tour : gestorTours.obtenerTours()) {
                texto.append(tour).append("\n\n");
            }

            if (texto.isEmpty()) {
                resultadoCliente.setText("No hay tours disponibles.");
            } else {
                resultadoCliente.setText(texto.toString());
            }

            tarjetasCliente.show(contenidoCliente, "inicio");
        });

        botonVerItinerariosCliente.addActionListener(_ -> {
            if (gestorItinerarios.obtenerItinerarios().isEmpty()) {
                resultadoCliente.setText("No hay itinerarios disponibles.");
            } else {
                StringBuilder texto = new StringBuilder();

                for (Itinerario itinerario : gestorItinerarios.obtenerItinerarios()) {
                    texto.append(itinerario).append("\n\n");
                }

                resultadoCliente.setText(texto.toString());
            }

            tarjetasCliente.show(contenidoCliente, "inicio");
        });
        botonMisReservas.addActionListener(_ -> {
            campoRutConsulta.setText("");
            estadoConsulta.setText("Ingresa el RUT usado en la reserva.");
            tarjetasCliente.show(contenidoCliente, "formularioConsulta");
        });

        botonBuscarReservas.addActionListener(_ -> {
            String rut = campoRutConsulta.getText().trim();

            if (rut.isBlank()) {
                estadoConsulta.setText("Ingresa el RUT del cliente.");
                return;
            }

            StringBuilder texto = new StringBuilder();

            for (Reserva reserva : gestorReservas.buscarPorRutCliente(rut)) {
                texto.append(reserva).append("\n\n");
            }

            if (texto.isEmpty()) {
                estadoConsulta.setText("No se encontraron reservas para ese RUT.");
            } else {
                resultadoCliente.setText(texto.toString());
                tarjetasCliente.show(contenidoCliente, "inicio");
            }
        });

        botonCancelarConsulta.addActionListener(_ -> {
            campoRutConsulta.setText("");
            estadoConsulta.setText(" ");
            tarjetasCliente.show(contenidoCliente, "inicio");
        });


        botonReservarTour.addActionListener(_ -> {
            selectorTour.removeAllItems();

            for (Tour tour : gestorTours.obtenerTours()) {
                selectorTour.addItem(tour);
            }

            estadoReserva.setText("");
            tarjetasCliente.show(contenidoCliente, "formularioReserva");
        });

        botonConfirmarReserva.addActionListener(_ -> {
            Tour tourSeleccionado = (Tour) selectorTour.getSelectedItem();

            String codigoCliente = campoCodigoCliente.getText().trim();
            String nombres = campoNombres.getText().trim();
            String apellidos = campoApellidos.getText().trim();
            String rut = campoRut.getText().trim();
            String correo = campoCorreo.getText().trim();
            String calle = campoCalle.getText().trim();
            String numero = campoNumero.getText().trim();
            String comuna = campoComuna.getText().trim();
            String region = campoRegion.getText().trim();
            String fechaTexto = campoFechaTour.getText().trim();
            String cantidadTexto = campoCantidadPasajeros.getText().trim();

            if (tourSeleccionado == null) {
                estadoReserva.setText("No hay un tour seleccionado.");
                return;
            }

            if (codigoCliente.isBlank() || nombres.isBlank() || apellidos.isBlank()
                    || rut.isBlank() || correo.isBlank() || calle.isBlank()
                    || numero.isBlank() || comuna.isBlank() || region.isBlank()
                    || fechaTexto.isBlank() || cantidadTexto.isBlank()) {
                estadoReserva.setText("Completa todos los campos.");
                return;
            }

            try {
                LocalDate fechaTour = LocalDate.parse(fechaTexto);
                int cantidadPasajeros = Integer.parseInt(cantidadTexto);

                Direccion direccion = new Direccion(calle, numero, comuna, region);
                Cliente cliente = new Cliente(
                        nombres, apellidos, rut, direccion, codigoCliente, correo
                );

                String codigoReserva =
                        "RES-" + (gestorReservas.obtenerReservas().size() + 1);

                Reserva reserva = new Reserva(
                        codigoReserva,
                        cliente,
                        tourSeleccionado,
                        fechaTour,
                        cantidadPasajeros
                );

                gestorReservas.agregarReserva(reserva);
                resultadoCliente.setText("Reserva registrada:\n\n" + reserva);
                tarjetasCliente.show(contenidoCliente, "inicio");

            } catch (NumberFormatException ex) {
                estadoReserva.setText("La cantidad de pasajeros debe ser un número entero.");
            } catch (DateTimeParseException ex) {
                estadoReserva.setText("Ingresa la fecha como AAAA-MM-DD.");
            } catch (RutInvalidoException | IllegalArgumentException ex) {
                estadoReserva.setText(ex.getMessage());
            }
        });

        botonCancelarReserva.addActionListener(_ -> {
            campoCodigoCliente.setText("");
            campoNombres.setText("");
            campoApellidos.setText("");
            campoRut.setText("");
            campoCorreo.setText("");
            campoCalle.setText("");
            campoNumero.setText("");
            campoComuna.setText("");
            campoRegion.setText("");
            campoFechaTour.setText("");
            campoCantidadPasajeros.setText("");
            estadoReserva.setText(" ");

            tarjetasCliente.show(contenidoCliente, "inicio");
        });

        panelCliente.add(accionesCliente, BorderLayout.WEST);
        panelCliente.add(contenidoCliente, BorderLayout.CENTER);

        /*
        /Pestaña para administración
         */

        JPanel panelAdministracion = new JPanel(new BorderLayout(10, 10));
        panelAdministracion.add(new JLabel("Administración de Llanquihue Tour", SwingConstants.CENTER),
                BorderLayout.NORTH);

        JPanel accionesAdministracion = new JPanel(new GridLayout(0, 1, 8, 8));

        JButton botonAgregarTour = new JButton("Agregar tour");
        accionesAdministracion.add(botonAgregarTour);

        JButton botonIngresarGuia = new JButton("Ingresar guía");
        accionesAdministracion.add(botonIngresarGuia);

        JButton botonIngresarVehiculo = new JButton("Ingresar vehículo");
        accionesAdministracion.add(botonIngresarVehiculo);

        JButton botonIngresarColaborador =
                new JButton("Ingresar colaborador externo");
        accionesAdministracion.add(botonIngresarColaborador);

        JButton botonVerEntidades = new JButton("Ver items ingresados");
        accionesAdministracion.add(botonVerEntidades);

        JButton botonVerToursAdmin = new JButton("Ver tours");
        accionesAdministracion.add(botonVerToursAdmin);

        JButton botonVerReservas = new JButton("Ver reservas");
        accionesAdministracion.add(botonVerReservas);

        JButton botonCrearItinerario = new JButton("Crear itinerario");
        accionesAdministracion.add(botonCrearItinerario);

        JButton botonVerItinerarios = new JButton("Ver itinerarios");
        accionesAdministracion.add(botonVerItinerarios);



        JTextArea resultadoAdministracion = new JTextArea();
        resultadoAdministracion.setEditable(false);
        resultadoAdministracion.setText("Selecciona una acción de Administración.");

        CardLayout tarjetasAdministracion = new CardLayout();
        JPanel contenidoAdministracion = new JPanel(tarjetasAdministracion);

        contenidoAdministracion.add(
                new JScrollPane(resultadoAdministracion), "inicio"
        );

        JPanel formularioTour = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoNombreTour = new JTextField();
        JTextField campoTipoTour = new JTextField();
        JTextField campoDestinoTour = new JTextField();
        JTextField campoPrecioTour = new JTextField();

        formularioTour.add(new JLabel("Nombre del tour:"));
        formularioTour.add(campoNombreTour);

        formularioTour.add(new JLabel("Tipo de tour:"));
        formularioTour.add(campoTipoTour);

        formularioTour.add(new JLabel("Destino:"));
        formularioTour.add(campoDestinoTour);

        formularioTour.add(new JLabel("Precio en pesos:"));
        formularioTour.add(campoPrecioTour);

        JButton botonGuardarTour = new JButton("Guardar tour");
        JButton botonCancelarTour = new JButton("Cancelar");

        JPanel botonesTour = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesTour.add(botonGuardarTour);
        botonesTour.add(botonCancelarTour);

        formularioTour.add(new JLabel(""));
        formularioTour.add(botonesTour);

        JLabel estadoTour = new JLabel(" ");
        formularioTour.add(new JLabel("Estado:"));
        formularioTour.add(estadoTour);

        botonGuardarTour.addActionListener(_ -> {
            String nombre = campoNombreTour.getText().trim();
            String tipo = campoTipoTour.getText().trim();
            String destino = campoDestinoTour.getText().trim();
            String precioTexto = campoPrecioTour.getText().trim();

            if (nombre.isBlank() || tipo.isBlank()
                    || destino.isBlank() || precioTexto.isBlank()) {
                estadoTour.setText("Completa todos los campos.");
                return;
            }

            try {
                int precio = Integer.parseInt(precioTexto);

                if (precio <= 0) {
                    estadoTour.setText("El precio debe ser mayor que cero.");
                    return;
                }

                Tour nuevoTour = new Tour(nombre, tipo, destino, precio);
                gestorTours.agregarTour(nuevoTour);

                estadoTour.setText("Tour agregado correctamente.");

                campoNombreTour.setText("");
                campoTipoTour.setText("");
                campoDestinoTour.setText("");
                campoPrecioTour.setText("");

            } catch (NumberFormatException ex) {
                estadoTour.setText("El precio debe ser un número entero.");
            }
        });

        botonCancelarTour.addActionListener(_ -> {
            campoNombreTour.setText("");
            campoTipoTour.setText("");
            campoDestinoTour.setText("");
            campoPrecioTour.setText("");
            estadoTour.setText(" ");

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        contenidoAdministracion.add(formularioTour, "formularioTour");

        JPanel formularioGuia = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoCodigoGuia = new JTextField();
        JTextField campoNombreGuia = new JTextField();
        JTextField campoEspecialidadGuia = new JTextField();

        formularioGuia.add(new JLabel("Código del guía:"));
        formularioGuia.add(campoCodigoGuia);

        formularioGuia.add(new JLabel("Nombre:"));
        formularioGuia.add(campoNombreGuia);

        formularioGuia.add(new JLabel("Especialidad:"));
        formularioGuia.add(campoEspecialidadGuia);

        JButton botonGuardarGuia = new JButton("Guardar guía");
        JButton botonCancelarGuia = new JButton("Cancelar");

        JPanel botonesGuia = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesGuia.add(botonGuardarGuia);
        botonesGuia.add(botonCancelarGuia);

        formularioGuia.add(new JLabel(""));
        formularioGuia.add(botonesGuia);

        JLabel estadoGuia = new JLabel(" ");
        formularioGuia.add(new JLabel("Estado:"));
        formularioGuia.add(estadoGuia);

        botonGuardarGuia.addActionListener(_ -> {
            String codigo = campoCodigoGuia.getText().trim();
            String nombre = campoNombreGuia.getText().trim();
            String especialidad = campoEspecialidadGuia.getText().trim();

            if (codigo.isBlank() || nombre.isBlank() || especialidad.isBlank()) {
                estadoGuia.setText("Completa todos los campos.");
                return;
            }

            try {
                gestorEntidades.agregar(
                        new GuiaTuristico(codigo, nombre, especialidad)
                );
                estadoGuia.setText("Guía ingresado correctamente.");

                campoCodigoGuia.setText("");
                campoNombreGuia.setText("");
                campoEspecialidadGuia.setText("");

            } catch (IllegalArgumentException ex) {
                estadoGuia.setText(ex.getMessage());
            }
        });

        botonCancelarGuia.addActionListener(_ -> {
            campoCodigoGuia.setText("");
            campoNombreGuia.setText("");
            campoEspecialidadGuia.setText("");
            estadoGuia.setText(" ");

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        contenidoAdministracion.add(formularioGuia, "formularioGuia");
        JPanel formularioVehiculo = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoCodigoVehiculo = new JTextField();
        JTextField campoNombreVehiculo = new JTextField();
        JTextField campoPatente = new JTextField();
        JTextField campoCapacidad = new JTextField();

        formularioVehiculo.add(new JLabel("Código del vehículo:"));
        formularioVehiculo.add(campoCodigoVehiculo);

        formularioVehiculo.add(new JLabel("Nombre:"));
        formularioVehiculo.add(campoNombreVehiculo);

        formularioVehiculo.add(new JLabel("Patente:"));
        formularioVehiculo.add(campoPatente);

        formularioVehiculo.add(new JLabel("Capacidad de pasajeros:"));
        formularioVehiculo.add(campoCapacidad);

        JButton botonGuardarVehiculo = new JButton("Guardar vehículo");
        JButton botonCancelarVehiculo = new JButton("Cancelar");

        JPanel botonesVehiculo = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesVehiculo.add(botonGuardarVehiculo);
        botonesVehiculo.add(botonCancelarVehiculo);

        formularioVehiculo.add(new JLabel(""));
        formularioVehiculo.add(botonesVehiculo);

        JLabel estadoVehiculo = new JLabel(" ");
        formularioVehiculo.add(new JLabel("Estado:"));
        formularioVehiculo.add(estadoVehiculo);

        botonGuardarVehiculo.addActionListener(_ -> {
            String codigo = campoCodigoVehiculo.getText().trim();
            String nombre = campoNombreVehiculo.getText().trim();
            String patente = campoPatente.getText().trim();
            String capacidadTexto = campoCapacidad.getText().trim();

            if (codigo.isBlank() || nombre.isBlank()
                    || patente.isBlank() || capacidadTexto.isBlank()) {
                estadoVehiculo.setText("Completa todos los campos.");
                return;
            }

            try {
                int capacidad = Integer.parseInt(capacidadTexto);

                if (capacidad <= 0) {
                    estadoVehiculo.setText("La capacidad debe ser mayor que cero.");
                    return;
                }

                gestorEntidades.agregar(
                        new Vehiculo(codigo, nombre, patente, capacidad)
                );
                estadoVehiculo.setText("Vehículo ingresado correctamente.");

                campoCodigoVehiculo.setText("");
                campoNombreVehiculo.setText("");
                campoPatente.setText("");
                campoCapacidad.setText("");

            } catch (NumberFormatException ex) {
                estadoVehiculo.setText("La capacidad debe ser un número entero.");
            } catch (IllegalArgumentException ex) {
                estadoVehiculo.setText(ex.getMessage());
            }
        });

        botonCancelarVehiculo.addActionListener(_ -> {
            campoCodigoVehiculo.setText("");
            campoNombreVehiculo.setText("");
            campoPatente.setText("");
            campoCapacidad.setText("");
            estadoVehiculo.setText(" ");

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        contenidoAdministracion.add(formularioVehiculo, "formularioVehiculo");
        JPanel formularioColaborador = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoCodigoColaborador = new JTextField();
        JTextField campoNombreColaborador = new JTextField();
        JTextField campoEmpresa = new JTextField();
        JTextField campoServicioPrestado = new JTextField();

        formularioColaborador.add(new JLabel("Código del colaborador:"));
        formularioColaborador.add(campoCodigoColaborador);

        formularioColaborador.add(new JLabel("Nombre:"));
        formularioColaborador.add(campoNombreColaborador);

        formularioColaborador.add(new JLabel("Empresa:"));
        formularioColaborador.add(campoEmpresa);

        formularioColaborador.add(new JLabel("Servicio prestado:"));
        formularioColaborador.add(campoServicioPrestado);

        JButton botonGuardarColaborador = new JButton("Guardar colaborador");
        JButton botonCancelarColaborador = new JButton("Cancelar");

        JPanel botonesColaborador = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesColaborador.add(botonGuardarColaborador);
        botonesColaborador.add(botonCancelarColaborador);

        formularioColaborador.add(new JLabel(""));
        formularioColaborador.add(botonesColaborador);

        JLabel estadoColaborador = new JLabel(" ");
        formularioColaborador.add(new JLabel("Estado:"));
        formularioColaborador.add(estadoColaborador);

        botonGuardarColaborador.addActionListener(_ -> {
            String codigo = campoCodigoColaborador.getText().trim();
            String nombre = campoNombreColaborador.getText().trim();
            String empresa = campoEmpresa.getText().trim();
            String servicio = campoServicioPrestado.getText().trim();

            if (codigo.isBlank() || nombre.isBlank()
                    || empresa.isBlank() || servicio.isBlank()) {
                estadoColaborador.setText("Completa todos los campos.");
                return;
            }

            try {
                gestorEntidades.agregar(
                        new ColaboradorExterno(codigo, nombre, empresa, servicio)
                );
                estadoColaborador.setText("Colaborador ingresado correctamente.");

                campoCodigoColaborador.setText("");
                campoNombreColaborador.setText("");
                campoEmpresa.setText("");
                campoServicioPrestado.setText("");

            } catch (IllegalArgumentException ex) {
                estadoColaborador.setText(ex.getMessage());
            }
        });

        botonCancelarColaborador.addActionListener(_ -> {
            campoCodigoColaborador.setText("");
            campoNombreColaborador.setText("");
            campoEmpresa.setText("");
            campoServicioPrestado.setText("");
            estadoColaborador.setText(" ");

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        contenidoAdministracion.add(formularioColaborador, "formularioColaborador");

        JPanel formularioItinerario = new JPanel(new GridLayout(0, 2, 8, 8));

        JTextField campoCodigoItinerario = new JTextField();

        JComboBox<Tour> selectorTourItinerario = new JComboBox<>();
        JComboBox<GuiaTuristico> selectorGuiaItinerario = new JComboBox<>();
        JComboBox<Vehiculo> selectorVehiculoItinerario = new JComboBox<>();

        JTextArea areaParadasItinerario = new JTextArea(5, 20);

        formularioItinerario.add(new JLabel("Código del itinerario:"));
        formularioItinerario.add(campoCodigoItinerario);

        formularioItinerario.add(new JLabel("Tour:"));
        formularioItinerario.add(selectorTourItinerario);

        formularioItinerario.add(new JLabel("Guía:"));
        formularioItinerario.add(selectorGuiaItinerario);

        formularioItinerario.add(new JLabel("Vehículo:"));
        formularioItinerario.add(selectorVehiculoItinerario);

        formularioItinerario.add(new JLabel("Paradas, una por línea:"));
        formularioItinerario.add(new JScrollPane(areaParadasItinerario));

        JButton botonGuardarItinerario = new JButton("Guardar itinerario");
        JButton botonCancelarItinerario = new JButton("Cancelar");

        JPanel botonesItinerario = new JPanel(new GridLayout(1, 2, 8, 8));
        botonesItinerario.add(botonGuardarItinerario);
        botonesItinerario.add(botonCancelarItinerario);

        formularioItinerario.add(new JLabel(""));
        formularioItinerario.add(botonesItinerario);

        JLabel estadoItinerario = new JLabel(" ");
        formularioItinerario.add(new JLabel("Estado:"));
        formularioItinerario.add(estadoItinerario);

        contenidoAdministracion.add(
                new JScrollPane(formularioItinerario),
                "formularioItinerario"
        );

        botonCrearItinerario.addActionListener(_ -> {
            selectorTourItinerario.removeAllItems();
            selectorGuiaItinerario.removeAllItems();
            selectorVehiculoItinerario.removeAllItems();

            for (Tour tour : gestorTours.obtenerTours()) {
                selectorTourItinerario.addItem(tour);
            }

            for (Object entidad : gestorEntidades.obtenerEntidades()) {
                if (entidad instanceof GuiaTuristico) {
                    selectorGuiaItinerario.addItem((GuiaTuristico) entidad);
                } else if (entidad instanceof Vehiculo) {
                    selectorVehiculoItinerario.addItem((Vehiculo) entidad);
                }
            }

            estadoItinerario.setText(
                    selectorTourItinerario.getItemCount() == 0
                            || selectorGuiaItinerario.getItemCount() == 0
                            || selectorVehiculoItinerario.getItemCount() == 0
                            ? "Registra un tour, un guía y un vehículo primero."
                            : "Selecciona los datos del itinerario."
            );

            tarjetasAdministracion.show(contenidoAdministracion, "formularioItinerario");
        });




        botonGuardarItinerario.addActionListener(_ -> {
            String codigo = campoCodigoItinerario.getText().trim();
            String textoParadas = areaParadasItinerario.getText().trim();

            Tour tour = (Tour) selectorTourItinerario.getSelectedItem();
            GuiaTuristico guia = (GuiaTuristico) selectorGuiaItinerario.getSelectedItem();
            Vehiculo vehiculo = (Vehiculo) selectorVehiculoItinerario.getSelectedItem();

            if (codigo.isBlank() || textoParadas.isBlank()
                    || tour == null || guia == null || vehiculo == null) {
                estadoItinerario.setText("Completa los datos y selecciona tour, guía y vehículo.");
                return;
            }

            ArrayList<String> paradas = new ArrayList<>();

            for (String parada : textoParadas.split("\\R")) {
                if (!parada.isBlank()) {
                    paradas.add(parada.trim());
                }
            }

            try {
                Itinerario itinerario =
                        new Itinerario(codigo, tour, guia, vehiculo, paradas);

                gestorItinerarios.agregarItinerario(itinerario);
                estadoItinerario.setText("Itinerario guardado correctamente.");

                campoCodigoItinerario.setText("");
                areaParadasItinerario.setText("");

            } catch (IllegalArgumentException ex) {
                estadoItinerario.setText(ex.getMessage());
            }
        });

        botonCancelarItinerario.addActionListener(_ -> {
            campoCodigoItinerario.setText("");
            areaParadasItinerario.setText("");
            estadoItinerario.setText(" ");

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        botonIngresarColaborador.addActionListener(_ ->
                tarjetasAdministracion.show(contenidoAdministracion, "formularioColaborador")
        );

        botonVerItinerarios.addActionListener(_ -> {
            if (gestorItinerarios.obtenerItinerarios().isEmpty()) {
                resultadoAdministracion.setText("No hay itinerarios registrados.");
            } else {
                StringBuilder texto = new StringBuilder();

                for (Itinerario itinerario : gestorItinerarios.obtenerItinerarios()) {
                    texto.append(itinerario).append("\n\n");
                }

                resultadoAdministracion.setText(texto.toString());
            }

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        botonIngresarVehiculo.addActionListener(_ ->
                tarjetasAdministracion.show(contenidoAdministracion, "formularioVehiculo")
        );

        botonIngresarGuia.addActionListener(_ ->
                tarjetasAdministracion.show(contenidoAdministracion, "formularioGuia")
        );

        botonAgregarTour.addActionListener(_ ->
                tarjetasAdministracion.show(contenidoAdministracion, "formularioTour")
        );

        botonVerToursAdmin.addActionListener(_ -> {
            StringBuilder texto = new StringBuilder();

            for (Tour tour : gestorTours.obtenerTours()) {
                texto.append(tour).append("\n\n");
            }

            if (texto.isEmpty()) {
                resultadoAdministracion.setText("No hay tours disponibles.");
            } else {
                resultadoAdministracion.setText(texto.toString());
            }

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        botonVerEntidades.addActionListener(_ -> {
            if (gestorEntidades.obtenerEntidades().isEmpty()) {
                resultadoAdministracion.setText("No hay entidades ingresadas.");
            } else {
                resultadoAdministracion.setText(
                        String.join("\n\n", gestorEntidades.resumirPorTipo())
                );
            }

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        botonVerReservas.addActionListener(_ -> {
            if (gestorReservas.obtenerReservas().isEmpty()) {
                resultadoAdministracion.setText("No hay reservas registradas.");
            } else {
                StringBuilder texto = new StringBuilder();

                for (Reserva reserva : gestorReservas.obtenerReservas()) {
                    texto.append(reserva).append("\n\n");
                }

                resultadoAdministracion.setText(texto.toString());
            }

            tarjetasAdministracion.show(contenidoAdministracion, "inicio");
        });

        panelAdministracion.add(accionesAdministracion, BorderLayout.WEST);
        panelAdministracion.add(contenidoAdministracion, BorderLayout.CENTER);

        pestanas.addTab("Cliente", panelCliente);
        pestanas.addTab("Administración", panelAdministracion);

        JButton botonSalir = new JButton("Salir de la aplicación");
        botonSalir.addActionListener(_ -> System.exit(0));

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(pestanas, BorderLayout.CENTER);
        panelPrincipal.add(botonSalir, BorderLayout.SOUTH);

        add(panelPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            SistemaLlanquihueGUI ventana = new SistemaLlanquihueGUI();
            ventana.setVisible(true);
        });
    }
}
