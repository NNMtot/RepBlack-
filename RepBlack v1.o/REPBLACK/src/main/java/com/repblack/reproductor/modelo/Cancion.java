package com.repblack.reproductor.modelo;

import com.repblack.reproductor.excepciones.ValidacionException;


public final class Cancion extends RecursoAudio {

    private String artista;
    private String genero;

    public Cancion(String titulo, String artista, String genero, double duracion, String rutaArchivo)
            throws ValidacionException {
        super(titulo, duracion, rutaArchivo);
        setArtista(artista);
        setGenero(genero);
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) throws ValidacionException {
        if (artista == null || artista.isBlank()) {
            throw new ValidacionException("El artista no puede estar vacio.");
        }
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacio.");
        }
        this.genero = genero;
    }
    
    @Override
    public void reproducir() {
        System.out.println("🎶 Reproduciendo cancion: " + getTitulo() + " - " + getArtista());
    }

    @Override
    public String toString() {
        return getTitulo() + " - " + artista + " (" + genero + ")";
    }
}
