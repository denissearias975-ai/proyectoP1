package app;

import java.util.Scanner;

import controlador.*;
import modelo.*;
import vista.*;

public class Main {

    public static void main(String[] args) {
        mostrarMenu();
        //HOLA PRIMER CAMBIO
    }

 private static void mostrarMenu() {
    String[] opciones = {
        "1. Gestión de Actividades",
        "2. Técnicas de Enfoque",
        "3. Control de Hidratación",
        "4. Registrar Horas de Sueño",
        "5. Registro de Sostenibilidad",
        "6. Juego de Memoria",
        "7. Salir"
    };

    Scanner scanner = new Scanner(System.in);
    int opcion;

    do {
        // Mostrar menú en consola
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        for (String opcionStr : opciones) {
            System.out.println(opcionStr);
        }
        System.out.print("Seleccione una opción (1-7): ");

        try {
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1 -> {
                    Controlador controladorAct = new Controlador();
                    controladorAct.iniciar();
                }

                case 2 -> new ControladorTecnicasEnfoque(
                          new ModeloTecnicasEnfoque(), 
                          new VistaTecnicasEnfoque()
                      ).iniciar();

                case 3 -> new ControladorHidratacion(
                          new ModeloHidratacion(), 
                          new VistaHidratacion()
                      ).iniciar();

                case 4 -> {
                    ControladorSueno controlador = new ControladorSueno();
                    controlador.iniciar();
                }

                case 5 -> {
                    ControladorSostenibilidad controlador = new ControladorSostenibilidad();
                    controlador.iniciar();
                }

                case 6 -> new ControladorJuegoMemoria(
                          new ModeloJuegoMemoria(), 
                          new VistaJuegoMemoria()
                      ).iniciar();

                case 7 -> {
                    System.out.println("Saliendo...");
                    return;
                }

                default -> System.out.println("Opción inválida. Por favor, seleccione 1-7.");
            }

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Por favor, ingrese un número válido.");
            scanner.nextLine(); // Limpiar entrada inválida
            opcion = 0; // Continuar el bucle
        }

    } while (opcion != 7);
}
}
