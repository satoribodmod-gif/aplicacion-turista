package service;

import model.Empleado;
import java.util.ArrayList;

public class PersonalService {

    public ArrayList<Empleado> filtrarPorCargo(
            ArrayList<Empleado> empleados, String cargo) {

        ArrayList<Empleado> resultado = new ArrayList<>();

        for (Empleado empleado : empleados) {
            if (empleado.getCargo().equalsIgnoreCase(cargo)) {
                resultado.add(empleado);
            }

        }
        return resultado;

    }

    public ArrayList<Empleado> buscarPorNombre(
            ArrayList<Empleado> empleados, String nombre) {

        ArrayList<Empleado> resultado = new ArrayList<>();

        for (Empleado empleado : empleados) {
            if (empleado.getNombres().equalsIgnoreCase(nombre)) {
                resultado.add(empleado);
            }
        }
        return resultado;

    }


}
