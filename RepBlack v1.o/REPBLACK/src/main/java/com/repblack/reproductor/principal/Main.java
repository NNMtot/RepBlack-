package com.repblack.reproductor.principal;

import com.repblack.reproductor.modelo.*;
import com.repblack.reproductor.excepciones.ValidacionException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Reproductor reproductor = new Reproductor();
            Menu menu = new Menu(reproductor, sc);
            menu.mostrarMenu();
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            System.out.println("Programa finalizado.");
        }
    }
}
