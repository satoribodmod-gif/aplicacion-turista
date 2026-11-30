package service;

import model.Tour;
import java.util.ArrayList;

public class TourService {

    public ArrayList<Tour> filtrarPorTipo(
            ArrayList<Tour> tours, String tipo) {

        ArrayList<Tour> resultado = new ArrayList<>();

        for (Tour tour : tours) {
            if (tour.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(tour);
            }
        }

        return resultado;

    }

}
