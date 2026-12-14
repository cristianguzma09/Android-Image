package com.cristianguzman.fotos;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Adapter del RecyclerView: convierte cada objeto Foto en una fila visual (item_foto.xml).
 */
public class FotoAdapter extends RecyclerView.Adapter<FotoAdapter.FotoViewHolder> {

    /** Interfaz para avisar a la Activity que se toco una foto. */
    public interface OnFotoClickListener {
        void onFotoClick(Foto foto);
    }

    private final List<Foto> fotos;
    private final OnFotoClickListener listener;

    public FotoAdapter(List<Foto> fotos, OnFotoClickListener listener) {
        this.fotos = fotos;
        this.listener = listener;
    }

    /** Crea una fila nueva "inflando" el XML. Se llama pocas veces: las filas se reciclan. */
    @NonNull
    @Override
    public FotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_foto, parent, false);
        return new FotoViewHolder(vista);
    }

    /** Llena una fila (nueva o reciclada) con los datos de la foto en esa posicion. */
    @Override
    public void onBindViewHolder(@NonNull FotoViewHolder holder, int position) {
        Foto foto = fotos.get(position);
        holder.tvNombre.setText(foto.getNombre());
        holder.tvDescripcion.setText(foto.getDescripcion());
        Bitmap miniatura = ImagenUtils.cargarImagen(foto.getRuta(), 160, 160);
        holder.imgMiniatura.setImageBitmap(miniatura);
        holder.itemView.setOnClickListener(v -> listener.onFotoClick(foto));
    }

    @Override
    public int getItemCount() {
        return fotos.size();
    }

    /** ViewHolder: guarda las referencias a las vistas de una fila para no buscarlas cada vez. */
    static class FotoViewHolder extends RecyclerView.ViewHolder {
        final ImageView imgMiniatura;
        final TextView tvNombre;
        final TextView tvDescripcion;

        FotoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMiniatura = itemView.findViewById(R.id.imgMiniatura);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
        }
    }
}
