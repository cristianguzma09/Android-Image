package com.cristianguzman.fotos;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;

/**
 * Pantalla "Formulario": muestra la foto recien tomada y pide nombre y descripcion.
 * Al presionar Guardar, se guarda la RUTA de la imagen en SQLite.
 */
public class FormularioActivity extends AppCompatActivity {

    private String rutaFoto;
    private EditText etNombre;
    private EditText etDescripcion;
    private FotosDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        dbHelper = new FotosDbHelper(this);

        ImageView imgFoto = findViewById(R.id.imgFoto);
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        // Leemos el "extra" que envio el Menu dentro del Intent
        rutaFoto = getIntent().getStringExtra(MainActivity.EXTRA_RUTA_FOTO);
        if (rutaFoto != null) {
            Bitmap foto = ImagenUtils.cargarImagen(rutaFoto, 1024, 1024);
            imgFoto.setImageBitmap(foto);
        }

        btnGuardar.setOnClickListener(v -> guardar());
        btnCancelar.setOnClickListener(v -> cancelar());
    }

    /** Valida los campos y guarda nombre, descripcion y ruta en SQLite. */
    private void guardar() {
        String nombre = etNombre.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError(getString(R.string.error_nombre_vacio));
            return;
        }
        if (TextUtils.isEmpty(descripcion)) {
            etDescripcion.setError(getString(R.string.error_descripcion_vacia));
            return;
        }

        long id = dbHelper.insertarFoto(nombre, descripcion, rutaFoto);
        if (id == -1) {
            Toast.makeText(this, R.string.error_guardar, Toast.LENGTH_LONG).show();
            return;
        }
        Toast.makeText(this, R.string.foto_guardada, Toast.LENGTH_SHORT).show();
        finish();
    }

    /** Si el usuario cancela, la foto no se guarda: borramos el archivo para no dejar basura. */
    private void cancelar() {
        if (rutaFoto != null) {
            new File(rutaFoto).delete();
        }
        finish();
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}
