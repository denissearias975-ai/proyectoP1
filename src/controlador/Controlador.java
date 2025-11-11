package controlador;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import modelo.ModeloGestionActividades;
import vista.VistaGestionActividades;
import app.TecnicaAplicada;

public class Controlador {
    private Scanner scanner;
    private List<ModeloGestionActividades> actividades;
    private VistaGestionActividades vista;

    public Controlador() {
        actividades = new ArrayList<>();
        vista = new VistaGestionActividades();
        scanner = new Scanner(System.in);
    }

    // Método para mostrar las actividades
    public void mostrarActividades() {
        vista.mostrarActividades(actividades);
        System.out.println("Ingrese el ID para ver **DETALLES** o (0) para volver:");
        int id = pedirId(); // Obtener el ID desde el controlador
        if (id == 0) {
            return; // Volver al menú
        }
        ModeloGestionActividades actividad = buscarActividadPorId(id);
        if (actividad != null) {
            vista.mostrarDetalles(actividad);
        } else {
            System.out.println("Actividad no encontrada.");
        }
    }

    public void registrarSesion() {
        vista.mostrarEncabezado("REGISTRAR SESIÓN DE TIEMPO");
        vista.mostrarActividades(actividades);
        System.out.print("\nSeleccione ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        ModeloGestionActividades act = buscarActividadPorId(id);
        if (act == null) {
            vista.mostrarMensaje("Actividad no encontrada.");
            return;
        }

        System.out.print("Fecha de sesión (DD/MM/AAAA): ");
        String fecha = scanner.nextLine();

        System.out.println("Seleccione técnica:");
        for (TecnicaAplicada t : TecnicaAplicada.values()) {
            System.out.println("- " + t);
        }

        System.out.print("Técnica: ");
        String tecnica = scanner.nextLine().toUpperCase();

        System.out.print("Duración (min): ");
        int duracion = scanner.nextInt();
        scanner.nextLine();

        try {
            TecnicaAplicada tecnicaSeleccionada = TecnicaAplicada.valueOf(tecnica);
            act.agregarSesion(fecha, tecnicaSeleccionada, duracion);
            vista.mostrarMensaje("Sesión registrada con éxito.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Técnica no válida.");
        }
    }



    // Método para crear una actividad
    public void crearActividad() {
        vista.mostrarCreacionActividad();  // Llamamos al método en Vista para mostrar el formulario de creación

        // Obtener datos de la actividad del usuario
        String tipo = pedirTipo();  // Esto se maneja en el controlador, no en la vista
        String nombre = pedirNombre();
        String descripcion = pedirDescripcion();
        String vencimiento = pedirVencimiento();
        String prioridad = pedirPrioridad();
        String asignatura= pedirAsignatura();
        int tiempoEstimado=pedirTiempoestimado();
        int avance = 0; // Inicializamos el avance en 0
        int id = (int) (Math.random() * 1000);  // ID aleatorio
        List<String> historialTiempo = new ArrayList<>();

        ModeloGestionActividades nuevaActividad = new ModeloGestionActividades(id, tipo, nombre, vencimiento, prioridad, avance, descripcion, historialTiempo, asignatura, tiempoEstimado);
        actividades.add(nuevaActividad);
        vista.mostrarMensajeConfirmacion("Actividad creada con éxito.");
    }

    // Método para registrar el avance de una actividad
    public void registrarAvance() {
        vista.mostrarAvance(actividades);
        int id = pedirId();
        if (id == 0) {
            return; // Volver al menú
        }
        ModeloGestionActividades actividad = buscarActividadPorId(id);
        if (actividad != null) {
            int avance = pedirNuevoAvance(); // Obtener el nuevo avance
            actividad.setAvance(avance);
            vista.mostrarMensajeConfirmacion("Avance actualizado.");
        } else {
            System.out.println("Actividad no encontrada.");
        }
    }

    // Método para eliminar una actividad
    public void eliminarActividad() {
        int id = pedirId();
        if (id == 0) {
            return; // Volver al menú
        }
        ModeloGestionActividades actividad = buscarActividadPorId(id);
        if (actividad != null) {
            boolean confirmar = confirmarEliminacion(actividad.getNombre());
            if (confirmar) {
                actividades.remove(actividad);
                vista.mostrarMensajeConfirmacion("Actividad eliminada.");
            }
        } else {
            System.out.println("Actividad no encontrada.");
        }
    }

    public void verHistorialTiempo() {
        vista.mostrarActividades(actividades);
        System.out.print("Ingrese el ID para ver el historial: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        ModeloGestionActividades act = buscarActividadPorId(id);
        if (act != null) {
            vista.mostrarHistorialTiempo(act);
        } else {
            vista.mostrarMensaje("Actividad no encontrada.");
        }
    }


    // Método auxiliar para buscar actividad por ID
    private ModeloGestionActividades buscarActividadPorId(int id) {
        for (ModeloGestionActividades actividad : actividades) {
            if (actividad.getId() == id) {
                return actividad;
            }
        }
        return null;
    }



    // Método para pedir un ID de actividad
    private int pedirId() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el ID de la actividad: ");
        return scanner.nextInt();
        
    }

    // Método para pedir el nuevo avance de una actividad
    private int pedirNuevoAvance() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el nuevo avance (%): ");
        return scanner.nextInt();
    }
    private int pedirTiempoestimado() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tiempo Estimado Total (min): ");
        return scanner.nextInt();
    }
    // Métodos para pedir los datos al usuario
    private String pedirTipo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de actividad (ACADEMICA o PERSONAL): ");
        return scanner.nextLine().toUpperCase();
    }

    private String pedirNombre() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la actividad: ");
        return scanner.nextLine();
    }

    private String pedirDescripcion() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la descripción de la actividad: ");
        return scanner.nextLine();
    }

    private String pedirVencimiento() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la fecha de vencimiento (DD/MM/YYYY): ");
        return scanner.nextLine();
    }

    private String pedirPrioridad() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la prioridad (ALTA, MEDIA, BAJA): ");
        return scanner.nextLine().toUpperCase();
    }

    // Método para confirmar la eliminación de una actividad
    private boolean confirmarEliminacion(String nombre) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Está seguro que desea eliminar la actividad: " + nombre + " (S/N)?");
        String respuesta = scanner.nextLine();
        return respuesta.equalsIgnoreCase("S");
    }

    private String pedirAsignatura(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Asignatura: ");
        return scanner.nextLine();
    }

    // Método para mostrar el menú de opciones
    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            vista.mostrarMenu();
            int opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    mostrarActividades();
                    break;
                case 2:
                    crearActividad();
                    break;
                case 3:
                    registrarAvance();
                    break;
                case 4:
                    eliminarActividad();
                    break;
                case 5:
                    registrarSesion();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
                    
            }
            
        }
    }
    
}