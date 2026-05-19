package ui;

import java.util.Scanner;
import model.ParqueController;

/**
 * Clase de interfaz de usuario del sistema MagicWorld.
 * Contiene el metodo main y el menu de opciones.
 * Se comunica con la clase Parque (controladora) para ejecutar las operaciones.
 */
public class MagicWorldEjecutable {

    // Objeto controlador del parque
    private ParqueController controller;
    private Scanner scanner;

    public MagicWorldEjecutable() {

        controller = new ParqueController("MagicWorld");
        scanner = new Scanner(System.in);

    }

    public static void main(String[] args) {
        MagicWorldEjecutable exe = new MagicWorldEjecutable();
        exe.mostrarMenuPrincipal();

    }

    // ---------------------------------------------------------------
    // MENU
    // ---------------------------------------------------------------
    public void mostrarMenuPrincipal() {
        System.out.println("=============================================");
        System.out.println("  Bienvenido al Sistema de Gestion MagiWorld");
        System.out.println("=============================================");

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n----- MENU PRINCIPAL -----");
            System.out.println("1. Registrar Montanna Rusa");
            System.out.println("2. Registrar Espectaculo en Vivo");
            System.out.println("3. Registrar Atraccion Acuatica");
            System.out.println("4. Registrar visitantes");
            System.out.println("5. Ver ingresos diarios");
            System.out.println("6. Ver atracciones con mantenimiento");
            System.out.println("7. Generar reporte de operaciones");
            System.out.println("8. Generar clasificacion Riesgo");
            System.out.println("0. Salir");
            System.out.println("--------------------------");
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarMontanaRusa();
                    break;
                case 2:
                    registrarEspectaculoEnVivo();
                    break;
                case 3:
                    registrarAtraccionAcuatica();
                    break;
                case 4:
                    registrarVisitantesAtraccion();
                    break;
                case 5:
                    mostrarIngresosDiarios();
                    break;
                case 6:
                    mostrarAtraccionesConMantenimiento();
                    break;
                case 7:
                    generarReporteOperaciones();
                    break;
                case 8:
                    generarClasificacionRiesgo();
                    break;
                case 0:
                    System.out.println("\nHasta luego. Cerrando el sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
            }
        }

        scanner.close();
    }

    // ---------------------------------------------------------------
    // REGISTRO DE ATRACCIONES
    // ---------------------------------------------------------------

    /**
     * Solicita los datos al usuario y registra una Montanna Rusa.
     */
    public void registrarMontanaRusa() {
        System.out.println("\n-- Registrar Montanna Rusa --");
        String nombre = leerTexto("Nombre de la atraccion: ");
        String zona = leerTexto("Zona de ubicacion: ");
        int capacidad = leerEntero("Capacidad maxima (personas): ");
        int edadMinima = leerEntero("Edad minima permitida (annos): ");
        double precio = leerDecimal("Precio de entrada ($): ");
        double velocidad = leerDecimal("Velocidad maxima (km/h): ");

        // Completar para cumplir con el requerimiento
    }

    /**
     * Solicita los datos al usuario y registra un Espectaculo en Vivo.
     */
    public void registrarEspectaculoEnVivo() {
        System.out.println("\n-- Registrar Espectaculo en Vivo --");
        String nombre = leerTexto("Nombre del espectaculo: ");
        String zona = leerTexto("Zona de ubicacion: ");
        int capacidad = leerEntero("Capacidad maxima (personas): ");
        int edadMinima = leerEntero("Edad minima permitida (annos): ");
        double precio = leerDecimal("Precio de entrada ($): ");
        int actores = leerEntero("Numero de actores: ");
        int duracion = leerEntero("Duracion en minutos: ");

        // Completar para cumplir con el requerimiento
    }

    /**
     * Solicita los datos al usuario y registra una Atraccion Acuatica.
     */
    public void registrarAtraccionAcuatica() {
        System.out.println("\n-- Registrar Atraccion Acuatica --");
        String nombre = leerTexto("Nombre de la atraccion: ");
        String zona = leerTexto("Zona de ubicacion: ");
        int capacidad = leerEntero("Capacidad maxima (personas): ");
        int edadMinima = leerEntero("Edad minima permitida (anos): ");
        double precio = leerDecimal("Precio de entrada ($): ");
        boolean olas = leerBooleano("Usa olas artificiales? (s/n): ");
        double profundidad = leerDecimal("Profundidad en metros: ");

        // Completar para cumplir con el requerimiento
    }

    /**
     * Solicita el nombre de una atraccion y registra la cantidad
     * de visitantes recibidos durante el dia.
     */
    public void registrarVisitantesAtraccion() {
        System.out.println("\n-- Registrar visitantes por dia --");

        String nombreAtraccion = leerTexto("Nombre de la atraccion: ");
        int visitantes = leerEntero("Cantidad de visitantes del dia: ");
        if (visitantes < 0) {
            System.out.println("La cantidad de visitantes no puede ser negativa.");

            controller.registrarVisitantes(nombreAtraccion, visitantes);
        }
    }

    public void mostrarIngresosDiarios() {
        controller.mostrarIngresosDiarios();
    }

    public void mostrarAtraccionesConMantenimiento() {
        controller.mostrarAtraccionesConMantenimiento();
    }

    public void generarReporteOperaciones() {
        controller.generarReporteOperaciones();
    }

    public void generarClasificacionRiesgo() {
        controller.generarClasificacionRiesgo();
    }

    // ---------------------------------------------------------------
    // METODOS DE LECTURA (utilitarios de consola)
    // ---------------------------------------------------------------

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public int leerEntero(String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = Integer.parseInt(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero entero valido.");
            }
        }
        return valor;
    }

    public double leerDecimal(String mensaje) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                valor = Double.parseDouble(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero valido (use punto para decimales).");
            }
        }
        return valor;
    }

    public boolean leerBooleano(String mensaje) {
        System.out.print(mensaje);
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("si");
    }
}
