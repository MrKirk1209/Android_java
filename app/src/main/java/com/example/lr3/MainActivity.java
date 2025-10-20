package com.example.lr3;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btn1, btn2, btn3, btn4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);


        btn1.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Кнопка 1 нажата", Toast.LENGTH_SHORT).show()
        );

        btn2.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Кнопка 2 нажата", Toast.LENGTH_LONG).show()
        );

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void showDialog(View v) {
        CustomDialogFragment dialog = new CustomDialogFragment();
        dialog.show(getSupportFragmentManager(), "custom");
    }

    public void showDialog2(View v) {
        CustomDialogFragment2 dialog = new CustomDialogFragment2();
        dialog.show(getSupportFragmentManager(), "quiz");
    }

    public void hideAllButtons() {
        Toast.makeText(this, "Скрываю кнопки...", Toast.LENGTH_SHORT).show();

        if (btn1 != null) btn1.setVisibility(Button.INVISIBLE);
        if (btn2 != null) btn2.setVisibility(Button.INVISIBLE);
        if (btn3 != null) btn3.setVisibility(Button.INVISIBLE);
        if (btn4 != null) btn4.setVisibility(Button.INVISIBLE);
    }
    public void changeButtonsColor() {
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);

        if (btn3 != null) btn3.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
    }
}

