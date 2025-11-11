
package controlador;

import java.util.Scanner;
import modelo.ModeloHidratacion;
import vista.VistaHidratacion;

public class ControladorHidratacion {

    private ModeloHidratacion modelo;
    private VistaHidratacion vista;
    private Scanner sc = new Scanner(System.in);

    public ControladorHidratacion(ModeloHidratacion modelo, VistaHidratacion vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1 -> registrarIngesta();
                case 2 -> establecerMeta();
                case 3 -> verProgreso();
                case 4 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        } while(opcion != 4);
    }

    private void registrarIngesta() {
        System.out.println("\n--- REGISTRAR INGESTA DE AGUA ---");
        System.out.print("Ingrese cantidad (ml): ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        int antes = modelo.getAcumuladoDiario();
        modelo.registrarIngesta(cantidad);
        vista.mostrarRegistroRapido(modelo, antes);
        sc.nextLine();
    }

    private void establecerMeta() {
        vista.mostrarMetaActual(modelo.getMetaDiaria());
        int nuevaMeta = sc.nextInt();
        sc.nextLine();

        System.out.print("¿Confirmar nueva meta (" + nuevaMeta + " ml)? (S/N): ");
        String conf = sc.nextLine();

        if (conf.equalsIgnoreCase("S")) {
            modelo.establecerMeta(nuevaMeta);
            vista.confirmarNuevaMeta(nuevaMeta);
        }

        System.out.println("Presione [ENTER] para continuar...");
        sc.nextLine();
    }

    private void verProgreso() {
        vista.mostrarProgreso(modelo);
        sc.nextLine();
    }
}
