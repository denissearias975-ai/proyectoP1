package controlador;

import java.util.Scanner;
import modelo.ModeloTecnicasEnfoque;
import vista.VistaTecnicasEnfoque;

public class ControladorTecnicasEnfoque {

    private ModeloTecnicasEnfoque modelo;
    private VistaTecnicasEnfoque vista;
    private Scanner sc = new Scanner(System.in);

    public ControladorTecnicasEnfoque(ModeloTecnicasEnfoque modelo, VistaTecnicasEnfoque vista) {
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
                case 1 -> iniciarPomodoro();
                case 2 -> iniciarDeepWork();
                case 3 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }

        } while(opcion != 3);
    }

    private void iniciarPomodoro() {
        if (modelo.getActividades().isEmpty()) {
            System.out.println("No hay actividades registradas.");
            return;
        }

        vista.mostrarListaActividades(modelo.getActividades());
        int id = sc.nextInt(); sc.nextLine();
        if (id == 0) return;

        ModeloTecnicasEnfoque.Actividad act = modelo.buscarActividadPorId(id);
        if (act == null) {
            System.out.println("ID inválido.");
            return;
        }

        for (int ciclo = 1; ciclo <= 1; ciclo++) { // Solo 1 ciclo para simulación
            vista.mostrarInicioPomodoro(act.getNombre(), ciclo);
            sc.nextLine(); // enter para continuar

            act.agregarAvance(25);

            vista.mostrarDescanso();
            sc.nextLine(); // enter para continuar
        }

        System.out.println("Pomodoro finalizado. Avance registrado.");
    }

    private void iniciarDeepWork() {
        if (modelo.getActividades().isEmpty()) {
            System.out.println("No hay actividades registradas.");
            return;
        }

        vista.mostrarListaActividades(modelo.getActividades());
        int id = sc.nextInt(); sc.nextLine();
        if (id == 0) return;

        ModeloTecnicasEnfoque.Actividad act = modelo.buscarActividadPorId(id);
        if (act == null) {
            System.out.println("ID inválido.");
            return;
        }

        vista.mostrarDeepWork(act.getNombre());
        sc.nextLine(); // enter para finalizar

        act.agregarAvance(90);
        System.out.println("Sesión registrada. Avance actualizado.");
    }
}