
package controlador;

import modelo.ModeloJuegoMemoria;
import vista.VistaJuegoMemoria;

import java.util.Scanner;

public class ControladorJuegoMemoria {
    private ModeloJuegoMemoria modelo;
    private VistaJuegoMemoria vista;
    private Scanner sc;

    public ControladorJuegoMemoria(ModeloJuegoMemoria modelo, VistaJuegoMemoria vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        vista.mostrarInicio();
        sc.nextLine(); // Esperar ENTER

        while (!modelo.estanTodasEmparejadas()) {
            vista.mostrarTablero(modelo);
            System.out.printf("\n--- TURNO %d | SELECCIÓN ---\n", modelo.getIntentos() + 1);
            int c1 = pedirCarta("Ingrese el número de la PRIMERA carta: ");
            int c2 = pedirCarta("Ingrese el número de la SEGUNDA carta: ");

            if (c1 == c2) {
                System.out.println("Debe elegir dos cartas diferentes. Intente nuevamente.");
                continue;
            }

            String carta1 = modelo.getCartas().get(c1);
            String carta2 = modelo.getCartas().get(c2);

            // Mostrar momentáneamente
            modelo.getDescubiertas()[c1] = true;
            modelo.getDescubiertas()[c2] = true;
            vista.mostrarTablero(modelo);

            boolean acierto = modelo.seleccionarCartas(c1, c2);
            if (acierto) {
                vista.mostrarParEncontrado(carta1, c1, c2);
            } else {
                vista.mostrarError(carta1, carta2, c1, c2);
                modelo.ocultarCartas(c1, c2);
            }
            sc.nextLine(); // Esperar ENTER
        }

        vista.mostrarFinJuego(modelo.getIntentos());
    }

    private int pedirCarta(String mensaje) {
        int num;
        while (true) {
            System.out.print(mensaje);
            try {
                num = Integer.parseInt(sc.nextLine()) - 1;
                if (num >= 0 && num < modelo.getCartas().size()) {
                    return num;
                }
                System.out.println("Número fuera de rango. Intente de nuevo.");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente de nuevo.");
            }
        }
    }
}
