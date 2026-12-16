package data;

import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;

import java.util.ArrayList;

public class GestorEntidades {

    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        entidades.add(entidad);
    }

    public ArrayList<Registrable> obtenerEntidades() {
        return entidades;
    }

    private boolean datosPruebaCreados;

    public ArrayList<Registrable> crearEntidadesDePrueba() {
        if (!datosPruebaCreados) {
            agregar(new GuiaTuristico("GUI-001", "Ana Puebla", "Turismo lacustre"));
            agregar(new Vehiculo("VEH-001", "Minubús turístico", "ANDF-34", 12));
            agregar(new ColaboradorExterno(
                    "COL-001",
                    "María Cárdenas",
                    "Lago SUR",
                    "Traslados Lacustres"
            ));

            datosPruebaCreados = true;
        }

        return entidades;
    }

    public ArrayList<String> resumirPorTipo() {
        ArrayList<String> resumenes = new ArrayList<>();

        for (Registrable entidad : this.entidades) {
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                resumenes.add("Guía: " + guia.getNombre()
                        + " | Código: " + guia.getCodigo()
                        + " | Especialidad: " + guia.getEspecialidad());

            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                resumenes.add("Vehículo: " + vehiculo.getNombre()
                        + " | Patente: " + vehiculo.getPatente()
                        + " | Capacidad: " + vehiculo.getCapacidadPasajeros()
                        +" pasajeros.");

            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                resumenes.add("Colaborador: " + colaborador.getNombre()
                        + " | Empresa: " + colaborador.getEmpresa()
                        + " | Servicio: " + colaborador.getServicioPrestado());

            }
        }
        return resumenes;
    }

}
