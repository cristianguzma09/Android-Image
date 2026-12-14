package com.cristianguzman.fotos;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;

import androidx.exifinterface.media.ExifInterface;

import java.io.IOException;

/**
 * Utilidades para cargar fotos desde disco sin agotar la memoria
 * y con la orientacion correcta.
 */
public final class ImagenUtils {

    private ImagenUtils() {
    }

    /**
     * Carga la imagen reducida a un tamano cercano a anchoMax x altoMax
     * y la rota segun los datos EXIF que guarda la camara.
     */
    public static Bitmap cargarImagen(String ruta, int anchoMax, int altoMax) {
        // 1. Solo leer dimensiones, sin cargar los pixeles
        BitmapFactory.Options opciones = new BitmapFactory.Options();
        opciones.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(ruta, opciones);

        // 2. Calcular cuanto reducir (potencias de 2)
        int escala = 1;
        while (opciones.outWidth / (escala * 2) >= anchoMax
                && opciones.outHeight / (escala * 2) >= altoMax) {
            escala *= 2;
        }

        // 3. Cargar la imagen ya reducida
        opciones.inJustDecodeBounds = false;
        opciones.inSampleSize = escala;
        Bitmap bitmap = BitmapFactory.decodeFile(ruta, opciones);
        if (bitmap == null) {
            return null;
        }

        // 4. Corregir la rotacion (muchas camaras guardan la foto "acostada")
        int grados = obtenerRotacion(ruta);
        if (grados == 0) {
            return bitmap;
        }
        Matrix matriz = new Matrix();
        matriz.postRotate(grados);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matriz, true);
    }

    private static int obtenerRotacion(String ruta) {
        try {
            ExifInterface exif = new ExifInterface(ruta);
            int orientacion = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL);
            switch (orientacion) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    return 90;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    return 180;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    return 270;
                default:
                    return 0;
            }
        } catch (IOException e) {
            return 0;
        }
    }
}
