package com.mascotas.app;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** Tabla "mascota": idéntica al POJO Mascota (+ fecha_rating para saber las 5 más recientes). */
public class BaseDatos extends SQLiteOpenHelper {
    private static final String DB = "mascotas.db";
    private static final int VERSION = 1;
    private static final int MAX = 5;

    public BaseDatos(Context c) { super(c, DB, null, VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE mascota (" +
            "id INTEGER PRIMARY KEY, " +
            "nombre TEXT NOT NULL, " +
            "foto INTEGER NOT NULL, " +
            "rating INTEGER NOT NULL, " +
            "fecha_rating INTEGER NOT NULL)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS mascota");
        onCreate(db);
    }

    /** Guarda (o actualiza) la mascota con rating y deja solo las 5 más recientes. */
    public void guardarRating(Mascota m) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("id", m.getId());
        cv.put("nombre", m.getNombre());
        cv.put("foto", m.getFoto());
        cv.put("rating", m.getRating());
        cv.put("fecha_rating", System.currentTimeMillis());
        db.insertWithOnConflict("mascota", null, cv, SQLiteDatabase.CONFLICT_REPLACE);
        db.execSQL("DELETE FROM mascota WHERE id NOT IN " +
            "(SELECT id FROM mascota ORDER BY fecha_rating DESC LIMIT " + MAX + ")");
    }

    public List<Mascota> ultimas5() {
        List<Mascota> l = new ArrayList<>();
        Cursor c = getReadableDatabase().rawQuery(
            "SELECT id, nombre, foto, rating FROM mascota ORDER BY fecha_rating DESC LIMIT " + MAX, null);
        while (c.moveToNext())
            l.add(new Mascota(c.getInt(0), c.getString(1), c.getInt(2), c.getInt(3)));
        c.close();
        return l;
    }
}
