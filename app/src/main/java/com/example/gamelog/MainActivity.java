package com.example.gamelog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gamelog.adapter.VideojuegoAdapter;
import com.example.gamelog.data.Videojuego;
import com.example.gamelog.data.VideojuegoRepository;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerVideojuegos;
    private VideojuegoAdapter adapter;
    private VideojuegoRepository repository;

    private Button btnAnadir;
    private Button btnConfiguracion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerVideojuegos = findViewById(R.id.recyclerVideojuegos);
        btnAnadir = findViewById(R.id.btnAnadir);
        btnConfiguracion = findViewById(R.id.btnConfiguracion);

        recyclerVideojuegos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new VideojuegoAdapter(
                videojuego -> {
                    Intent intent = new Intent(
                            MainActivity.this,
                            AddEditActivity.class
                    );

                    intent.putExtra("videojuego_id", videojuego.getId());
                    startActivity(intent);
                },
                videojuego -> confirmarEliminacion(videojuego)
        );

        recyclerVideojuegos.setAdapter(adapter);

        repository = new VideojuegoRepository(this);

        btnAnadir.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AddEditActivity.class
            );

            startActivity(intent);
        });

        btnConfiguracion.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    SettingsActivity.class
            );

            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarVideojuegos();
    }

    private void cargarVideojuegos() {
        repository.obtenerTodos(videojuegos -> {
            runOnUiThread(() -> adapter.actualizarLista(videojuegos));
        });
    }

    private void confirmarEliminacion(Videojuego videojuego) {

        new AlertDialog.Builder(this)
                .setTitle("Eliminar videojuego")
                .setMessage(
                        "¿Seguro que quieres eliminar \""
                                + videojuego.getTitulo() + "\"?"
                )
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    repository.eliminar(videojuego);
                    cargarVideojuegos();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
