# Llanquihue Tour

Aplicación modular en Java para la gestión de Llanquihue Tour. Permite consultar y agregar tours, registrar guías, vehículos y colaboradores externos, crear reservas e itinerarios, y verlos desde las secciones de Cliente y Administración. Utiliza herencia, polimorfismo, colecciones, validaciones y una interfaz gráfica Swing.
## Funcionalidades

- Carga los tours iniciales desde `tours.txt`.
- Permite consultar los tours disponibles desde la pestaña Cliente.
- Permite que Administración agregue tours durante la ejecución.
- Permite registrar guías, vehículos y colaboradores externos.
- Permite que Cliente realice una reserva indicando sus datos, el tour, la fecha y la cantidad de pasajeros.
- Calcula y muestra el total de la reserva.
- Permite consultar las reservas por el RUT del cliente.
- Permite que Administración consulte todas las reservas y entidades registradas.
- Permite crear itinerarios asignando un tour, un guía, un vehículo y una lista ordenada de paradas.
- Permite consultar los itinerarios desde Cliente y Administración.
- Los tours agregados, las entidades, las reservas y los itinerarios se mantienen en memoria mientras la aplicación está abierta.

## Organización del sistema

### Personas y entidades de la agencia

`Persona` reúne nombres, apellidos, RUT y dirección. `Cliente` hereda de esta clase y agrega su código y correo.

`EntidadAgencia` contiene los datos comunes de código y nombre. `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno` heredan de ella e implementan `Registrable`, que define el método `mostrarResumen()`.

`GestorEntidades` conserva estas entidades en una colección y las distingue por tipo usando `instanceof`.

### Tours y reservas

`GestorDatos` lee los tours iniciales desde `tours.txt`. `GestorTours` mantiene la colección que comparten las pestañas Cliente y Administración.

`Reserva` relaciona un cliente con un tour y guarda la fecha y cantidad de pasajeros. También calcula el total. `GestorReservas` conserva las reservas y permite buscarlas por RUT.

### Itinerarios

`Itinerario` relaciona un tour, un guía y un vehículo. Guarda las paradas en el orden indicado. `GestorItinerarios` conserva los itinerarios para que Administración y Cliente puedan consultarlos.

### Servicios turísticos

`ServicioTuristico` es la superclase de `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`. Cada subclase implementa `mostrarInformacion()` con sus datos específicos.

## Estructura

```text
LlanquihueTourApp/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   ├── data/
        │   │   ├── GestorDatos.java
        │   │   ├── GestorEntidades.java
        │   │   ├── GestorItinerarios.java
        │   │   ├── GestorReservas.java
        │   │   ├── GestorServicios.java
        │   │   └── GestorTours.java
        │   ├── exception/
        │   │   └── RutInvalidoException.java
        │   ├── model/
        │   │   ├── Cliente.java
        │   │   ├── ColaboradorExterno.java
        │   │   ├── Direccion.java
        │   │   ├── Empleado.java
        │   │   ├── EntidadAgencia.java
        │   │   ├── ExcursionCultural.java
        │   │   ├── GuiaTuristico.java
        │   │   ├── Itinerario.java
        │   │   ├── PaseoLacustre.java
        │   │   ├── Persona.java
        │   │   ├── Registrable.java
        │   │   ├── Reserva.java
        │   │   ├── Rut.java
        │   │   ├── RutaGastronomica.java
        │   │   ├── ServicioTuristico.java
        │   │   ├── Tour.java
        │   │   └── Vehiculo.java
        │   ├── service/
        │   │   ├── PersonalService.java
        │   │   └── TourService.java
        │   └── ui/
        │       ├── GestionEntidadesGUI.java
        │       ├── Main.java
        │       ├── MainSemana8.java
        │       └── SistemaLlanquihueGUI.java
        └── resources/
            ├── personal.txt
            └── tours.txt
```

## Archivos de datos

Cada línea de `tours.txt` representa un tour. Los campos se separan con punto y coma y siguen este orden: `nombre;tipo;destino;precio`.

Cada línea de `personal.txt` representa un empleado. Los campos se separan con punto y coma y siguen este orden: `nombres;apellidos;rut;calle;numero;comuna;region;codigoEmpleado;cargo`.

El archivo `personal.txt` no debe incluir una línea de encabezado.

## Requisitos

- JDK 26
- IntelliJ IDEA
- Maven

### Clonar el repositorio

```bash
git clone https://github.com/satoribodmod-gif/aplicacion-turista.git
cd aplicacion-turista
```

## Cómo compilar y ejecutar

1. Abre en IntelliJ IDEA la carpeta raíz `LlanquihueTourApp`.
2. Confirma que el proyecto use JDK 26.
3. En IntelliJ IDEA, abre la ventana Maven y, en Lifecycle, ejecuta primero clean y luego compile.
4. En IntelliJ IDEA, abre `src/main/java/ui/SistemaLlanquihueGUI.java` y ejecuta la clase `SistemaLlanquihueGUI`.
5. Usa las pestañas Cliente y Administración para consultar tours, realizar reservas, registrar entidades y gestionar itinerarios.

`Main.java` conserva la versión de consola y `MainSemana8.java` la interfaz basica. La interfaz final se inicia desde `SistemaLlanquihueGUI`.