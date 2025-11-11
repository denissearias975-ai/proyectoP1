
package controlador;
import modelo.ModeloSostenibilidad;
import vista.VistaSostenibilidad;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ControladorSostenibilidad {

    private ModeloSostenibilidad modeloSostenibilidad;
    private VistaSostenibilidad vistaSostenibilidad;

    public ControladorSostenibilidad() {
        modeloSostenibilidad = new ModeloSostenibilidad();
        vistaSostenibilidad = new VistaSostenibilidad();
    }

    // Método para registrar las acciones de sostenibilidad
    public void registrarAcciones() {
        vistaSostenibilidad.mostrarRegistroAcciones();

        // Pedir al usuario las acciones realizadas
        String selecciones = pedirAcciones();
        List<String> acciones = Arrays.stream(selecciones.split(","))
                                      .map(String::trim)
                                      .collect(Collectors.toList());

        // Registrar las acciones en el modelo
        modeloSostenibilidad.registrarAcciones(acciones);

        // Mostrar las acciones registradas
        vistaSostenibilidad.mostrarAccionesRegistradas(modeloSostenibilidad.getAccionesRealizadas());

        // Mostrar los puntos acumulados
        vistaSostenibilidad.mostrarPuntosAcumulados(modeloSostenibilidad.getPuntosAcumulados());
    }

    // Mostrar el reporte semanal de sostenibilidad
    public void mostrarResumenSemanal() {
        String resumen = modeloSostenibilidad.generarResumenSemanal();
        vistaSostenibilidad.mostrarResumenSemanal(resumen);
    }

    // Método para manejar la interacción con el usuario
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            // Mostrar el menú
            vistaSostenibilidad.mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine();  // Consumir el salto de línea después de la opción
            switch (opcion) {
                case 1:
                    registrarAcciones();
                    break;
                case 2:
                    mostrarResumenSemanal();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    // Método para pedir las acciones realizadas por el usuario
    private String pedirAcciones() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese sus selecciones: ");
        return scanner.nextLine(); // Leer las selecciones
    }
}
