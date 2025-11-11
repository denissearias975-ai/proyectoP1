package vista;

import modelo.ModeloJuegoMemoria;
import java.util.List;

public class VistaJuegoMemoria {

    public void mostrarTablero(ModeloJuegoMemoria modelo) {
        List<String> cartas = modelo.getCartas();
        boolean[] descubiertas = modelo.getDescubiertas();
        System.out.println("============================================");
        for (int i = 0; i < cartas.size(); i++) {
            if (i % 4 == 0 && i != 0) System.out.println();
            if (descubiertas[i])
                System.out.print(String.format(" %-6s ", cartas.get(i)));
            else
                System.out.print(String.format(" [%2d]  ", i + 1));
        }
        System.out.println("\n============================================");
        System.out.printf("Total de Intentos: %d | Pares Encontrados: %d/8\n",
                modelo.getIntentos(), modelo.getParesEncontrados());
    }

    public void mostrarInicio() {
        System.out.println("\n--- JUEGO DE MEMORIA ECOLÓGICO ---");
        System.out.println("¡Encuentra los 8 pares!");
        System.out.println("Presione [ENTER] para comenzar su primer intento...");
    }

    public void mostrarParEncontrado(String palabra, int c1, int c2) {
        System.out.printf("✅ ¡PAR ENCONTRADO! 🌱 El par \"%s\" (Cartas %d y %d) se mantiene visible.\n",
                palabra, c1 + 1, c2 + 1);
        System.out.println("Presione [ENTER] para continuar al siguiente intento...");
    }

    public void mostrarError(String palabra1, String palabra2, int c1, int c2) {
        System.out.printf("❌ ¡ERROR! %s y %s no coinciden. Las cartas %d y %d serán cubiertas de nuevo.\n",
                palabra1, palabra2, c1 + 1, c2 + 1);
        System.out.println("Presione [ENTER] para continuar al siguiente intento...");
    }

    public void mostrarFinJuego(int intentosTotales) {
        System.out.println("\n🎉 ¡FELICIDADES! Has encontrado todos los pares.");
        System.out.printf("Total de intentos: %d\n", intentosTotales);
    }
}