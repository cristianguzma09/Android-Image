package com.cristianguzman.fotos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra la base de datos SQLite "fotos.db".
 * SQLiteOpenHelper se encarga de crearla la primera vez (onCreate)
 * y de actualizarla cuando cambia la version (onUpgrade).
 */
public class FotosDbHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "fotos.db";
    private static final int VERSION_BD = 1;

    public static final String TABLA_FOTOS = "fotos";
    public static final String COL_ID = "id";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_DESCRIPCION = "descripcion";
    public static final String COL_RUTA = "ruta";

    public FotosDbHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    /** Se ejecuta una sola vez, cuando la base de datos todavia no existe. */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLA_FOTOS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOMBRE + " TEXT NOT NULL, "
                + COL_DESCRIPCION + " TEXT NOT NULL, "
                + COL_RUTA + " TEXT NOT NULL)");
    }

    /** Se ejecuta cuando subimos VERSION_BD. Aqui simplemente recreamos la tabla. */
    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_FOTOS);
        onCreate(db);
    }

    /**
     * Inserta una foto y devuelve el id generado (o -1 si hubo error).
     * ContentValues arma el INSERT de forma segura, sin concatenar texto del usuario.
     */
    public long insertarFoto(String nombre, String descripcion, String ruta) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put(COL_NOMBRE, nombre);
        valores.put(COL_DESCRIPCION, descripcion);
        valores.put(COL_RUTA, ruta);
        return db.insert(TABLA_FOTOS, null, valores);
    }

    /** Devuelve todas las fotos, de la mas reciente a la mas antigua. */
    public List<Foto> obtenerFotos() {
        List<Foto> fotos = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        // try-with-resources cierra el Cursor automaticamente
        try (Cursor cursor = db.query(TABLA_FOTOS, null, null, null, null, null,
                COL_ID + " DESC")) {
            while (cursor.moveToNext()) {
                fotos.add(leerFoto(cursor));
            }
        }
        return fotos;
    }

    /** Busca una foto por su id. Devuelve null si no existe. */
    public Foto obtenerFotoPorId(long id) {
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor cursor = db.query(TABLA_FOTOS, null, COL_ID + " = ?",
                new String[]{String.valueOf(id)}, null, null, null)) {
            return cursor.moveToFirst() ? leerFoto(cursor) : null;
        }
    }

    private Foto leerFoto(Cursor cursor) {
        return new Foto(
                cursor.getLong(cursor.getColumnIndexOrThrow(COL_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRIPCION)),
                cursor.getString(cursor.getColumnIndexOrThrow(COL_RUTA)));
    }
}
