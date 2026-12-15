package com.cristianguzman.fotos;

import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

/**
 * Clase base de todas las pantallas.
 *
 * Desde Android 15 (targetSdk 35) las apps se dibujan "edge-to-edge": el contenido ocupa
 * toda la pantalla, incluso detras de la barra de estado (arriba) y la barra de navegacion (abajo).
 * Aqui leemos esos espacios ("insets") y los aplicamos como padding para que nada quede tapado.
 */
public abstract class BaseActivity extends AppCompatActivity {

    /**
     * Configura la Toolbar y los insets. Se llama despues de setContentView().
     *
     * @param mostrarAtras true para mostrar la flecha de regresar en la Toolbar.
     */
    protected void configurarPantalla(boolean mostrarAtras) {
        // Mismo comportamiento en todas las versiones de Android, no solo en la 15+
        EdgeToEdge.enable(this);
        // Iconos claros en la barra de estado, porque la Toolbar es oscura
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(mostrarAtras);
        }

        View raiz = findViewById(R.id.raiz);
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (vista, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            Insets teclado = insets.getInsets(WindowInsetsCompat.Type.ime());

            // Arriba: la Toolbar crece para quedar debajo de la barra de estado
            toolbar.setPadding(barras.left, barras.top, barras.right, 0);
            // Abajo: espacio para la barra de navegacion, o para el teclado si esta abierto
            vista.setPadding(barras.left, 0, barras.right, Math.max(barras.bottom, teclado.bottom));
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /** Flecha de la Toolbar: se comporta igual que el boton "atras" del sistema. */
    @Override
    public boolean onSupportNavigateUp() {
        getOnBackPressedDispatcher().onBackPressed();
        return true;
    }
}
