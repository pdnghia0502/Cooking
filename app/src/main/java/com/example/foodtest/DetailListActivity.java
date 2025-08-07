package com.example.foodtest;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DetailListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewDetail;
    private RecipeAdapter recipeAdapter;
    private RecipeDataSource recipeDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_list);

        recyclerViewDetail = findViewById(R.id.recyclerViewDetail);
        recyclerViewDetail.setLayoutManager(new LinearLayoutManager(this));

        String selectedType = getIntent().getStringExtra("selectedType");

        recipeAdapter = new RecipeAdapter(getRecipesByType(selectedType));
        recyclerViewDetail.setAdapter(recipeAdapter);
    }

    private List<Recipe> getRecipesByType(String type) {
        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        List<Recipe> recipes = recipeDataSource.getRecipesByType(type);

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
}
