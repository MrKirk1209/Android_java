package com.example.lr2_1;

import android.app.AlertDialog;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class RecipeDetailActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private VideoView videoView;
    private Button btnPlayVoice;
    private TextView tvHeaderTimers;


    private LinearLayout layoutTimer1, layoutTimer2;
    private TimerController timer1;
    private TimerController timer2;
    private Uri customTimerSound,customTimerSoundSecond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LocaleHelper.loadLocale(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);
        playTransitionSound();
        TextView title = findViewById(R.id.tvDetailTitle);
        TextView ingredients = findViewById(R.id.tvDetailIngredients);
        TextView steps = findViewById(R.id.tvDetailSteps);
        TextView meta = findViewById(R.id.tvDetailMeta);

        btnPlayVoice = findViewById(R.id.btnPlayVoice);
        videoView = findViewById(R.id.videoViewRecipe);
        tvHeaderTimers = findViewById(R.id.tvHeaderTimers);

        int titleId = getIntent().getIntExtra("TITLE_ID", 0);
        int ingrId = getIntent().getIntExtra("INGR_ID", 0);
        int stepsId = getIntent().getIntExtra("STEPS_ID", 0);
        String category = getIntent().getStringExtra("CATEGORY");
        String cuisine = getIntent().getStringExtra("CUISINE");

        title.setText(titleId);
        ingredients.setText(ingrId);
        steps.setText(stepsId);
        meta.setText(getTranslatedText(category) + " | " + getTranslatedText(cuisine));

        layoutTimer1 = findViewById(R.id.layoutTimer1);
        layoutTimer2 = findViewById(R.id.layoutTimer2);
        customTimerSound = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.timer_first);
        customTimerSoundSecond = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.timer_second);

        // Таймеры
        if (titleId == R.string.rec_1_title) {

            btnPlayVoice.setVisibility(View.VISIBLE);
            btnPlayVoice.setOnClickListener(v -> playVoiceOver());


            showTimers(true, true);

            TextView lbl1 = findViewById(R.id.tvTimer1Label);
            lbl1.setText(R.string.timer_boil_milk);

            timer1 = new TimerController(
                    findViewById(R.id.tvTimer1Value),
                    findViewById(R.id.btnTimer1Start),
                    findViewById(R.id.btnTimer1Pause),
                    findViewById(R.id.btnTimer1Reset),
                    customTimerSound
            );
            timer1.setTime(1 * 60 * 1000);


            LinearLayout timer1ClickArea = findViewById(R.id.timer1ClickArea);
            timer1ClickArea.setBackgroundResource(R.drawable.bg_timer_rounded);
            findViewById(R.id.ivTimer1Pencil).setVisibility(View.VISIBLE);
            ((TextView) findViewById(R.id.tvTimer1Value)).setTypeface(null, android.graphics.Typeface.BOLD);

            timer1.enableEditing(this, timer1ClickArea);


            TextView lbl2 = findViewById(R.id.tvTimer2Label);
            lbl2.setText(R.string.timer_steep_oats);

            timer2 = new TimerController(
                    findViewById(R.id.tvTimer2Value),
                    findViewById(R.id.btnTimer2Start),
                    findViewById(R.id.btnTimer2Pause),
                    findViewById(R.id.btnTimer2Reset),
                    customTimerSoundSecond
            );
            timer2.setTime(2 * 60 * 1000);
        }


        else if (titleId == R.string.rec_2_title) {
            showTimers(true, true);


            TextView lbl1 = findViewById(R.id.tvTimer1Label);
            lbl1.setText(R.string.timer_broth);

            timer1 = new TimerController(
                    findViewById(R.id.tvTimer1Value),
                    findViewById(R.id.btnTimer1Start),
                    findViewById(R.id.btnTimer1Pause),
                    findViewById(R.id.btnTimer1Reset),
                    customTimerSound
            );
            timer1.setTime(20 * 60 * 1000);

            LinearLayout timer1ClickArea = findViewById(R.id.timer1ClickArea);
            timer1ClickArea.setBackground(null);
            findViewById(R.id.ivTimer1Pencil).setVisibility(View.GONE);
            ((TextView) findViewById(R.id.tvTimer1Value)).setTypeface(null, android.graphics.Typeface.NORMAL);
            timer1ClickArea.setClickable(false);

            TextView lbl2 = findViewById(R.id.tvTimer2Label);
            lbl2.setText(R.string.timer_chicken);

            timer2 = new TimerController(
                    findViewById(R.id.tvTimer2Value),
                    findViewById(R.id.btnTimer2Start),
                    findViewById(R.id.btnTimer2Pause),
                    findViewById(R.id.btnTimer2Reset),
                    customTimerSoundSecond
            );
            timer2.setTime(60 * 60 * 1000);
        }


        else if (titleId == R.string.rec_3_title) {
            videoView.setVisibility(View.VISIBLE);
            String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.video_pasta;
            videoView.setVideoURI(Uri.parse(videoPath));
            MediaController mediaController = new MediaController(this);
            videoView.setMediaController(mediaController);
            mediaController.setAnchorView(videoView);
        }

        else if (titleId == R.string.rec_4_title) {
            showTimers(true, true);


            TextView lbl1 = findViewById(R.id.tvTimer1Label);
            lbl1.setText(R.string.timer_dough_rest);

            timer1 = new TimerController(
                    findViewById(R.id.tvTimer1Value),
                    findViewById(R.id.btnTimer1Start),
                    findViewById(R.id.btnTimer1Pause),
                    findViewById(R.id.btnTimer1Reset),
                    customTimerSound
            );
            timer1.setTime(30 * 60 * 1000);


            LinearLayout timer1ClickArea = findViewById(R.id.timer1ClickArea);
            timer1ClickArea.setBackground(null);
            findViewById(R.id.ivTimer1Pencil).setVisibility(View.GONE); // Прячем карандаш
            ((TextView) findViewById(R.id.tvTimer1Value)).setTypeface(null, android.graphics.Typeface.NORMAL); // Обычный шрифт
            timer1ClickArea.setClickable(false);


            TextView lbl2 = findViewById(R.id.tvTimer2Label);
            lbl2.setText(R.string.timer_boiling);

            timer2 = new TimerController(
                    findViewById(R.id.tvTimer2Value),
                    findViewById(R.id.btnTimer2Start),
                    findViewById(R.id.btnTimer2Pause),
                    findViewById(R.id.btnTimer2Reset),
                    customTimerSoundSecond
            );
            timer2.setTime(10 * 60 * 1000);
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Рецепт");
        }
    }
    private void playTransitionSound() {
        try {
            MediaPlayer transitionPlayer = MediaPlayer.create(this, R.raw.transition_sound);
            transitionPlayer.setOnCompletionListener(MediaPlayer::release);
            transitionPlayer.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void showTimers(boolean show1, boolean show2) {
        tvHeaderTimers.setVisibility(View.VISIBLE);
        if (show1) layoutTimer1.setVisibility(View.VISIBLE);
        if (show2) layoutTimer2.setVisibility(View.VISIBLE);
    }
    private class TimerController {
        private TextView tvTime;
        private Button btnStart, btnPause, btnReset;
        private CountDownTimer countDownTimer;
        private long startTimeInMillis;
        private long timeLeftInMillis;
        private boolean isTimerRunning;
        private Uri finishSoundUri;
        private MediaPlayer timerPlayer;

        public TimerController(TextView tvTime, Button btnStart, Button btnPause, Button btnReset, Uri soundUri) {
            this.tvTime = tvTime;
            this.btnStart = btnStart;
            this.btnPause = btnPause;
            this.btnReset = btnReset;
            this.finishSoundUri = soundUri;

            btnStart.setOnClickListener(v -> startTimer());
            btnPause.setOnClickListener(v -> pauseTimer());
            btnReset.setOnClickListener(v -> resetTimer());
            updateButtons();
        }

        public void enableEditing(AppCompatActivity activity, View clickTarget) {
            // Делаем кликабельным весь блок
            clickTarget.setOnClickListener(v -> {
                if (!isTimerRunning) {
                    showEditDialog(activity);
                } else {
                    Toast.makeText(activity, "Сначала поставьте паузу", Toast.LENGTH_SHORT).show();
                }
            });
        }

        private void showEditDialog(AppCompatActivity activity) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle(R.string.dialog_edit_time_title);

            final EditText input = new EditText(activity);
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
            builder.setView(input);

            builder.setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> {
                try {
                    int minutes = Integer.parseInt(input.getText().toString());
                    setTime(minutes * 60 * 1000L);
                } catch (NumberFormatException e) {
                    Toast.makeText(activity, "Ошибка ввода", Toast.LENGTH_SHORT).show();
                }
            });
            builder.setNegativeButton(R.string.dialog_btn_cancel, (dialog, which) -> dialog.cancel());
            builder.show();
        }

        public void setTime(long timeInMillis) {
            this.startTimeInMillis = timeInMillis;
            this.timeLeftInMillis = timeInMillis;
            updateCountDownText();
        }

        private void startTimer() {
            if (isTimerRunning) return;

            countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    timeLeftInMillis = millisUntilFinished;
                    updateCountDownText();
                }

                @Override
                public void onFinish() {
                    isTimerRunning = false;
                    timeLeftInMillis = 0;
                    updateCountDownText();
                    updateButtons();
                    playFinishSound();
                    Toast.makeText(RecipeDetailActivity.this, "Готово!", Toast.LENGTH_SHORT).show();
                }
            }.start();

            isTimerRunning = true;
            updateButtons();
        }

        private void pauseTimer() {
            if (countDownTimer != null) countDownTimer.cancel();
            isTimerRunning = false;
            updateButtons();
        }

        private void resetTimer() {
            if (countDownTimer != null) countDownTimer.cancel();
            if (timerPlayer != null && timerPlayer.isPlaying()) timerPlayer.stop();

            isTimerRunning = false;
            timeLeftInMillis = startTimeInMillis;
            updateCountDownText();
            updateButtons();
            tvTime.setTextColor(Color.BLACK);
        }

        private void updateCountDownText() {
            int minutes = (int) (timeLeftInMillis / 1000) / 60;
            int seconds = (int) (timeLeftInMillis / 1000) % 60;
            String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
            tvTime.setText(timeFormatted);

            if (timeLeftInMillis < 60000 && timeLeftInMillis > 0) {
                tvTime.setTextColor(Color.RED);
            } else {
                tvTime.setTextColor(Color.BLACK);
            }
        }

        private void playFinishSound() {
            try {
                timerPlayer = MediaPlayer.create(tvTime.getContext(), finishSoundUri);
                timerPlayer.start();
            } catch (Exception e) { e.printStackTrace(); }
        }

        private void updateButtons() {
            if (isTimerRunning) {
                btnStart.setVisibility(View.GONE);
                btnPause.setVisibility(View.VISIBLE);
                btnReset.setVisibility(View.VISIBLE);
                tvTime.setClickable(false);
            } else {
                btnStart.setVisibility(View.VISIBLE);
                btnPause.setVisibility(View.GONE);
                btnReset.setVisibility(timeLeftInMillis != startTimeInMillis ? View.VISIBLE : View.GONE);
                tvTime.setClickable(true);
            }
        }

        public void stopTimer() {
            if (countDownTimer != null) countDownTimer.cancel();
            if (timerPlayer != null) timerPlayer.release();
        }
    }

    // --- АУДИО ОЗВУЧКА ---
    private void playVoiceOver() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop(); mediaPlayer.release(); mediaPlayer = null;
            btnPlayVoice.setText(R.string.btn_play_audio);
            return;
        }
        String lang = Locale.getDefault().getLanguage();
        int soundResId;
        if (lang.equals("ru")) soundResId = R.raw.oatmeal_with_berries_ru;
        else if (lang.equals("es")) soundResId = R.raw.oatmeal_with_berries_es;
        else soundResId = R.raw.oatmeal_with_berries_en;

        try {
            mediaPlayer = MediaPlayer.create(this, soundResId);
            mediaPlayer.setOnCompletionListener(mp -> {
                mp.release(); mediaPlayer = null;
                btnPlayVoice.setText(R.string.btn_play_audio);
            });
            mediaPlayer.start();
            btnPlayVoice.setText(R.string.btn_stop_audio);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private String getTranslatedText(String key) {
        if (key == null) return "";
        switch (key) {
            case "breakfast": return getString(R.string.filter_breakfast);
            case "lunch":     return getString(R.string.filter_lunch);
            case "dinner":    return getString(R.string.filter_dinner);
            case "italian":   return getString(R.string.filter_cuisine_italian);
            case "slavic":    return getString(R.string.filter_cuisine_slavic);
            case "european":  return getString(R.string.filter_cuisine_european);
            default: return key;
        }
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.stop(); mediaPlayer.release(); mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        if (timer1 != null) timer1.stopTimer();
        if (timer2 != null) timer2.stopTimer();
        if (mediaPlayer != null) { mediaPlayer.release(); }
        super.onDestroy();
    }
}