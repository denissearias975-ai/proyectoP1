package vista;

import java.util.List;

public class VistaSostenibilidad {

    // Mostrar el mensaje para registrar acciones de sostenibilidad
    public void mostrarRegistroAcciones() {
        System.out.println("\n--- REGISTRO DIARIO DE SOSTENIBILIDAD (" + java.time.LocalDate.now() + ") ---");
        System.out.println("Marque las acciones que realizó hoy (ingrese los números separados por coma, ej: 1, 3):");
        System.out.println("1. Usé transporte público, bicicleta o caminé.");
        System.out.println("2. No realicé impresiones.");
        System.out.println("3. No utilicé envases descartables (usé mi termo/taza).");
        System.out.println("4. Separé y reciclé materiales (vidrio, plástico, papel).");
    }

    // Mostrar las acciones de sostenibilidad registradas
    public void mostrarAccionesRegistradas(List<String> acciones) {
        System.out.println("\n----------------------------------------");
        System.out.println("Acciones de sostenibilidad registradas:");
        for (String accion : acciones) {
            System.out.println("- " + accion);
        }
    }

    // Mostrar el mensaje de puntos acumulados
    public void mostrarPuntosAcumulados(int puntos) {
        System.out.println("\n¡Excelente contribución al planeta hoy!");
        System.out.println("Puntos de Sostenibilidad Acumulados: +" + puntos);
    }

    // Mostrar el resumen semanal
    public void mostrarResumenSemanal(String resumen) {
        System.out.println(resumen);
    }

    // Método para mostrar el menú principal
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ DE SOSTENIBILIDAD ---");
        System.out.println("1. Registrar Acciones de Sostenibilidad");
        System.out.println("2. Ver Resumen Semanal");
        System.out.println("0. Salir");
    }
}

