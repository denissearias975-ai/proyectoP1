package vista;
import java.util.List;

public class VistaSueno {

    // Método para mostrar el mensaje de registro de horas de sueño
    public void mostrarRegistroHorasDeSueno() {
        System.out.println("--- REGISTRAR HORAS DE SUEÑO ---");
    }

    // Método para mostrar el resultado de las horas registradas
    public void mostrarResultado(double horasDormidas) {
        System.out.println("\n----------------------------------------");
        System.out.println("Calculando...");
        System.out.printf("Se han registrado %.1f horas de sueño.\n", horasDormidas);
    }

    // Método para mostrar el resumen del sueño
    public void mostrarResumenDeSueño(double horasDormidas) {
        double recomendacion = 8.0;
        String metaAlcanzada = horasDormidas >= recomendacion ? "Sí" : "NO";
        double faltante = recomendacion - horasDormidas;

        System.out.println("\n--- RESUMEN DE HOY ---");
        System.out.printf("Sueño Registrado: %.1f horas\n", horasDormidas);
        System.out.printf("Recomendación Estándar: %.1f horas\n", recomendacion);
        System.out.printf("Meta alcanzada: %s. Faltan %.1f horas.\n", metaAlcanzada, faltante);
        System.out.println("----------------------------------------");
    }

    // Método para mostrar el reporte semanal
    public void mostrarReporteSemanal(String reporte) {
        System.out.println(reporte);
    }

    // Método para mostrar el menú principal
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Registrar Horas de Sueño");
        System.out.println("2. Mostrar Reporte Semanal");
        System.out.println("0. Salir");
    }
}

