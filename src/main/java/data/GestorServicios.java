package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {

    public ServicioTuristico[] crearServiciosDePrueba() {
        return new ServicioTuristico[] {
                new RutaGastronomica("Ruta de sabores", 4, 5),
                new RutaGastronomica("Sabores de Linares", 3, 4),
                new PaseoLacustre("Circuito del lago", 2, "Lancha"),
                new PaseoLacustre("Navegación a Isla Quiriquina", 3, "Catamarán"),
                new ExcursionCultural("Recorrido cultural", 3, "Museo Histórico"),
                new ExcursionCultural("Caminos patrimoniales", 2, "Museo de Frutillar")
        };
    }

}
