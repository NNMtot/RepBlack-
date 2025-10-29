package com.repblack.reproductor.modelo;

import com.repblack.reproductor.excepciones.ValidacionException;
import java.util.ArrayList;

public class Album extends RecursoAudio {

    private String artista;
    private final ArrayList<Cancion> canciones;

    public Album(String titulo, String artista, String rutaArchivo) throws ValidacionException {
        super(titulo, 0, rutaArchivo); 
        setArtista(artista);
        this.canciones = new ArrayList<>();
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) throws ValidacionException {
        if (artista == null || artista.isBlank()) {
            throw new ValidacionException("El artista del album no puede estar vacio.");
        }
        this.artista = artista;
    }

    public ArrayList<Cancion> getCanciones() {
        return canciones;
    }

    public void agregarCancion(Cancion c) {
        if (c != null) {
            canciones.add(c);
        }
    }

    public double calcularDuracionTotal() {
        double total = 0;
        for (Cancion c : canciones) {
            total += c.getDuracion();
        }
        return total;
    }

    @Override
    public void reproducir() {
        System.out.println("▶️ Reproduciendo album: " + getTitulo());
        for (Cancion c : canciones) {
            c.reproducir();
        }
    }
}
