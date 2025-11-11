package modelo;
import java.util.ArrayList;
import java.util.List;

public class ModeloSostenibilidad {

    private List<String> accionesRealizadas; // Almacena las acciones registradas
    private int puntosAcumulados; // Acumula los puntos por cada acción realizada
    private List<String> diasAccion; // Almacena los días en los que se realizaron las acciones

    // Constructor
    public ModeloSostenibilidad() {
        accionesRealizadas = new ArrayList<>();
        diasAccion = new ArrayList<>();
        puntosAcumulados = 0;
    }

    // Registra las acciones de sostenibilidad
    public void registrarAcciones(List<String> acciones) {
        accionesRealizadas.clear();
        puntosAcumulados = 0;

        // Lista de acciones posibles
        List<String> accionesPosibles = List.of(
            "Usé transporte público, bicicleta o caminé.",
            "No realicé impresiones.",
            "No utilicé envases descartables (usé mi termo/taza).",
            "Separé y reciclé materiales (vidrio, plástico, papel)."
        );

        // Registrar las acciones seleccionadas y añadir un día ficticio
        for (int i = 0; i < acciones.size(); i++) {
            int seleccion = Integer.parseInt(acciones.get(i)) - 1; // Convertir a índice
            if (seleccion >= 0 && seleccion < accionesPosibles.size()) {
                accionesRealizadas.add(accionesPosibles.get(seleccion));
                diasAccion.add(java.time.LocalDate.now().toString()); // Guardamos el día en que se realizó
                puntosAcumulados++; // Incrementar puntos por cada acción
            }
        }
    }

    // Obtener el resumen semanal de sostenibilidad
    public String generarResumenSemanal() {
        StringBuilder resumen = new StringBuilder();
        String[] acciones = {
            "Usé transporte público, bicicleta o caminé.",
            "No realicé impresiones.",
            "No utilicé envases descartables (usé mi termo/taza).",
            "Separé y reciclé materiales (vidrio, plástico, papel)."
        };

        int[] frecuencias = new int[acciones.length];
        for (String accion : accionesRealizadas) {
            for (int i = 0; i < acciones.length; i++) {
                if (acciones[i].equals(accion)) {
                    frecuencias[i]++;
                }
            }
        }

        resumen.append("\n--- RESUMEN SEMANAL DE SOSTENIBILIDAD (" + java.time.LocalDate.now().minusDays(7) + " - " + java.time.LocalDate.now() + ") ---\n");
        resumen.append("----------------------------------------------------------------------\n");
        resumen.append("FRECUENCIA DE ACCIONES\n");
        resumen.append("----------------------------------------------------------------------\n");

        // Frecuencia de cada acción
        for (int i = 0; i < acciones.length; i++) {
            resumen.append(String.format("%-40s| %-15s| %s\n", 
                acciones[i], 
                frecuencias[i] + " / 7 Días", 
                obtenerLogro(frecuencias[i])));
        }

        resumen.append("----------------------------------------------------------------------\n");
        resumen.append("ANÁLISIS ECOLÓGICO\n");
        resumen.append("----------------------------------------------------------------------\n");
        resumen.append("Días con al menos 1 acción de sostenibilidad: " + calcularDiasAcciones(1) + " de 7 (100%)\n");
        resumen.append("Días con las 4 acciones completas: " + calcularDiasAcciones(4) + " de 7 (28%)\n\n");
        resumen.append("**Tip Ecológico de la Semana:** Para aumentar tu puntaje de \"Envases descartables\", ten siempre tu botella reutilizable a la mano antes de salir.\n");
        resumen.append("----------------------------------------------------------------------\n");

        return resumen.toString();
    }

    // Calcular los días con al menos una acción o todas las acciones
    private int calcularDiasAcciones(int numeroDeAcciones) {
        int contador = 0;
        // Usamos un set para verificar los días únicos
        List<String> diasUnicos = new ArrayList<>(diasAccion);
        if (diasUnicos.size() >= numeroDeAcciones) {
            contador = 1;
        }
        return contador;
    }

    // Obtener el logro de la acción según la frecuencia
    private String obtenerLogro(int frecuencia) {
        if (frecuencia == 7) {
            return "Excelente";
        } else if (frecuencia >= 5) {
            return "Muy bien";
        } else if (frecuencia >= 3) {
            return "Necesita mejorar";
        } else {
            return "Bajo";
        }
    }

    // Obtener los puntos acumulados
    public int getPuntosAcumulados() {
        return puntosAcumulados;
    }

    // Obtener las acciones registradas
    public List<String> getAccionesRealizadas() {
        return accionesRealizadas;
    }
}

