package vista;

import modelo.ModeloTecnicasEnfoque;
import java.util.ArrayList;

public class VistaTecnicasEnfoque {

    public void mostrarMenu() {
        System.out.println("\n--- TÉCNICAS DE ENFOQUE ---");
        System.out.println("1. Iniciar Pomodoro (25 min Trabajo / 5 min Descanso)");
        System.out.println("2. Iniciar Deep Work (Sesión de 90 min)");
        System.out.println("3. Volver al Menú Principal");
        System.out.print("Ingrese su opción: ");
    }

    public void mostrarListaActividades(ArrayList<ModeloTecnicasEnfoque.Actividad> actividades) {
        System.out.println("\nSeleccione la Actividad a trabajar:");
        System.out.println("ID | TIPO      | NOMBRE");
        System.out.println("---|-----------|--------------------------------");

        for (ModeloTecnicasEnfoque.Actividad a : actividades) {
            System.out.printf("%-3d| %-10s| %s\n", a.getId(), a.getTipo(), a.getNombre());
        }
        System.out.print("\nIngrese ID de la actividad (o 0 para salir): ");
    }

    public void mostrarInicioPomodoro(String nombreActividad, int ciclo) {
        System.out.println("\n>>> INICIANDO TRABAJO EN '" + nombreActividad + "' <<<");
        System.out.println("Técnica: Pomodoro | Ciclo: " + ciclo + "/4");
        System.out.println("Tiempo de Trabajo: 25:00 minutos restantes");
        System.out.println("[Presione ENTER para simular fin del trabajo]");
    }

    public void mostrarDescanso() {
        System.out.println("\n--- ¡TIEMPO DE TRABAJO TERMINADO! ---");
        System.out.println("Ahora toma un DESCANSO: 05:00 minutos");
        System.out.println("Presione [ENTER] para iniciar descanso...");
    }

    public void mostrarDeepWork(String nombreActividad) {
        System.out.println("\n>>> SESIÓN DE DEEP WORK INICIADA <<<");
        System.out.println("Actividad: " + nombreActividad);
        System.out.println("Duración: 90:00 minutos (simulada)");
        System.out.println("Presione ENTER para finalizar...");
    }
}
