package com.example.lr2;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private TextView TextView4;
    private TextView TextView5;
    private String  currentOperator;
    private EditText editTextNumberSigned,editTextNumberSigned2;
    private double operand1 = 0;
    private double operand2 = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        );

        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);

        String currentOperator = "";

        TextView4=findViewById(R.id.textView4);
        editTextNumberSigned=findViewById(R.id.editTextNumberSigned);
        editTextNumberSigned2=findViewById(R.id.editTextNumberSigned2);
        TextView5=findViewById(R.id.textView5);
        double number=0.0;
        Button plus=findViewById(R.id.plus);
        Button minus=findViewById(R.id.minus);
        Button division=findViewById(R.id.division);
        Button multiply=findViewById(R.id.multiply);
        Button delete=findViewById(R.id.delete);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextNumberSigned.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(editTextNumberSigned, InputMethodManager.SHOW_IMPLICIT);
            }
        });
        editTextNumberSigned2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(editTextNumberSigned, InputMethodManager.SHOW_IMPLICIT);
            }
        });
        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView4.setText("+");
                try {
                    operand1 = Double.parseDouble(editTextNumberSigned.getText().toString());
                    operand2 = Double.parseDouble(editTextNumberSigned2.getText().toString());
                    double result=operand1+operand2;
                    TextView5.setText(String.format("%.2f", result));
            }catch (NumberFormatException e){
                Toast.makeText(MainActivity.this, "Введите корректные числа!", Toast.LENGTH_SHORT).show();
            }
            }
        });
        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView4.setText("-");
                try {
                    operand1 = Double.parseDouble(editTextNumberSigned.getText().toString());
                    operand2 = Double.parseDouble(editTextNumberSigned2.getText().toString());
                    double result = operand1 - operand2;
                    TextView5.setText(String.format("%.2f", result));
                }catch (NumberFormatException e){
                    Toast.makeText(MainActivity.this, "Введите корректные числа!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        division.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView4.setText("/");

                    try{
                operand1 = Double.parseDouble(editTextNumberSigned.getText().toString());
                operand2 = Double.parseDouble(editTextNumberSigned2.getText().toString());
                if (operand2 == 0) {
                    Toast.makeText(MainActivity.this, "Деление на ноль нельзя!", Toast.LENGTH_SHORT).show();
                } else {
                    double result = operand1 / operand2;
                    TextView5.setText(String.format("%.2f", result));
                }
            }catch (NumberFormatException e){
                        Toast.makeText(MainActivity.this, "Введите корректные числа!", Toast.LENGTH_SHORT).show();
                    }
            }
        });
        multiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    operand1 = Double.parseDouble(editTextNumberSigned.getText().toString());
                    operand2 = Double.parseDouble(editTextNumberSigned2.getText().toString());
                    double result = operand1 * operand2;
                    TextView5.setText(String.format("%.2f", result));


                }catch (NumberFormatException e){
                    Toast.makeText(MainActivity.this, "Введите корректные числа!", Toast.LENGTH_SHORT).show();
                }

            }
        });
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextNumberSigned.setText("");
                editTextNumberSigned2.setText("");
                TextView5.setText("0");

            }
        });
    }
}