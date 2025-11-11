package modelo;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class ModeloHidratacion {

    private int metaDiaria; // en ml
    private int acumuladoDiario; // en ml
    private ArrayList<String> historial; // guarda registros con hora

    public ModeloHidratacion() {
        this.metaDiaria = 2500; // meta por defecto
        this.acumuladoDiario = 0;
        this.historial = new ArrayList<>();
    }

    public int getMetaDiaria() { return metaDiaria; }
    public int getAcumuladoDiario() { return acumuladoDiario; }
    public ArrayList<String> getHistorial() { return historial; }

    public void registrarIngesta(int cantidad) {
        acumuladoDiario += cantidad;
        String hora = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"));
        historial.add(hora + ": " + cantidad + " ml");
    }

    public void establecerMeta(int nuevaMeta) {
        this.metaDiaria = nuevaMeta;
    }

    public int calcularPorcentaje() {
        if (metaDiaria == 0) return 0;
        return (acumuladoDiario * 100) / metaDiaria;
    }

    public String generarBarraProgreso() {
        int porcentaje = calcularPorcentaje();
        int totalBars = 20;
        int filled = (porcentaje * totalBars) / 100;
        return "[" + "=".repeat(filled) + "-".repeat(totalBars - filled) + "]";
    }
}