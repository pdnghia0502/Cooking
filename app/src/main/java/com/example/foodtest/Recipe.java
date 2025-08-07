package com.example.foodtest;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.ByteArrayOutputStream;
import java.io.Serializable;

public class Recipe implements Serializable {
    private int id;
    private String imageUrl;
    private String name;
    private String type;
    private String ingredients;
    private String cookingInstructions;
    private byte[] imageBlob;

    public Recipe() {
    }

    public Recipe(int id, String imageUrl, String name, String type, String ingredients, String cookingInstructions) {
        this.id = id;
        this.imageUrl = imageUrl;
        this.name = name;
        this.type = type;
        this.ingredients = ingredients;
        this.cookingInstructions = cookingInstructions;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public String getCookingInstructions() {
        return cookingInstructions;
    }

    public void setCookingInstructions(String cookingInstructions) {
        this.cookingInstructions = cookingInstructions;
    }
    public byte[] getImageBlob() {
        return imageBlob;
    }

    public void setImageBlob(byte[] imageBlob) {
        this.imageBlob = imageBlob;
    }
    public Bitmap getImageBitmap() {
        if (imageBlob != null && imageBlob.length > 0) {
            return BitmapFactory.decodeByteArray(imageBlob, 0, imageBlob.length);
        } else {
            return null;
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 200, stream);
            imageBlob = stream.toByteArray();
        }
    }
}
