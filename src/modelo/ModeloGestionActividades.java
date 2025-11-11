package modelo;

import java.util.List;

import app.TecnicaAplicada;

public class ModeloGestionActividades {
    private int id;
    private String tipo;
    private String nombre;
    private String vencimiento;
    private String prioridad;
    private int avance;
    private String descripcion;
    private String asignatura;
    private List<String> historialTiempo;
    private double tiempoEstimado;


    // Constructor
    public ModeloGestionActividades(int id, String tipo, String nombre, String vencimiento, String prioridad, 
                     int avance, String descripcion, List<String> historialTiempo, String asignatura, double tiempoEstimado) {
        this.id = id;
        this.tipo = tipo;
        this.nombre = nombre;
        this.vencimiento = vencimiento;
        this.prioridad = prioridad;
        this.avance = avance;
        this.descripcion = descripcion;
        this.historialTiempo = historialTiempo;
        this.asignatura=asignatura;
        this.tiempoEstimado=tiempoEstimado;

        
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getNombre() { return nombre; }
    public String getVencimiento() { return vencimiento; }
    public String getPrioridad() { return prioridad; }
    public int getAvance() { return avance; }
    public String getDescripcion() { return descripcion; }
    public List<String> getHistorialTiempo() { return historialTiempo; }
    public void setAvance(int avance) { this.avance = avance; }
    public String getAsignatura(){return asignatura;}
    public double getTiempoEstimado(){return tiempoEstimado;}
    
    public void agregarSesion(String fecha, TecnicaAplicada tecnica, int duracion) {
        String sesion = "Fecha: " + fecha + ", Técnica: " + tecnica + ", Duración: " + duracion + " min";
        historialTiempo.add(sesion);
    }
    
    @Override
    public String toString() {
        return id + " | " + tipo + " | " + nombre + " | " + vencimiento + " | " + prioridad + " | " + avance + "%";
    }
    public void mostrarHistorialTiempo() {
        System.out.println("\n HISTORIAL DE TIEMPO de " + nombre + ":");
        if (historialTiempo.isEmpty()) {
            System.out.println("Sin registros aún.");
        } else {
            for (String sesion : historialTiempo) {
                System.out.println("- " + sesion);
            }
        }
    }
    
}