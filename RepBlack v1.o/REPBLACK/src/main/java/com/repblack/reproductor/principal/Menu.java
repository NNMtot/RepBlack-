package com.repblack.reproductor.principal;

import com.repblack.reproductor.modelo.*;
import com.repblack.reproductor.excepciones.ValidacionException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

    private final Reproductor reproductor;
    private final Scanner sc;

    public Menu(Reproductor reproductor, Scanner sc) {
        this.reproductor = reproductor;
        this.sc = sc;
    }

    public void mostrarMenu() {
        int opcion = 0;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Agregar cancion");
            System.out.println("2. Mostrar lista de reproduccion");
            System.out.println("3. Reproducir canción");
            System.out.println("4. Mostrar contador de reproductores");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = sc.nextInt();
                sc.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1 -> agregarCancion();
                    case 2 -> reproductor.mostrarLista();
                    case 3 -> reproductor.reproducir();
                    case 4 -> System.out.println("Reproductores creados: " + Reproductor.getContadorReproductores());
                    case 5 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opción inválida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un numero.");
                sc.nextLine();
            }

        } while (opcion != 5);
    }

    private void agregarCancion() {
        try {
            System.out.print("Titulo: ");
            String titulo = sc.nextLine();

            System.out.print("Artista: ");
            String artista = sc.nextLine();

            System.out.print("Gnero: ");
            String genero = sc.nextLine();

            System.out.print("Duracion (segundos): ");
            int duracion = sc.nextInt();
            sc.nextLine();

            System.out.print("Ruta del archivo: ");
            String ruta = sc.nextLine();

            Cancion c = new Cancion(titulo, artista, genero, duracion, ruta);
            reproductor.agregarCancion(c);

            System.out.println("✅ Cancion agregada correctamente.");

        } catch (ValidacionException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error de argumento: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}
