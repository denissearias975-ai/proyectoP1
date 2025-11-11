package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ModeloJuegoMemoria {
    private List<String> cartas;      // Contenido de las cartas (pares)
    private boolean[] descubiertas;   // Estado de cada carta
    private int intentos;
    private int paresEncontrados;

    public ModeloJuegoMemoria() {
        inicializarJuego();
    }

    public void inicializarJuego() {
        String[] temas = {"RECIC", "BICI", "AGUA", "SOLAR", "ARBOL", "REUSO", "AIRE", "OCÉAN"};
        cartas = new ArrayList<>();
        for (String t : temas) {
            cartas.add(t);
            cartas.add(t); // duplicar para formar los pares
        }
        Collections.shuffle(cartas);
        descubiertas = new boolean[cartas.size()];
        intentos = 0;
        paresEncontrados = 0;
    }

    public int getIntentos() {
        return intentos;
    }

    public int getParesEncontrados() {
        return paresEncontrados;
    }

    public boolean estanTodasEmparejadas() {
        return paresEncontrados == cartas.size() / 2;
    }

    public boolean[] getDescubiertas() {
        return descubiertas;
    }

    public List<String> getCartas() {
        return cartas;
    }

    public boolean seleccionarCartas(int i1, int i2) {
        intentos++;
        if (cartas.get(i1).equals(cartas.get(i2))) {
            descubiertas[i1] = true;
            descubiertas[i2] = true;
            paresEncontrados++;
            return true;
        }
        return false;
    }

    public void ocultarCartas(int i1, int i2) {
        descubiertas[i1] = false;
        descubiertas[i2] = false;
    }
}
