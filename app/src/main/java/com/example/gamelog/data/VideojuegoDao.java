package com.example.gamelog.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface VideojuegoDao {

    @Insert
    void insertar(Videojuego videojuego);

    @Query("SELECT * FROM videojuegos ORDER BY titulo ASC")
    List<Videojuego> obtenerTodosAlfabeticamente();

    @Query("SELECT * FROM videojuegos ORDER BY id DESC")
    List<Videojuego> obtenerTodosPorFecha();

    @Query("SELECT * FROM videojuegos WHERE id = :id")
    Videojuego obtenerPorId(int id);

    @Update
    void actualizar(Videojuego videojuego);

    @Delete
    void eliminar(Videojuego videojuego);
}
