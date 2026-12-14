package com.cristianguzman.fotos;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Pantalla "Menu": punto de entrada de la aplicacion.
 * - "Tomar Fotografia": pide permiso, abre la camara y luego el Formulario con la foto.
 * - "Listado de Fotos": abre el listado.
 */
public class MainActivity extends AppCompatActivity {

    /** Clave del extra con el que se envia la ruta de la foto al Formulario. */
    public static final String EXTRA_RUTA_FOTO = "ruta_foto";

    /** Archivo donde la camara guardara la foto actual. */
    private File archivoFoto;

    /**
     * Launcher que abre la camara. TakePicture recibe un Uri donde escribir la foto
     * y devuelve true si el usuario acepto la foto, false si cancelo.
     */
    private final ActivityResultLauncher<Uri> tomarFotoLauncher =
            registerForActivityResult(new ActivityResultContracts.TakePicture(), exito -> {
                if (exito) {
                    abrirFormulario(archivoFoto.getAbsolutePath());
                } else {
                    // El usuario cancelo: borramos el archivo vacio
                    archivoFoto.delete();
                    Toast.makeText(this, R.string.foto_cancelada, Toast.LENGTH_SHORT).show();
                }
            });

    /** Launcher que muestra el dialogo del sistema pidiendo el permiso de camara. */
    private final ActivityResultLauncher<String> permisoCamaraLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), concedido -> {
                if (concedido) {
                    abrirCamara();
                } else {
                    Toast.makeText(this, R.string.permiso_camara_negado, Toast.LENGTH_LONG).show();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Conecta esta Activity con su diseno XML (res/layout/activity_main.xml)
        setContentView(R.layout.activity_main);

        Button btnTomarFoto = findViewById(R.id.btnTomarFoto);
        Button btnListado = findViewById(R.id.btnListado);

        btnTomarFoto.setOnClickListener(v -> verificarPermisoYAbrirCamara());

        btnListado.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListadoActivity.class);
            startActivity(intent);
        });
    }

    /** Si ya tenemos permiso abre la camara; si no, lo pide al usuario. */
    private void verificarPermisoYAbrirCamara() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            abrirCamara();
        } else {
            permisoCamaraLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    /** Crea el archivo destino, obtiene su Uri seguro con FileProvider y lanza la camara. */
    private void abrirCamara() {
        try {
            archivoFoto = crearArchivoFoto();
        } catch (IOException e) {
            Toast.makeText(this, R.string.error_crear_archivo, Toast.LENGTH_LONG).show();
            return;
        }

        // content://com.cristianguzman.fotos.fileprovider/fotos/FOTO_....jpg
        Uri uriFoto = FileProvider.getUriForFile(this,
                getPackageName() + ".fileprovider", archivoFoto);

        try {
            tomarFotoLauncher.launch(uriFoto);
        } catch (ActivityNotFoundException e) {
            archivoFoto.delete();
            Toast.makeText(this, R.string.sin_app_camara, Toast.LENGTH_LONG).show();
        }
    }

    /** Crea un archivo vacio con nombre unico en la carpeta privada de imagenes de la app. */
    private File crearArchivoFoto() throws IOException {
        String fecha = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        File carpeta = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile("FOTO_" + fecha + "_", ".jpg", carpeta);
    }

    /** Abre el Formulario enviandole la ruta de la foto como "extra" del Intent. */
    private void abrirFormulario(String rutaFoto) {
        Intent intent = new Intent(this, FormularioActivity.class);
        intent.putExtra(EXTRA_RUTA_FOTO, rutaFoto);
        startActivity(intent);
    }
}
