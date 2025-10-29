package com.repblack.reproductor.modelo;
import com.repblack.reproductor.modelo.ListaDeReproduccion;

public class Reproductor {

    public static String getContadorReproductores() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private ListaDeReproduccion listaActual;
    private boolean reproduciendo;
    private boolean pausado;

    public Reproductor() {
        this.reproduciendo = false;
        this.pausado = false;
    }

    public void cargarLista(ListaDeReproduccion lista) {
        this.listaActual = lista;
    }

    public void reproducirActual() {
        if (listaActual != null && listaActual.actual() != null) {
            listaActual.actual().reproducir();
            reproduciendo = true;
            pausado = false;
        } else {
            System.out.println("No hay ninguna canción cargada.");
        }
    }

    public void pausar() {
        if (reproduciendo) {
            System.out.println("⏸️ Reproducción pausada.");
            pausado = true;
            reproduciendo = false;
        }
    }

    public void detener() {
        if (reproduciendo || pausado) {
            System.out.println("⏹️ Reproducción detenida.");
            reproduciendo = false;
            pausado = false;
        }
    }

    public void siguiente() {
        if (listaActual != null) {
            RecursoAudio siguiente = listaActual.siguiente();
            if (siguiente != null) siguiente.reproducir();
        }
    }

    public void anterior() {
        if (listaActual != null) {
            RecursoAudio anterior = listaActual.anterior();
            if (anterior != null) anterior.reproducir();
        }
    }

public void reproducir() {
        System.out.println("Funcionalidad de reproducción aún no implementada.");
    reproducirActual();
}

public RecursoAudio obtenerCancionActual() {
    if (listaActual != null)
        return listaActual.actual();
    return null;
}

    public void agregarCancion(Cancion c) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

public void mostrarLista() {
    if (listaActual == null || listaActual.isEmpty()) {
        System.out.println("La lista de reproducción está vacía.");
    } else {
        System.out.println("=== Lista de Reproducción ===");
        for (int i = 0; i < listaActual.getCantidad(); i++) {
            RecursoAudio audio = listaActual.getElemento(i);
            System.out.println((i + 1) + ". " + audio.getTitulo() + " - " + audio.getDuracion() + " min");
        }
    }
}


}
