
package com.example.gamelog.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "videojuegos")
public class Videojuego {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String titulo;
    private String plataforma;
    private String genero;
    private String estado;
    private float valoracion;

    public Videojuego(String titulo, String plataforma,
                      String genero, String estado, float valoracion) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.estado = estado;
        this.valoracion = valoracion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public float getValoracion() {
        return valoracion;
    }

    public void setValoracion(float valoracion) {
        this.valoracion = valoracion;
    }
}
