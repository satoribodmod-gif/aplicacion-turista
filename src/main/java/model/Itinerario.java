package model;

import java.util.ArrayList;

/**
 * Representa el recorrido planificado para un tour.
 */
public class Itinerario {

    private String codigoItinerario;
    private Tour tour;
    private GuiaTuristico guia;
    private Vehiculo vehiculo;
    private ArrayList<String> paradas = new ArrayList<>();

    public Itinerario(
            String codigoItinerario,
            Tour tour,
            GuiaTuristico guia,
            Vehiculo vehiculo,
            ArrayList<String> paradas
    ) {
        if (codigoItinerario == null || codigoItinerario.isBlank()) {
            throw new IllegalArgumentException("El código del itinerario no puede estar vacío.");
        }
        if (tour == null || guia == null || vehiculo == null) {
            throw new IllegalArgumentException("El itinerario debe tener tour, guía y vehículo.");
        }
        if (paradas == null || paradas.isEmpty()) {
            throw new IllegalArgumentException("El itinerario debe tener al menos una parada.");
        }

        for (String parada : paradas) {
            if (parada == null || parada.isBlank()) {
                throw new IllegalArgumentException("Las paradas no pueden estar vacías.");
            }
        }

        this.codigoItinerario = codigoItinerario.trim();
        this.tour = tour;
        this.guia = guia;
        this.vehiculo = vehiculo;
        this.paradas = new ArrayList<>(paradas);
    }

    public String getCodigoItinerario() {
        return codigoItinerario;
    }

    public void setCodigoItinerario(String codigoItinerario) {
        if (codigoItinerario == null || codigoItinerario.isBlank()) {
            throw new IllegalArgumentException("El código del itinerario no puede estar vacío.");
        }
        this.codigoItinerario = codigoItinerario.trim();
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        if (tour == null) {
            throw new IllegalArgumentException("El itinerario debe tener un tour.");
        }
        this.tour = tour;
    }

    public GuiaTuristico getGuia() {
        return guia;
    }

    public void setGuia(GuiaTuristico guia) {
        if (guia == null) {
            throw new IllegalArgumentException("El itinerario debe tener un guía.");
        }
        this.guia = guia;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El itinerario debe tener un vehículo.");
        }
        this.vehiculo = vehiculo;
    }

    public ArrayList<String> getParadas() {
        return new ArrayList<>(paradas);
    }

    public void setParadas(ArrayList<String> paradas) {
        if (paradas == null || paradas.isEmpty()) {
            throw new IllegalArgumentException("El itinerario debe tener al menos una parada.");
        }

        for (String parada : paradas) {
            if (parada == null || parada.isBlank()) {
                throw new IllegalArgumentException("Las paradas no pueden estar vacías.");
            }
        }

        this.paradas = new ArrayList<>(paradas);
    }

    public void agregarParada(String parada) {
        if (parada == null || parada.isBlank()) {
            throw new IllegalArgumentException("La parada no puede estar vacía.");
        }

        paradas.add(parada.trim());
    }

    @Override
    public String toString() {
        return "Itinerario: " + codigoItinerario
                + "\nTour: " + tour.getNombre()
                + "\nGuía: " + guia.getNombre()
                + "\nVehículo: " + vehiculo.getNombre()
                + "\nParadas: " + String.join(" -> ", paradas);
    }

}
