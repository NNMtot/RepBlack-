package com.repblack.reproductor.modelo;

import com.repblack.reproductor.excepciones.ValidacionException;

public abstract class RecursoAudio{
    private static int contadorRecursos = 0;
    private String titulo;
    private double duracion;
    private String rutaArchivo;
    

public RecursoAudio(String titulo, double duracion, String rutaArchivo) 
         throws ValidacionException{
this.titulo = titulo;
this.duracion = duracion;
this.rutaArchivo = rutaArchivo;
contadorRecursos++;
}

public String getTitulo(){
    return titulo;
}

public double getDuracion(){
return duracion;
}

public String getRutaArchivo(){
return rutaArchivo;
}

public void setTitulo(String titulo) throws ValidacionException {
        if(titulo == null || titulo.isBlank()) {
            throw new ValidacionException("El titulo no puede estar vacio");
        }
        this.titulo = titulo;
    }
 
public void setDuracion(double duracion) throws ValidacionException {
        if(duracion <= 0) { 
            throw new ValidacionException("La duracion debe ser positiva.");
        }
        this.duracion = duracion;
    }

public void setRutaArchivo(String rutaArchivo) 
        throws ValidacionException {
        if (rutaArchivo == null || rutaArchivo.isBlank()) {
            throw new ValidacionException("La ruta del archivo no puede estar vacía.");
        }
        this.rutaArchivo = rutaArchivo;
    }


public static int getContadorRecursos(){
return contadorRecursos;
}


protected String generarIDInterno(){
return "AUD-" + System.currentTimeMillis();
}

public abstract void reproducir();

}