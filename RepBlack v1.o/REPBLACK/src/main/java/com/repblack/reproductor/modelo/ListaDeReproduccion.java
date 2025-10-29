package com.repblack.reproductor.modelo;

import java.util.ArrayList;
import java.util.List;

public class ListaDeReproduccion {
    private final List<RecursoAudio> lista;
    private int indiceActual;

    public ListaDeReproduccion() {
        lista = new ArrayList<>();
        indiceActual = 0;
    }

    public void agregar(RecursoAudio audio) {
        lista.add(audio);
    }

    public boolean estaVacia() {
        return lista.isEmpty();
    }

    public int getCantidad() {
        return lista.size();
    }

    public RecursoAudio getElemento(int i) {
        return lista.get(i);
    }

    public RecursoAudio actual() {
        if (lista.isEmpty()) return null;
        return lista.get(indiceActual);
    }

    public RecursoAudio siguiente() {
        if (indiceActual < lista.size() - 1) {
            indiceActual++;
            return lista.get(indiceActual);
        }
        return null;
    }

    public RecursoAudio anterior() {
        if (indiceActual > 0) {
            indiceActual--;
            return lista.get(indiceActual);
        }
        return null;
    }
    public boolean isEmpty() {
    return lista == null || lista.isEmpty();
}

}
