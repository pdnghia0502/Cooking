package com.example.foodtest;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private RecyclerView recyclerViewSearch;
    private RecipeAdapter recipeAdapter;
    private RecipeDataSource recipeDataSource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        recyclerViewSearch = findViewById(R.id.recyclerViewSearch);
        recyclerViewSearch.setLayoutManager(new LinearLayoutManager(this));

        recipeAdapter = new RecipeAdapter(searchRecipes(""));
        recyclerViewSearch.setAdapter(recipeAdapter);

        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                recipeAdapter.setRecipes(searchRecipes(charSequence.toString()));
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
    }

    private List<Recipe> searchRecipes(String query) {
        recipeDataSource = new RecipeDataSource(this);
        recipeDataSource.open();

        List<Recipe> recipes = recipeDataSource.searchRecipesByName(query);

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
