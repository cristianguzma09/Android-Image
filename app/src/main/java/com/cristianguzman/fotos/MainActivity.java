package com.cristianguzman.fotos;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla "Menu": punto de entrada de la aplicacion.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Conecta esta Activity con su diseno XML (res/layout/activity_main.xml)
        setContentView(R.layout.activity_main);
    }
}
