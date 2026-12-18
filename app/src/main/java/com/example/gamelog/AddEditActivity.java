
package com.example.gamelog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gamelog.data.Videojuego;
import com.example.gamelog.data.VideojuegoRepository;

public class AddEditActivity extends AppCompatActivity {

    private EditText edtTitulo;
    private EditText edtPlataforma;
    private EditText edtGenero;
    private EditText edtEstado;
    private EditText edtValoracion;

    private VideojuegoRepository repository;
    private int videojuegoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        // Conectar los campos del formulario
        edtTitulo = findViewById(R.id.edtTitulo);
        edtPlataforma = findViewById(R.id.edtPlataforma);
        edtGenero = findViewById(R.id.edtGenero);
        edtEstado = findViewById(R.id.edtEstado);
        edtValoracion = findViewById(R.id.edtValoracion);

        TextView txtTituloFormulario =
                findViewById(R.id.txtTituloFormulario);

        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        // Inicializar el repositorio
        repository = new VideojuegoRepository(this);

        // Comprobar si estamos editando un videojuego
        videojuegoId = getIntent().getIntExtra("videojuego_id", -1);

        if (videojuegoId != -1) {
            txtTituloFormulario.setText("Editar videojuego");
            cargarVideojuego();
        }

        // Acciones de los botones
        btnGuardar.setOnClickListener(v -> guardarVideojuego());

        btnCancelar.setOnClickListener(v -> finish());
    }

    // Cargar los datos del videojuego que queremos editar
    private void cargarVideojuego() {

        repository.obtenerPorId(videojuegoId, videojuego -> {

            runOnUiThread(() -> {

                if (videojuego != null) {

                    edtTitulo.setText(videojuego.getTitulo());
                    edtPlataforma.setText(videojuego.getPlataforma());
                    edtGenero.setText(videojuego.getGenero());
                    edtEstado.setText(videojuego.getEstado());

                    edtValoracion.setText(
                            String.valueOf(videojuego.getValoracion())
                    );

                } else {

                    Toast.makeText(this,
                            "No se encontró el videojuego",
                            Toast.LENGTH_SHORT).show();

                    finish();
                }
            });
        });
    }

    // Guardar un videojuego nuevo o actualizar uno existente
    private void guardarVideojuego() {

        String titulo = edtTitulo.getText().toString().trim();
        String plataforma = edtPlataforma.getText().toString().trim();
        String genero = edtGenero.getText().toString().trim();
        String estado = edtEstado.getText().toString().trim();

        String valoracionTexto =
                edtValoracion.getText().toString().trim();

        // Comprobar que todos los campos estén rellenados
        if (titulo.isEmpty()
                || plataforma.isEmpty()
                || genero.isEmpty()
                || estado.isEmpty()
                || valoracionTexto.isEmpty()) {

            Toast.makeText(this,
                    "Rellena todos los campos",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        // Comprobar que la valoración sea válida
        float valoracion;

        try {

            valoracion = Float.parseFloat(
                    valoracionTexto.replace(",", ".")
            );

        } catch (NumberFormatException e) {

            Toast.makeText(this,
                    "Introduce una valoración válida",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        // La valoración debe estar entre 0 y 10
        if (valoracion < 0 || valoracion > 10) {

            Toast.makeText(this,
                    "La valoración debe estar entre 0 y 10",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        // Crear el objeto videojuego
        Videojuego videojuego = new Videojuego(
                titulo,
                plataforma,
                genero,
                estado,
                valoracion
        );

        // Insertar o actualizar según corresponda
        if (videojuegoId == -1) {

            repository.insertar(videojuego);

            Toast.makeText(this,
                    "Videojuego guardado",
                    Toast.LENGTH_SHORT).show();

        } else {

            videojuego.setId(videojuegoId);

            repository.actualizar(videojuego);

            Toast.makeText(this,
                    "Videojuego actualizado",
                    Toast.LENGTH_SHORT).show();
        }

        // Cerrar el formulario
        finish();
    }
}
