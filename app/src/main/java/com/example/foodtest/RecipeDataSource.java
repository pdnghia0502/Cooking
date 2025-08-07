package com.example.foodtest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.util.ArrayList;
import java.util.List;

public class RecipeDataSource {

    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public RecipeDataSource(Context context) {

        dbHelper = new DatabaseHelper(context);
    }

    public void open() {

        database = dbHelper.getWritableDatabase();
    }

    public void close() {

        dbHelper.close();
    }

    public List<Recipe> getHighlightedRecipes(String type) {
        List<Recipe> recipes = new ArrayList<>();
        Cursor cursor;
        if (type.isEmpty()) {
            cursor = database.rawQuery("SELECT * FROM recipes LIMIT 3", null);
        } else {
            cursor = database.rawQuery("SELECT * FROM recipes WHERE type = ? LIMIT 3", new String[]{type});
        }
        try {
            while (cursor.moveToNext()) {
                recipes.add(createRecipeFromCursor(cursor));
            }
        } finally {
            cursor.close();
        }
        return recipes;
    }

    public List<Recipe> getRecipesByType(String type) {
        if (type == null) {
            return new ArrayList<>();
        }

        List<Recipe> recipes = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM recipes WHERE type = ?", new String[]{type});
        try {
            while (cursor.moveToNext()) {
                recipes.add(createRecipeFromCursor(cursor));
            }
        } finally {
            cursor.close();
        }
        return recipes;
    }


    public List<Recipe> searchRecipesByName(String name) {
        List<Recipe> recipes = new ArrayList<>();
        Cursor cursor = database.rawQuery("SELECT * FROM recipes WHERE name LIKE ?", new String[]{"%" + name + "%"});
        try {
            while (cursor.moveToNext()) {
                recipes.add(createRecipeFromCursor(cursor));
            }
        } finally {
            cursor.close();
        }
        return recipes;
    }
    // Trong lớp RecipeDataSource
    public Recipe getRecipeDetailsById(int recipeId) {
        Recipe recipe = null;
        Cursor cursor = database.rawQuery("SELECT * FROM recipes WHERE id = ?", new String[]{String.valueOf(recipeId)});
        try {
            if (cursor.moveToFirst()) {
                recipe = createRecipeFromCursor(cursor);
            }
        } finally {
            cursor.close();
        }
        return recipe;
    }


    private Recipe createRecipeFromCursor(Cursor cursor) {
        Recipe recipe = new Recipe();
        recipe.setId(cursor.getInt(cursor.getColumnIndex("id")));
        recipe.setImageBlob(cursor.getBlob(cursor.getColumnIndex("image_url")));
        recipe.setName(cursor.getString(cursor.getColumnIndex("name")));
        recipe.setType(cursor.getString(cursor.getColumnIndex("type")));
        recipe.setIngredients(cursor.getString(cursor.getColumnIndex("ingredients")));
        recipe.setCookingInstructions(cursor.getString(cursor.getColumnIndex("cooking_instructions")));
        return recipe;
    }

}