package vista;

import modelo.ModeloHidratacion;

public class VistaHidratacion {

    public void mostrarMenu() {
        System.out.println("\n--- CONTROL DE HIDRATACIÓN ---");
        System.out.println("1. Registrar Ingesta de Agua");
        System.out.println("2. Establecer Meta Diaria");
        System.out.println("3. Ver Progreso Diario y Meta");
        System.out.println("4. Volver al Menú Principal");
        System.out.print("Ingrese su opción: ");
    }

    public void mostrarRegistroRapido(ModeloHidratacion m, int cantidadAntes) {
        System.out.println("\nRegistro de " + (m.getAcumuladoDiario() - cantidadAntes) + " ml añadido.");
        System.out.println("\n--- PROGRESO RÁPIDO ---");
        System.out.println("Meta Diaria: " + m.getMetaDiaria() + " ml");
        System.out.println("Acumulado Hoy: " + m.getAcumuladoDiario() + " ml (Antes eran " + cantidadAntes + " ml)");
        System.out.println("Progreso: " + m.generarBarraProgreso() + " " + m.calcularPorcentaje() + "% (" + m.getAcumuladoDiario() + "/" + m.getMetaDiaria() + ")");
        System.out.println("\nPresione [ENTER] para continuar...");
    }

    public void mostrarMetaActual(int meta) {
        System.out.println("\n--- ESTABLECER META DIARIA DE HIDRATACIÓN ---");
        System.out.println("Meta diaria actual: " + meta + " ml.");
        System.out.print("Ingrese la nueva meta diaria (ml): ");
    }

    public void confirmarNuevaMeta(int meta) {
        System.out.println("\nMeta diaria de hidratación actualizada a " + meta + " ml con éxito.\n");
    }

    public void mostrarProgreso(ModeloHidratacion m) {
        System.out.println("\n--- PROGRESO DE HIDRATACIÓN DIARIA ---");
        System.out.println("Meta Diaria: " + m.getMetaDiaria() + " ml");
        System.out.println("Ingesta Acumulada: " + m.getAcumuladoDiario() + " ml");
        System.out.println("Falta: " + (m.getMetaDiaria() - m.getAcumuladoDiario()) + " ml");
        System.out.println("Progreso: " + m.generarBarraProgreso() + " " + m.calcularPorcentaje() + "%\n");
        System.out.println("Historial de Hoy:");
        m.getHistorial().forEach(r -> System.out.println("- " + r));
        System.out.println("\nPresione [ENTER] para volver al menú...");
    }
}


