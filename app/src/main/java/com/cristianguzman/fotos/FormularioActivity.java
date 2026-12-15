package com.cristianguzman.fotos;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;


import androidx.activity.OnBackPressedCallback;

import java.io.File;

/**
 * Pantalla "Formulario". Tiene dos modos:
 * - Nuevo: llega desde la camara con la ruta de la foto; pide nombre y descripcion y guarda en SQLite.
 * - Consulta: llega desde el Listado con el id de la foto; muestra sus datos y solo tiene "Aceptar".
 */
public class FormularioActivity extends BaseActivity {

    /** Clave del extra con el id de la foto a consultar (modo consulta). */
    public static final String EXTRA_ID_FOTO = "id_foto";

    private String rutaFoto;
    private EditText etNombre;
    private EditText etDescripcion;
    private FotosDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);
        configurarPantalla(true);

        dbHelper = new FotosDbHelper(this);

        ImageView imgFoto = findViewById(R.id.imgFoto);
        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        long idFoto = getIntent().getLongExtra(EXTRA_ID_FOTO, -1);

        if (idFoto != -1) {
            // ---- Modo consulta (viene del Listado) ----
            Foto foto = dbHelper.obtenerFotoPorId(idFoto);
            if (foto == null) {
                finish();
                return;
            }
            setTitle(foto.getNombre());
            rutaFoto = foto.getRuta();
            etNombre.setText(foto.getNombre());
            etDescripcion.setText(foto.getDescripcion());
            // Solo lectura: no se puede editar
            etNombre.setEnabled(false);
            etDescripcion.setEnabled(false);
            btnCancelar.setVisibility(View.GONE);
            btnGuardar.setText(R.string.btn_aceptar);
            btnGuardar.setOnClickListener(v -> finish());
        } else {
            // ---- Modo nuevo (viene de la camara) ----
            // Leemos el "extra" que envio el Menu dentro del Intent
            rutaFoto = getIntent().getStringExtra(MainActivity.EXTRA_RUTA_FOTO);
            btnGuardar.setOnClickListener(v -> guardar());
            btnCancelar.setOnClickListener(v -> cancelar());
            // El boton "atras" (o la flecha) tambien cancela y borra la foto no guardada
            getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
                @Override
                public void handleOnBackPressed() {
                    cancelar();
                }
            });
        }

        if (rutaFoto != null) {
            Bitmap bitmap = ImagenUtils.cargarImagen(rutaFoto, 1024, 1024);
            imgFoto.setImageBitmap(bitmap);
        }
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
