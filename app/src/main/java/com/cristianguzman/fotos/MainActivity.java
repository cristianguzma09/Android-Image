package com.cristianguzman.fotos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla "Menu": punto de entrada de la aplicacion.
 * Desde aqui se navega a las demas pantallas usando Intents explicitos.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Conecta esta Activity con su diseno XML (res/layout/activity_main.xml)
        setContentView(R.layout.activity_main);

        // findViewById busca en el layout la vista que tiene ese id
        Button btnTomarFoto = findViewById(R.id.btnTomarFoto);
        Button btnListado = findViewById(R.id.btnListado);

        // Por ahora "Tomar Fotografia" abre el formulario directamente.
        // En la Etapa 3 primero abrira la camara.
        btnTomarFoto.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
            startActivity(intent);
        });

        btnListado.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListadoActivity.class);
            startActivity(intent);
        });
    }
}
