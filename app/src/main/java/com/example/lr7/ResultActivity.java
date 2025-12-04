package com.example.lr7;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView);

        String scannedText = getIntent().getStringExtra("scanned_text");
        if (scannedText != null) {
            switch (scannedText.toLowerCase()) {
                case "дом":
                    imageView.setImageResource(R.mipmap.home);
                    textView.setText("Дом");
                    break;
                case "машина":
                    imageView.setImageResource(R.mipmap.car);
                    textView.setText("Машина");
                    break;
                case "дерево":
                    imageView.setImageResource(R.mipmap.tree);
                    textView.setText("Дерево");
                    break;
            }
        }
    }
}