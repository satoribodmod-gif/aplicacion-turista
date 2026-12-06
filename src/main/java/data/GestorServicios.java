package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public List<ServicioTuristico> crearServiciosDePrueba() {
        List<ServicioTuristico> servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica("Ruta de sabores", 4, 5));
        servicios.add(new RutaGastronomica("Sabores de Frutillar", 3, 4));
        servicios.add(new PaseoLacustre("Circuito del lago", 2, "Lancha"));
        servicios.add(new PaseoLacustre("Navegación a Isla Huar", 3, "Catamarán"));
        servicios.add(new ExcursionCultural("Recorrido cultural", 3, "Museo Colonial Alemán de Frutillar"));
        servicios.add(new ExcursionCultural("Caminos patrimoniales", 2, "Museo de Frutillar"));

        return servicios;

    }

}
