package com.example.lr7;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity extends AppCompatActivity {

    ImageView image;
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        button = findViewById(R.id.btn1);


        androidx.activity.result.ActivityResultLauncher<ScanOptions> barlauncher =
                registerForActivityResult(new ScanContract(), result -> {
                    if (result.getContents() != null) {
                        String scannedText = result.getContents();
                        if (scannedText.equalsIgnoreCase("дом") ||
                                scannedText.equalsIgnoreCase("машина") ||
                                scannedText.equalsIgnoreCase("дерево")) {
                            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                            intent.putExtra("scanned_text", scannedText);
                            startActivity(intent);

                        } else {
                            Toast.makeText(MainActivity.this,
                                    "Неизвестный QR-код: " + scannedText,
                                    Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(MainActivity.this,
                                "Сканирование отменено",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(MainActivity.this,
                        Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                    ScanOptions scanOptions = new ScanOptions();
                    scanOptions.setPrompt("Наведите камеру на QR-код");
                    scanOptions.setBeepEnabled(true);
                    scanOptions.setOrientationLocked(false);
                    scanOptions.setCaptureActivity(CaptureActiv.class);

                    barlauncher.launch(scanOptions);

                } else {
                    ActivityCompat.requestPermissions(MainActivity.this,
                            new String[]{Manifest.permission.CAMERA}, 100);
                }
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Разрешение на камеру получено", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Разрешение на камеру необходимо для сканирования QR-кодов",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}