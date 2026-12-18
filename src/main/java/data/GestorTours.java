package data;

import model.Tour;

import java.util.ArrayList;

public class GestorTours {

    private final ArrayList<Tour> tours = new ArrayList<>();

    public void agregarTour(Tour tour) {
        if (tour == null) {
            throw new IllegalArgumentException("El campo no puede estar vacío.");
        }
        tours.add(tour);
    }

    public void cargarTours(ArrayList<Tour> toursIniciales) {
        if (toursIniciales == null) {
            return;
        }
        for (Tour tour : toursIniciales) {
            agregarTour(tour);
        }
    }

    public ArrayList<Tour> obtenerTours() {
        return tours;
    }
}
