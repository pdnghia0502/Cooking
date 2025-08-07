package com.example.foodtest;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HighlightActivity extends AppCompatActivity implements TypeAdapter.OnTypeClickListener {

    private RecyclerView recyclerViewHighlight;
    private RecipeAdapter recipeAdapter;
    private RecipeDataSource recipeDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_highlight);

        recyclerViewHighlight = findViewById(R.id.recyclerViewHighlight);
        recyclerViewHighlight.setLayoutManager(new LinearLayoutManager(this));

        String selectedType = getIntent().getStringExtra("selectedType");

        recipeAdapter = new RecipeAdapter(getHighlightedRecipes(selectedType));
        recyclerViewHighlight.setAdapter(recipeAdapter);
    }

    private List<Recipe> getHighlightedRecipes(String type) {
        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        List<Recipe> recipes = recipeDataSource.getHighlightedRecipes(type != null ? type : "");

        recipeDataSource.close();

        return recipes;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (recipeDataSource != null) {
            recipeDataSource.close();
        }
    }

    @Override
    public void onTypeClick(String type) {
        Intent intent = new Intent(HighlightActivity.this, DetailListActivity.class);
        intent.putExtra("selectedType", type);
        startActivity(intent);
    }
}
