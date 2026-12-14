package com.cristianguzman.fotos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Pantalla "Listado de Fotos": se alimenta de SQLite y muestra las fotos en un RecyclerView.
 * Al tocar una foto se abre el Formulario en modo consulta.
 */
public class ListadoActivity extends AppCompatActivity {

    private FotosDbHelper dbHelper;
    private RecyclerView rvFotos;
    private TextView tvVacio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listado);

        dbHelper = new FotosDbHelper(this);
        rvFotos = findViewById(R.id.rvFotos);
        tvVacio = findViewById(R.id.tvVacio);
        Button btnAceptar = findViewById(R.id.btnAceptar);

        // LayoutManager: define como se acomodan las filas (lista vertical)
        rvFotos.setLayoutManager(new LinearLayoutManager(this));
        btnAceptar.setOnClickListener(v -> finish());
    }

    /** onResume se ejecuta cada vez que la pantalla vuelve a estar visible: recargamos la lista. */
    @Override
    protected void onResume() {
        super.onResume();
        cargarFotos();
    }

    private void cargarFotos() {
        List<Foto> fotos = dbHelper.obtenerFotos();
        tvVacio.setVisibility(fotos.isEmpty() ? View.VISIBLE : View.GONE);
        rvFotos.setAdapter(new FotoAdapter(fotos, this::abrirFormulario));
    }

    private void abrirFormulario(Foto foto) {
        Intent intent = new Intent(this, FormularioActivity.class);
        intent.putExtra(FormularioActivity.EXTRA_ID_FOTO, foto.getId());
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}
