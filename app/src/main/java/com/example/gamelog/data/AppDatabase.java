
package com.example.gamelog.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Videojuego.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract VideojuegoDao videojuegoDao();

}
