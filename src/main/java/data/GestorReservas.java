package data;

import model.Reserva;

import java.util.ArrayList;

public class GestorReservas {

    private final ArrayList<Reserva> reservas = new ArrayList<>();

    public void agregarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("La reserva no puede ser nula.");
        }

        reservas.add(reserva);
    }

    public ArrayList<Reserva> obtenerReservas() {
        return reservas;
    }

    public ArrayList<Reserva> buscarPorRutCliente(String rut) {
        ArrayList<Reserva> resultado = new ArrayList<>();

        if (rut == null || rut.isBlank()) {
            return resultado;
        }

        for (Reserva reserva : reservas) {
            String rutCliente = reserva.getCliente().getRut().getNumero();

            if (rutCliente.equalsIgnoreCase(rut.trim())) {
                resultado.add(reserva);
            }
        }

        return resultado;
    }
}
