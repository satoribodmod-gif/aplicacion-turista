package data;

import model.Itinerario;

import java.util.ArrayList;

public class GestorItinerarios {

    private final ArrayList<Itinerario> itinerarios = new ArrayList<>();

    public void agregarItinerario(Itinerario itinerario) {
        if (itinerario == null) {
            throw new IllegalArgumentException("El itinerario no puede ser nulo.");
        }

        itinerarios.add(itinerario);
    }

    public ArrayList<Itinerario> obtenerItinerarios() {
        return itinerarios;
    }
}
