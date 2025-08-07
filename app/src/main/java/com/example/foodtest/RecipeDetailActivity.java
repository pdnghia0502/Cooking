package com.example.foodtest;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imageViewDetail = findViewById(R.id.imageViewDetail);
        TextView textViewNameDetail = findViewById(R.id.textViewNameDetail);
        TextView textViewTypeDetail = findViewById(R.id.textViewTypeDetail);
        TextView textViewIngredientsDetail = findViewById(R.id.textViewIngredientsDetail);
        TextView textViewCookingInstructionsDetail = findViewById(R.id.textViewCookingInstructionsDetail);

        Intent intent = getIntent();
        if (intent != null) {
            Recipe recipe = intent.getParcelableExtra("recipe");
            if (recipe != null) {
                imageViewDetail.setImageURI(Uri.parse(recipe.getImageUrl()));
                textViewNameDetail.setText(recipe.getName());
                textViewTypeDetail.setText(recipe.getType());
                textViewIngredientsDetail.setText(recipe.getIngredients());
                textViewCookingInstructionsDetail.setText(recipe.getCookingInstructions());
            }
        }
    }
}
