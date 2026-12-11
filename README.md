# Llanquihue Tour

Aplicación de consola en Java para consultar información turística y gestionar empleados asociados a la agencia Llanquihue Tour. El programa carga datos desde archivos de texto, los almacena en colecciones y permite mostrarlos, filtrarlos y buscarlos.

## Funcionalidades

- Carga tours desde `tours.txt` y los muestra por consola.
- Filtra los tours gastronómicos.
- Carga empleados desde `personal.txt` y los almacena en una `ArrayList`.
- Muestra a los empleados con sus datos personales, dirección, código y cargo.
- Filtra a los empleados con el cargo de guía turístico.
- Busca empleados por nombre, sin distinguir entre mayúsculas y minúsculas.
- Comprueba el formato básico del RUT y omite registros con un RUT inválido.
- La lógica de filtros y búsqueda está organizada en el paquete service.
- Modela servicios turísticos con una superclase común y subclases especializadas.
- Gestiona seis servicios turísticos en una List<ServicioTuristico>.
- Muestra la información de cada servicio con polimorfismo mediante mostrarInformacion().
- Filtra los servicios turísticos para mostrar los que duran más de dos horas.
- Permite ingresar guías turísticos y vehículos mediante una interfaz gráfica con JOptionPane.
- Muestra el resumen de las entidades ingresadas usando la interfaz Registrable.
- Permite consultar los tours y el personal guardados en sus archivos de texto.
- Permite revisar los servicios turísticos de ejemplo desde el menú gráfico.
- Usa instanceof para identificar guías, vehículos y colaboradores externos.

## Entidades registrables de Semana 8

La interfaz `Registrable` define el método `mostrarResumen()`. La clase abstracta `EntidadAgencia` comparte el código y el nombre de las entidades.

`GuiaTuristico`, `Vehiculo` y `ColaboradorExterno` extienden `EntidadAgencia`, implementan `Registrable` y generan resúmenes propios. `GestorEntidades` reúne estas entidades en una `ArrayList<Registrable>` y utiliza `instanceof` para distinguir sus tipos.

`GestionEntidadesGUI` presenta un menú con opciones para ingresar guías y vehículos, mostrar las entidades ingresadas y consultar los tours, el personal y los servicios turísticos.

## Jerarquía de servicios de Semanas 6 y 7

`ServicioTuristico` es la superclase y contiene el nombre y la duración en horas. Sus subclases agregan información específica:

- `RutaGastronomica`: número de paradas.
- `PaseoLacustre`: tipo de embarcación.
- `ExcursionCultural`: lugar histórico.

`GestorServicios` almacena seis servicios en una `List<ServicioTuristico>`. Cada subclase sobrescribe `mostrarInformacion()` para presentar sus datos específicos. `Main` recorre la lista y llama a ese método mediante referencias de tipo `ServicioTuristico`.

## Estructura

```text
src/
└── main/
    ├── java/
    │   ├── data/
    │   │   ├── GestorDatos.java
    │   │   ├── GestorEntidades.java
    │   │   └── GestorServicios.java
    │   ├── exception/
    │   │   └── RutInvalidoException.java
    │   ├── model/
    │   │   ├── ColaboradorExterno.java
    │   │   ├── Direccion.java
    │   │   ├── Empleado.java
    │   │   ├── EntidadAgencia.java
    │   │   ├── ExcursionCultural.java
    │   │   ├── GuiaTuristico.java
    │   │   ├── PaseoLacustre.java
    │   │   ├── Persona.java
    │   │   ├── Registrable.java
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
    │       └── MainSemana8.java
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

## Cómo compilar y ejecutar

1. Abre en IntelliJ IDEA la carpeta raíz del proyecto.
2. Confirma que el proyecto use JDK 26.
3. Abre una terminal en la carpeta raíz y ejecuta `mvn clean compile`.
4. Abre `src/main/java/ui/MainSemana8.java` y ejecuta la clase `MainSemana8`.
5. En el menú, elige una opción para ingresar entidades o consultar tours, personal y servicios turísticos.

Para ejecutar la versión de consola desarrollada en semanas anteriores, abre y ejecuta `src/main/java/ui/Main.java`.