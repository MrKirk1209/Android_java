package com.example.lr2_1;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import android.media.MediaPlayer;
import android.content.SharedPreferences;
public class MainActivity extends AppCompatActivity {

    MediaPlayer mPlayer;
    private RecyclerView recyclerView;
    private RecipeAdapter adapter;
    private List<Recipe> allRecipes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LocaleHelper.loadLocale(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (savedInstanceState == null) {
            playWelcomeSound();
        }

        setupLanguageButtons();
        initData();
        recyclerView = findViewById(R.id.recyclerView);

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            adapter = new RecipeAdapter(allRecipes);
            recyclerView.setAdapter(adapter);
        }
        setupFilters();
    }
    private void playOpenRecipeSound() {
        try {
            MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.transition_sound);
            mediaPlayer.setOnCompletionListener(MediaPlayer::release);
            mediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void playWelcomeSound() {
        try {
            MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.welcome_sound);
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
            });
            mediaPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void setupLanguageButtons() {

        Button btnEn = findViewById(R.id.btnEn);
        Button btnRu = findViewById(R.id.btnRu);
        Button btnEs = findViewById(R.id.btnEs);

        if (btnEn != null) btnEn.setOnClickListener(v -> LocaleHelper.setLocale(this, "en"));
        if (btnRu != null) btnRu.setOnClickListener(v -> LocaleHelper.setLocale(this, "ru"));
        if (btnEs != null) btnEs.setOnClickListener(v -> LocaleHelper.setLocale(this, "es"));
    }

    private void initData() {
        allRecipes = new ArrayList<>();
        // Овсянка-завтрак,европейская
        allRecipes.add(new Recipe(R.string.rec_1_title, R.string.rec_1_ingr, R.string.rec_1_steps, "breakfast", "european"));

        // Суп-обед,славянская
        allRecipes.add(new Recipe(R.string.rec_2_title, R.string.rec_2_ingr, R.string.rec_2_steps, "lunch", "slavic"));

        // Карбонара-ужин,итальянская
        allRecipes.add(new Recipe(R.string.rec_3_title, R.string.rec_3_ingr, R.string.rec_3_steps, "dinner", "italian"));
        // Пельмени-обед,славянская
        allRecipes.add(new Recipe(R.string.rec_4_title, R.string.rec_4_ingr, R.string.rec_4_steps, "lunch", "slavic"));

    }

    private void setupFilters() {

        findViewById(R.id.btnFilterAll).setOnClickListener(v -> adapter.setFilteredList(allRecipes));
        findViewById(R.id.btnFilterBreakfast).setOnClickListener(v -> filterList("category", "breakfast"));
        findViewById(R.id.btnFilterLunch).setOnClickListener(v -> filterList("category", "lunch"));
        findViewById(R.id.btnFilterDinner).setOnClickListener(v -> filterList("category", "dinner"));


        findViewById(R.id.btnCuisineSlavic).setOnClickListener(v -> filterList("cuisine", "slavic"));
        findViewById(R.id.btnCuisineItalian).setOnClickListener(v -> filterList("cuisine", "italian"));
        findViewById(R.id.btnCuisineEuropean).setOnClickListener(v -> filterList("cuisine", "european"));
    }


    private void filterList(String type, String value) {
        List<Recipe> filtered = new ArrayList<>();

        for (Recipe r : allRecipes) {
            if (type.equals("category")) {

                if (r.category.equals(value)) {
                    filtered.add(r);
                }
            } else if (type.equals("cuisine")) {

                if (r.cuisine.equals(value)) {
                    filtered.add(r);
                }
            }
        }


        adapter.setFilteredList(filtered);
    }
}