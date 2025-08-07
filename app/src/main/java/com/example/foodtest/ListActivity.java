package com.example.foodtest;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewList;
    private RecyclerView recyclerViewTypes;
    private RecipeAdapter recipeAdapter;
    private RecipeDataSource recipeDataSource;
    private TypeAdapter typeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        recyclerViewTypes = findViewById(R.id.recyclerViewTypes);
        recyclerViewList = findViewById(R.id.recyclerViewList);

        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        typeAdapter = new TypeAdapter(getUniqueTypesFromDatabase(), new TypeAdapter.OnTypeClickListener() {
            @Override
            public void onTypeClick(String type) {
                showRecipesByType(type);
            }
        });

        recyclerViewTypes.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewTypes.setAdapter(typeAdapter);

        recipeAdapter = new RecipeAdapter(new ArrayList<>());
        recyclerViewList.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewList.setAdapter(recipeAdapter);
    }
    private List<String> getUniqueTypesFromDatabase() {
        return Arrays.asList("Nướng", "Xào", "Luộc");
    }

    private void showRecipesByType(String type) {
        recyclerViewTypes.setVisibility(View.GONE);

        recyclerViewList.setVisibility(View.VISIBLE);

        List<Recipe> recipes = getRecipesByType(type);

        recipeAdapter.setRecipes(recipes);
    }

    private List<Recipe> getRecipesByType(String type) {
        recipeDataSource.open();
        List<Recipe> recipes = recipeDataSource.getRecipesByType(type);
        recipeDataSource.close();
        return recipes;
    }

    private List<Recipe> getRecipesByType() {
        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        String selectedType = getIntent().getStringExtra("selectedType");

        List<Recipe> recipes = recipeDataSource.getRecipesByType(selectedType);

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
