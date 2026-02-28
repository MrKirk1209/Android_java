package com.example.lr2_1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RecipeDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        LocaleHelper.loadLocale(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);


        TextView title = findViewById(R.id.tvDetailTitle);
        TextView ingredients = findViewById(R.id.tvDetailIngredients);
        TextView steps = findViewById(R.id.tvDetailSteps);
        TextView meta = findViewById(R.id.tvDetailMeta);


        int titleId = getIntent().getIntExtra("TITLE_ID", 0);
        int ingrId = getIntent().getIntExtra("INGR_ID", 0);
        int stepsId = getIntent().getIntExtra("STEPS_ID", 0);


        String category = getIntent().getStringExtra("CATEGORY");
        String cuisine = getIntent().getStringExtra("CUISINE");


        title.setText(titleId);
        ingredients.setText(ingrId);
        steps.setText(stepsId);

        String categoryTranslated = getTranslatedText(category);
        String cuisineTranslated = getTranslatedText(cuisine);

        meta.setText(categoryTranslated + " | " + cuisineTranslated);
    }
    private String getTranslatedText(String key) {
        if (key == null) return "";

        switch (key) {

            case "breakfast":
                return getString(R.string.filter_breakfast);
            case "lunch":
                return getString(R.string.filter_lunch);
            case "dinner":
                return getString(R.string.filter_dinner);


            case "italian":
                return getString(R.string.filter_cuisine_italian);
            case "slavic":
                return getString(R.string.filter_cuisine_slavic);
            case "european":
                return getString(R.string.filter_cuisine_european);


            default:
                return key;
        }
    }
}
