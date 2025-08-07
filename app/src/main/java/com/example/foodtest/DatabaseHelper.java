package com.example.foodtest;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

import java.io.ByteArrayOutputStream;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "recipe_db.db";
    private static final int DATABASE_VERSION = 3;

    // Create table
    private static final String CREATE_TABLE_RECIPES = "CREATE TABLE recipes ("
            + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
            + "image_blob BLOB,"
            + "name TEXT,"
            + "type TEXT,"
            + "ingredients TEXT,"
            + "cooking_instructions TEXT)";

    private Context context;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context.getApplicationContext();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_RECIPES);
        insertSampleData(db, this.context);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    private void insertSampleData(SQLiteDatabase db, Context context) {
        insertRecipe(db, "Món ăn mẫu 1", "Nướng", "Nguyên liệu mẫu 1", "Cách nấu mẫu 1", R.drawable.food01, context);
        insertRecipe(db, "Món ăn mẫu 2", "Luộc", "Nguyên liệu mẫu 2", "Cách nấu mẫu 2", R.drawable.food02, context);
        insertRecipe(db, "Món ăn mẫu 3", "Xào", "Nguyên liệu mẫu 3", "Cách nấu mẫu 3", R.drawable.food03, context);

    }

    private long insertRecipe(SQLiteDatabase db, String name, String type, String ingredients, String cookingInstructions, int imageResourceId, Context context) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("type", type);
        values.put("ingredients", ingredients);
        values.put("cooking_instructions", cookingInstructions);
        values.put("image_blob", getByteArrayFromDrawable(imageResourceId, context));

        return db.insert("recipes", null, values);
    }

    private byte[] getByteArrayFromDrawable(int drawableId, Context context) {
        BitmapDrawable drawable = (BitmapDrawable) context.getResources().getDrawable(drawableId);
        Bitmap bitmap = drawable.getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 200, stream);
        return stream.toByteArray();
    }

}
