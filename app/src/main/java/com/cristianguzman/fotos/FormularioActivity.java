package com.cristianguzman.fotos;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla "Formulario": muestra la foto y pide nombre y descripcion.
 * En la Etapa 4 el boton Guardar escribira en SQLite.
 */
public class FormularioActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        Button btnCancelar = findViewById(R.id.btnCancelar);
        // finish() cierra esta Activity y Android regresa a la anterior (el Menu)
        btnCancelar.setOnClickListener(v -> finish());
    }
}
