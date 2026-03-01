package com.example.lr2_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.widget.Toast;
import java.util.Locale;
import android.net.Uri;
import android.widget.VideoView;
import android.widget.MediaController;
public class RecipeDetailActivity extends AppCompatActivity {
    private MediaPlayer mediaPlayer;
    private Button btnPlayVoice;
    private VideoView videoView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {


        LocaleHelper.loadLocale(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);
        videoView = findViewById(R.id.videoViewRecipe);

        TextView title = findViewById(R.id.tvDetailTitle);
        TextView ingredients = findViewById(R.id.tvDetailIngredients);
        TextView steps = findViewById(R.id.tvDetailSteps);
        TextView meta = findViewById(R.id.tvDetailMeta);

        btnPlayVoice = findViewById(R.id.btnPlayVoice);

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
        playSound();

        if (titleId == R.string.rec_3_title) {


            videoView.setVisibility(View.VISIBLE);


            String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.video_pasta;
            Uri uri = Uri.parse(videoPath);
            videoView.setVideoURI(uri);


            MediaController mediaController = new MediaController(this);
            videoView.setMediaController(mediaController);
            mediaController.setAnchorView(videoView);
        }

        if (titleId == R.string.rec_1_title) {

            btnPlayVoice.setVisibility(View.VISIBLE);


            btnPlayVoice.setOnClickListener(v -> playVoiceOver());
        }




        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Рецепт");
        }
    }

    private void playVoiceOver() {

        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            btnPlayVoice.setText(R.string.btn_play_audio);
            return;
        }


        String lang = Locale.getDefault().getLanguage();


        int soundResId;

        if (lang.equals("ru")) {
            soundResId = R.raw.oatmeal_with_berries_ru;
        } else if (lang.equals("es")) {
            soundResId = R.raw.oatmeal_with_berries_es;
        } else {

            soundResId = R.raw.oatmeal_with_berries_en;
        }


        try {
            mediaPlayer = MediaPlayer.create(this, soundResId);
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release();
                mediaPlayer = null;
                btnPlayVoice.setText(R.string.btn_play_audio);
            });
            mediaPlayer.start();
            btnPlayVoice.setText(R.string.btn_stop_audio);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Audio file not found", Toast.LENGTH_SHORT).show();
        }

    }
    private void playSound() {
        try {

            mediaPlayer = MediaPlayer.create(this, R.raw.transition_sound);

            if (mediaPlayer != null) {
                mediaPlayer.setOnCompletionListener(mp -> {
                    mp.release();
                    mediaPlayer = null;
                });
                mediaPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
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
