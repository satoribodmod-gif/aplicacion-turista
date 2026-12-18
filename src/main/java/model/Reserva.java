package model;

import java.time.LocalDate;

/**
 * Representa la reserva de un tour realizada por un cliente.
 */
public class Reserva {

    private String codigoReserva;
    private Cliente cliente;
    private Tour tour;
    private LocalDate fechaTour;
    private int cantidadPasajeros;
    private String estado;

    public Reserva(
            String codigoReserva,
            Cliente cliente,
            Tour tour,
            LocalDate fechaTour,
            int cantidadPasajeros
    ) {
        if (codigoReserva == null || codigoReserva.isBlank()) {
            throw new IllegalArgumentException("El código de reserva no puede estar vacío.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("La reserva debe tener un cliente.");
        }
        if (tour == null) {
            throw new IllegalArgumentException("La reserva debe tener un tour.");
        }
        if (fechaTour == null || fechaTour.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha del tour debe ser hoy o posterior.");
        }
        if (cantidadPasajeros <= 0) {
            throw new IllegalArgumentException("La cantidad de pasajeros debe ser mayor que cero.");
        }

        this.codigoReserva = codigoReserva.trim();
        this.cliente = cliente;
        this.tour = tour;
        this.fechaTour = fechaTour;
        this.cantidadPasajeros = cantidadPasajeros;
        this.estado = "Confirmada";
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        if (codigoReserva == null || codigoReserva.isBlank()) {
            throw new IllegalArgumentException("El código de reserva no puede estar vacío.");
        }
        this.codigoReserva = codigoReserva.trim();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("La reserva debe tener un cliente.");
        }
        this.cliente = cliente;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        if (tour == null) {
            throw new IllegalArgumentException("La reserva debe tener un tour.");
        }
        this.tour = tour;
    }

    public LocalDate getFechaTour() {
        return fechaTour;
    }

    public void setFechaTour(LocalDate fechaTour) {
        if (fechaTour == null || fechaTour.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha del tour debe ser hoy o posterior.");
        }
        this.fechaTour = fechaTour;
    }

    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }

    public void setCantidadPasajeros(int cantidadPasajeros) {
        if (cantidadPasajeros <= 0) {
            throw new IllegalArgumentException("La cantidad de pasajeros debe ser mayor que cero.");
        }
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        this.estado = estado.trim();
    }

    public long calcularTotal() {
        return (long) tour.getPrecio() * cantidadPasajeros;
    }

    @Override
    public String toString() {
        return "Reserva: " + codigoReserva
                + " | Cliente: " + cliente.getNombres() + " " + cliente.getApellidos()
                + " | RUT: " + cliente.getRut().getNumero()
                + " | Tour: " + tour.getNombre()
                + " | Fecha: " + fechaTour
                + " | Pasajeros: " + cantidadPasajeros
                + " | Total: $" + calcularTotal()
                + " | Estado: " + estado;
    }


}
