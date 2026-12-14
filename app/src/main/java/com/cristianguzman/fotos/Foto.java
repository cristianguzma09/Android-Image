package com.cristianguzman.fotos;

/**
 * Modelo: representa una fila de la tabla "fotos".
 */
public class Foto {

    private long id;
    private String nombre;
    private String descripcion;
    private String ruta;

    public Foto(long id, String nombre, String descripcion, String ruta) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ruta = ruta;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getRuta() {
        return ruta;
    }
}
