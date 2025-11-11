package app;

public enum TecnicaAplicada {
    POMODORO("Pomodoro"),
    DEEP_WORK("Deep Work"),
    TIME_BLOCKING("Time Blocking"),
    DESCANSO("Descanso Activo");

    private final String nombre;

    TecnicaAplicada(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}


