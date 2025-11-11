package modelo;

import java.util.ArrayList;

public class ModeloTecnicasEnfoque {

    public static class Actividad {
        private int id;
        private String tipo;
        private String nombre;
        private int avance; // en minutos trabajados

        public Actividad(int id, String tipo, String nombre) {
            this.id = id;
            this.tipo = tipo;
            this.nombre = nombre;
            this.avance = 0;
        }

        public int getId() { return id; }
        public String getTipo() { return tipo; }
        public String getNombre() { return nombre; }
        public int getAvance() { return avance; }

        public void agregarAvance(int minutos) {
            this.avance += minutos;
        }
    }

    private ArrayList<Actividad> actividades;

    public ModeloTecnicasEnfoque() {
        actividades = new ArrayList<>();

        // (Opcional / Simulación) Actividades ejemplo para interacción:
        actividades.add(new Actividad(1, "TAREA", "Cuestionario Unidad 2"));
        actividades.add(new Actividad(2, "PROYECTO", "Sistema Gestión Tiempo (Fase 1)"));
    }

    public ArrayList<Actividad> getActividades() {
        return actividades;
    }

    public Actividad buscarActividadPorId(int id) {
        for (Actividad a : actividades) {
            if (a.getId() == id) return a;
        }
        return null;
    }
}
