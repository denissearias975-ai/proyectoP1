package vista;
import java.util.List;

import modelo.ModeloGestionActividades;

public class VistaGestionActividades {

    // Método para mostrar las actividades con el formato adecuado
    public void mostrarActividades(List<ModeloGestionActividades> actividades) {
        System.out.println("\n--- LISTADO DE ACTIVIDADES PENDIENTES ---");
        System.out.println("ID  | TIPO      | NOMBRE                            | VENCIMIENTO | PRIORIDAD | AVANCE ");
        System.out.println("----|-----------|-----------------------------------|-------------|-----------|--------");
        for (ModeloGestionActividades actividad : actividades) {
            System.out.printf("%-4d| %-9s| %-33s| %-11s| %-9s| %-6d%%\n",
                    actividad.getId(),
                    actividad.getTipo(),
                    actividad.getNombre(),
                    actividad.getVencimiento(),
                    actividad.getPrioridad(),
                    actividad.getAvance());
        }
        System.out.println("---------------------------------------------------------------");
    }

    // Método para mostrar los detalles de la actividad con el formato adecuado
    public void mostrarDetalles(ModeloGestionActividades actividad) {
        System.out.println("\n=====================================");
        System.out.println("      DETALLES DEL ID " + actividad.getId());
        System.out.println("=====================================");
        System.out.println("Nombre: " + actividad.getNombre());
        System.out.println("Tipo: " + actividad.getTipo());
        System.out.println("Fecha Límite: " + actividad.getVencimiento());
        System.out.println("Prioridad: " + actividad.getPrioridad());
        System.out.println("Avance Actual: " + actividad.getAvance() + "%");
        System.out.println("Descripción: " + actividad.getDescripcion());
        if (actividad.getTipo().equals("ACADEMICA")) {
            System.out.println("Asignatura: " + actividad.getAsignatura());
        } else {
            System.out.println("Descripción: " + actividad.getDescripcion());
        }

        // Si la actividad tiene historial de gestión de tiempo, lo mostramos
        if (actividad.getHistorialTiempo() != null && !actividad.getHistorialTiempo().isEmpty()) {
            System.out.println("---------------------------------");
            System.out.println("HISTORIAL DE GESTIÓN DEL TIEMPO");
            System.out.println("---------------------------------");
            System.out.println("| Fecha Sesión | Técnica Aplicada | Duración (min) |");
            System.out.println("|--------------|------------------|----------------|");

            for (String sesion : actividad.getHistorialTiempo()) {
                System.out.println(sesion);
            }

            System.out.println("---------------------------------");
        }else {
            System.out.println("No hay sesiones registradas aún.");
        }

        actividad.mostrarHistorialTiempo();
        System.out.println("\nPresione [ENTER] para volver...");
    }


    // Método para mostrar el menú principal
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Visualizar Actividades");
        System.out.println("2. Crear Actividad");
        System.out.println("3. Registrar Avance");
        System.out.println("4. Eliminar Actividad");
        System.out.println("5. Registrar Sesión");
        System.out.println("0. Volver al Menú Principal");
    }

    // Método para mostrar el mensaje de confirmación
    public void mostrarMensajeConfirmacion(String mensaje) {
        System.out.println(mensaje);
    }

    // Método para mostrar las actividades para registrar avance
    public void mostrarAvance(List<ModeloGestionActividades> actividades) {
        System.out.println("\n--- REGISTRAR AVANCE ---");
        System.out.println("Actividades Pendientes:");
        System.out.println("ID | TIPO             | NOMBRE                                       | AVANCE (%)");
        System.out.println("----|-------------------|-----------------------------------------------|------------");
        for (ModeloGestionActividades actividad : actividades) {
            if (actividad.getAvance() < 100) {
                System.out.printf("%-4d| %-18s| %-45s| %-12d\n",
                        actividad.getId(),
                        actividad.getTipo(),
                        actividad.getNombre(),
                        actividad.getAvance());
            }
        }
    }

    // Este método sólo muestra la interfaz de creación, no se gestionan entradas en Vista
    public void mostrarCreacionActividad() {
        System.out.println("\n=========================================");
        System.out.println("      F O C U S F L O W | C R E A R ");
        System.out.println("=========================================");
    }
    public void mostrarEncabezado(String titulo) {
        System.out.println("=========================================");
        System.out.printf("     %s%n", titulo);
        System.out.println("=========================================");
    }
     public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    public void mostrarHistorialTiempo(ModeloGestionActividades act) {
        act.mostrarHistorialTiempo();
    }

    


}
