package com.example.foodtest;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private ImageView imageViewDetail;
    private TextView textViewNameDetail;
    private TextView textViewTypeDetail;
    private TextView textViewIngredientsDetail;
    private TextView textViewCookingInstructionsDetail;

    private RecipeDataSource recipeDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Ánh xạ các View
        imageViewDetail = findViewById(R.id.imageViewDetail);
        textViewNameDetail = findViewById(R.id.textViewNameDetail);
        textViewTypeDetail = findViewById(R.id.textViewTypeDetail);
        textViewIngredientsDetail = findViewById(R.id.textViewIngredientsDetail);
        textViewCookingInstructionsDetail = findViewById(R.id.textViewCookingInstructionsDetail);

        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("recipeId")) {
            int recipeId = intent.getIntExtra("recipeId", -1);

            Recipe recipe = recipeDataSource.getRecipeDetailsById(recipeId);

            if (recipe != null) {
                if (recipe.getImageBlob() != null && recipe.getImageBlob().length > 0) {
                    Bitmap bitmap = BitmapFactory.decodeByteArray(recipe.getImageBlob(), 0, recipe.getImageBlob().length);
                    imageViewDetail.setImageBitmap(bitmap);
                }

                textViewNameDetail.setText(recipe.getName());
                textViewTypeDetail.setText(recipe.getType());
                textViewIngredientsDetail.setText(recipe.getIngredients());
                textViewCookingInstructionsDetail.setText(recipe.getCookingInstructions());
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        recipeDataSource.close();
    }
}
