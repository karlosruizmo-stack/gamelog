package com.example.gamelog;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchOrdenAlfabetico;
    private Button btnVolver;

    private SharedPreferences preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchOrdenAlfabetico =
                findViewById(R.id.switchOrdenAlfabetico);

        btnVolver = findViewById(R.id.btnVolver);


        preferencias = getSharedPreferences(
                "GameLogPreferencias",
                MODE_PRIVATE
        );


        boolean ordenAlfabetico = preferencias.getBoolean(
                "orden_alfabetico",
                true
        );

        switchOrdenAlfabetico.setChecked(ordenAlfabetico);


        switchOrdenAlfabetico.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    preferencias.edit()
                            .putBoolean("orden_alfabetico", isChecked)
                            .apply();
                }
        );

        // Volver a la pantalla principal
        btnVolver.setOnClickListener(v -> finish());
    }
}
