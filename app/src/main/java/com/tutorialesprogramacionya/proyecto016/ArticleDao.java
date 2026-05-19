package com.tutorialesprogramacionya.proyecto016;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/**
 * Data Access Object for the articles table.
 */
public class ArticleDao {
    private final AdminSQLiteOpenHelper dbHelper;

    public ArticleDao(Context context) {
        this.dbHelper = new AdminSQLiteOpenHelper(context, "administracion", null, 1);
    }

    public long insert(String code, String description, String price) {
        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("codigo", code);
            values.put("descripcion", description);
            values.put("precio", price);
            return db.insert("articulos", null, values);
        }
    }

    public Article findByCode(String code) {
        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.rawQuery("select descripcion,precio from articulos where codigo=?", new String[]{code})) {
            if (cursor.moveToFirst()) {
                return new Article(code, cursor.getString(0), cursor.getString(1));
            }
        }
        return null;
    }

    public Article findByDescription(String description) {
        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.rawQuery("select codigo,precio from articulos where descripcion=?", new String[]{description})) {
            if (cursor.moveToFirst()) {
                return new Article(cursor.getString(0), description, cursor.getString(1));
            }
        }
        return null;
    }

    public int deleteByCode(String code) {
        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            return db.delete("articulos", "codigo=?", new String[]{code});
        }
    }

    public int update(String code, String description, String price) {
        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("descripcion", description);
            values.put("precio", price);
            return db.update("articulos", values, "codigo=?", new String[]{code});
        }
    }

    public static class Article {
        public final String code;
        public final String description;
        public final String price;

        public Article(String code, String description, String price) {
            this.code = code;
            this.description = description;
            this.price = price;
        }
    }
}
