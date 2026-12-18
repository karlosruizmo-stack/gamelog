package com.example.gamelog.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

import androidx.room.Room;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideojuegoRepository {

    private final VideojuegoDao videojuegoDao;
    private final SharedPreferences preferencias;

    private final ExecutorService executorService =
            Executors.newSingleThreadExecutor();

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    public VideojuegoRepository(Context context) {

        AppDatabase database = Room.databaseBuilder(
                context.getApplicationContext(),
                AppDatabase.class,
                "gamelog_database"
        ).build();

        videojuegoDao = database.videojuegoDao();

        preferencias = context.getSharedPreferences(
                "GameLogPreferencias",
                Context.MODE_PRIVATE
        );
    }

    public void insertar(Videojuego videojuego) {
        executorService.execute(() -> {
            videojuegoDao.insertar(videojuego);
        });
    }

    public void obtenerTodos(Callback<List<Videojuego>> callback) {

        executorService.execute(() -> {

            boolean ordenAlfabetico = preferencias.getBoolean(
                    "orden_alfabetico",
                    true
            );

            List<Videojuego> lista;

            if (ordenAlfabetico) {
                lista = videojuegoDao.obtenerTodosAlfabeticamente();
            } else {
                lista = videojuegoDao.obtenerTodosPorFecha();
            }

            mainHandler.post(() -> callback.onComplete(lista));
        });
    }

    public void obtenerPorId(
            int id,
            Callback<Videojuego> callback) {

        executorService.execute(() -> {

            Videojuego videojuego =
                    videojuegoDao.obtenerPorId(id);

            mainHandler.post(() -> callback.onComplete(videojuego));
        });
    }

    public void actualizar(Videojuego videojuego) {
        executorService.execute(() -> {
            videojuegoDao.actualizar(videojuego);
        });
    }

    public void eliminar(Videojuego videojuego) {
        executorService.execute(() -> {
            videojuegoDao.eliminar(videojuego);
        });
    }

    public interface Callback<T> {
        void onComplete(T resultado);
    }
}
