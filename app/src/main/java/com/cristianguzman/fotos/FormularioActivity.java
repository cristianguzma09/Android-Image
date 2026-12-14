package com.cristianguzman.fotos;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla "Formulario": muestra la foto y pide nombre y descripcion.
 * En la Etapa 4 el boton Guardar escribira en SQLite.
 */
public class FormularioActivity extends AppCompatActivity {

    private String rutaFoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        ImageView imgFoto = findViewById(R.id.imgFoto);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        // Leemos el "extra" que envio el Menu dentro del Intent
        rutaFoto = getIntent().getStringExtra(MainActivity.EXTRA_RUTA_FOTO);
        if (rutaFoto != null) {
            Bitmap foto = ImagenUtils.cargarImagen(rutaFoto, 1024, 1024);
            imgFoto.setImageBitmap(foto);
        }

        // finish() cierra esta Activity y Android regresa a la anterior (el Menu)
        btnCancelar.setOnClickListener(v -> finish());
    }
}
