package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

import java.util.ArrayList;

public class GestorEntidades {

    public ArrayList<Registrable> crearEntidadesDePrueba() {
        ArrayList<Registrable> entidades = new ArrayList<>();

        entidades.add(new GuiaTuristico("GUI-001", "Ana Puebla", "Turismo lacustre"));

        entidades.add(new Vehiculo("VEH-001", "Minubús turístico", "ANDF-34", 12));

        entidades.add(new ColaboradorExterno("COL-001", "María Cárdenas", "Lago SUR", "Traslados Lacustres"));

        return entidades;
    }

    public ArrayList<String> resumirPorTipo(ArrayList<Registrable> entidades) {
        ArrayList<String> resumenes = new ArrayList<>();

        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico) {
                resumenes.add("Guía: " + entidad.mostrarResumen());
            } else if (entidad instanceof Vehiculo) {
                resumenes.add("Vehículo: " + entidad.mostrarResumen());
            } else if (entidad instanceof ColaboradorExterno) {
                resumenes.add("Colaborador: " + entidad.mostrarResumen());
            }
        }
        return resumenes;
    }

}
