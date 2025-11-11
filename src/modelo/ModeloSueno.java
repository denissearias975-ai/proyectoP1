package modelo;

import java.util.ArrayList;
import java.util.List;

public class ModeloSueno {

    private List<Double> horasDormidas; // Lista para almacenar las horas dormidas en cada día

    // Constructor
    public ModeloSueno() {
        horasDormidas = new ArrayList<>();
    }

    // Calcular las horas de sueño
    public double registrarHorasDeSueno(String horaInicio, String horaFin) {
        // Parsear las horas
        String[] inicio = horaInicio.split(":");
        String[] fin = horaFin.split(":");

        int horaInicioInt = Integer.parseInt(inicio[0]);
        int minutoInicioInt = Integer.parseInt(inicio[1]);

        int horaFinInt = Integer.parseInt(fin[0]);
        int minutoFinInt = Integer.parseInt(fin[1]);

        // Convertir horas y minutos a minutos totales
        int minutosInicio = horaInicioInt * 60 + minutoInicioInt;
        int minutosFin = horaFinInt * 60 + minutoFinInt;

        // Si la hora de fin es menor a la hora de inicio, significa que se pasó a otro día
        if (minutosFin < minutosInicio) {
            minutosFin += 1440; // 24 horas en minutos
        }

        // Calcular el total de minutos dormidos
        int minutosDormidos = minutosFin - minutosInicio;
        double horasDormidas = minutosDormidos / 60.0;

        // Registrar las horas de sueño
        this.horasDormidas.add(horasDormidas);

        return horasDormidas; // Devolver las horas dormidas
    }

    // Obtener el total de horas dormidas en la última semana
    public String reporteSemanal() {
        double metaRecomendada = 8.0; // Meta recomendada de sueño

        StringBuilder reporte = new StringBuilder();
        reporte.append("--- REPORTE SEMANAL DE SUEÑO ---\n");
        reporte.append("Meta Recomendada: 8 horas\n\n");

        // Para cada día registrado, mostrar las horas dormidas y el gráfico
        for (int i = 0; i < horasDormidas.size(); i++) {
            double horas = horasDormidas.get(i);
            String dia = "Día " + (i + 1);
            String grafico = generarGrafico(horas, metaRecomendada);
            String resultado = horas >= metaRecomendada ? "(¡Meta Superada!)" : "(Por debajo de la meta)";

            reporte.append(String.format("%-10s| %.1fh | %-35s %s\n", dia, horas, grafico, resultado));
        }

        return reporte.toString();
    }

    // Método para generar el gráfico de barras (uno por cada hora de sueño)
    private String generarGrafico(double horasDormidas, double metaRecomendada) {
        int unidades = (int) horasDormidas; // Cada unidad representa una hora
        StringBuilder barra = new StringBuilder();

        // Construir la barra gráfica
        for (int i = 0; i < unidades; i++) {
            barra.append("▓");
        }

        // Rellenar el gráfico con barras vacías si no alcanzó la meta
        while (unidades < 8) {
            barra.append("░");
            unidades++;
        }

        return barra.toString();
    }
}
