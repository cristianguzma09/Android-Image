package com.cristianguzman.fotos;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla "Listado de Fotos". En la Etapa 5 se llenara desde SQLite con un RecyclerView.
 */
public class ListadoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado);

        Button btnAceptar = findViewById(R.id.btnAceptar);
        btnAceptar.setOnClickListener(v -> finish());
    }
}
