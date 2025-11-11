package controlador;
import java.util.Scanner;
import vista.VistaSueno;
import modelo.ModeloSueno;
public class ControladorSueno {

    private ModeloSueno modeloSueno;
    private VistaSueno vistaSueno;

    public ControladorSueno() {
        modeloSueno = new ModeloSueno();
        vistaSueno = new VistaSueno();
    }

    // Método para registrar las horas de sueño
    public void registrarHorasDeSueño() {
        vistaSueno.mostrarRegistroHorasDeSueno();

        // Pedir las horas de acostarse y despertar
        String horaAcostarse = pedirHoraDeAcostarse();
        String horaDespertar = pedirHoraDeDespertar();

        // Registrar las horas de sueño en el modelo
        double horasDormidas = modeloSueno.registrarHorasDeSueno(horaAcostarse, horaDespertar);
        vistaSueno.mostrarResultado(horasDormidas);

        // Mostrar el resumen del día
        vistaSueno.mostrarResumenDeSueño(horasDormidas);
    }

    // Método para mostrar el reporte semanal
    public void mostrarReporteSemanal() {
        String reporte = modeloSueno.reporteSemanal();
        vistaSueno.mostrarReporteSemanal(reporte);
    }

    // Método para manejar la interacción
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            vistaSueno.mostrarMenu();
            int opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    registrarHorasDeSueño();
                    break;
                case 2:
                    mostrarReporteSemanal();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    // Métodos para pedir las horas de sueño al usuario
    private String pedirHoraDeAcostarse() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la hora en que se acostó (Formato HH:MM, 24h): ");
        return scanner.nextLine();
    }

    private String pedirHoraDeDespertar() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la hora en que despertó (Formato HH:MM, 24h): ");
        return scanner.nextLine();
    }
}

