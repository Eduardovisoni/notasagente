package com.example.notas.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "shopping_list.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_SHOPPING = "shopping_items";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_PRODUCT_NAME = "product_name";
    public static final String COLUMN_IS_PURCHASED = "is_purchased";
    public static final String COLUMN_DATE = "date";

    private static final String CREATE_TABLE_SHOPPING =
            "CREATE TABLE " + TABLE_SHOPPING + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_PRODUCT_NAME + " TEXT NOT NULL, " +
                    COLUMN_IS_PURCHASED + " INTEGER NOT NULL, " +
                    COLUMN_DATE + " TEXT NOT NULL)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_SHOPPING);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHOPPING);
        onCreate(db);
    }

    public long insertItem(String productName, boolean isPurchased, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, productName);
        values.put(COLUMN_IS_PURCHASED, isPurchased ? 1 : 0);
        values.put(COLUMN_DATE, date);
        return db.insert(TABLE_SHOPPING, null, values);
    }

    public List<ShoppingItem> getAllItems() {
        List<ShoppingItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SHOPPING;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem(
                    cursor.getLong(cursor.getColumnIndex(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)),
                    cursor.getInt(cursor.getColumnIndex(COLUMN_IS_PURCHASED)) == 1,
                    cursor.getString(cursor.getColumnIndex(COLUMN_DATE))
                );
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public List<ShoppingItem> getItemsByStatus(boolean isPurchased) {
        List<ShoppingItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SHOPPING +
                           " WHERE " + COLUMN_IS_PURCHASED + " = ?";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{isPurchased ? "1" : "0"});

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem(
                    cursor.getLong(cursor.getColumnIndex(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)),
                    cursor.getInt(cursor.getColumnIndex(COLUMN_IS_PURCHASED)) == 1,
                    cursor.getString(cursor.getColumnIndex(COLUMN_DATE))
                );
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public List<ShoppingItem> getItemsByDate(String date) {
        List<ShoppingItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SHOPPING +
                           " WHERE " + COLUMN_DATE + " = ?";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{date});

        if (cursor.moveToFirst()) {
            do {
                ShoppingItem item = new ShoppingItem(
                    cursor.getLong(cursor.getColumnIndex(COLUMN_ID)),
                    cursor.getString(cursor.getColumnIndex(COLUMN_PRODUCT_NAME)),
                    cursor.getInt(cursor.getColumnIndex(COLUMN_IS_PURCHASED)) == 1,
                    cursor.getString(cursor.getColumnIndex(COLUMN_DATE))
                );
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public int updateItem(ShoppingItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_PRODUCT_NAME, item.getProductName());
        values.put(COLUMN_IS_PURCHASED, item.isPurchased() ? 1 : 0);
        values.put(COLUMN_DATE, item.getDate());
        return db.update(TABLE_SHOPPING, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(item.getId())});
    }

    public void deleteItem(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SHOPPING, COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)});
    }
}
