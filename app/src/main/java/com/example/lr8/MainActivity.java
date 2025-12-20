package com.example.lr8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class MainActivity extends AppCompatActivity {

    private static OkHttpClient client;

    private EditText rusScore, mathScore, informScore, socialScore, chemistryScore;
    private EditText physicsScore, engScore, geoScore;
    private Button submitButton;
    private TextView resultsTitle, resultsText;

    static {
        client = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(10, TimeUnit.SECONDS)
                .build();
    }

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


        initViews();


        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    sendRequestToAPI();
                }
            }
        });
    }

    private void initViews() {
        rusScore = findViewById(R.id.rusScore);
        mathScore = findViewById(R.id.mathScore);
        informScore = findViewById(R.id.informScore);
        socialScore = findViewById(R.id.socialScore);
        chemistryScore = findViewById(R.id.chemistryScore);
        physicsScore = findViewById(R.id.physicsScore);
        engScore = findViewById(R.id.engScore);
        geoScore = findViewById(R.id.geoScore);

        submitButton = findViewById(R.id.submitButton);
        resultsTitle = findViewById(R.id.resultsTitle);
        resultsText = findViewById(R.id.resultsText);
    }

    private boolean validateInput() {

        if (rusScore.getText().toString().trim().isEmpty()) {
            showToast("Введите баллы по русскому языку");
            return false;
        }

        if (mathScore.getText().toString().trim().isEmpty()) {
            showToast("Введите баллы по математике");
            return false;
        }

        EditText[] allScoreFields = {
                rusScore, mathScore, informScore, socialScore,
                chemistryScore, physicsScore, engScore, geoScore
        };

        for (EditText field : allScoreFields) {
            String scoreStr = field.getText().toString().trim();
            if (!scoreStr.isEmpty()) {
                try {
                    int score = Integer.parseInt(scoreStr);
                    if (score < 0 || score > 100) {
                        showToast("Баллы должны быть в диапазоне 0-100");
                        return false;
                    }
                } catch (NumberFormatException e) {
                    showToast("Введите корректные числа");
                    return false;
                }
            }
        }

        return true;
    }

    private void sendRequestToAPI() {

        resultsTitle.setVisibility(View.VISIBLE);
        resultsText.setText("Отправка запроса...");


        JSONObject jsonBody = new JSONObject();
        try {

            jsonBody.put("math", getScoreValue(mathScore));
            jsonBody.put("inform", getScoreValue(informScore));
            jsonBody.put("social", getScoreValue(socialScore));
            jsonBody.put("rus", getScoreValue(rusScore));
            jsonBody.put("chemistry", getScoreValue(chemistryScore));
            jsonBody.put("physics", getScoreValue(physicsScore));
            jsonBody.put("eng", getScoreValue(engScore));
            jsonBody.put("geo", getScoreValue(geoScore));


            Request request = new Request.Builder()
                    .url("https://nti.urfu.ru/ege-calc/json")
                    .post(RequestBody.create(
                            jsonBody.toString(),
                            MediaType.parse("application/json; charset=utf-8")
                    ))
                    .addHeader("Accept", "application/json")
                    .addHeader("Content-Type", "application/json")
                    .build();


            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            handleNetworkError();
                        }
                    });
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    try (ResponseBody responseBody = response.body()) {
                        String responseData = responseBody != null ? responseBody.string() : "";

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (response.isSuccessful()) {
                                    processAPIResponse(responseData);
                                } else {
                                    handleHttpError(response.code(), responseData);
                                }
                            }
                        });
                    }
                }
            });

        } catch (Exception e) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    showToast("Ошибка формирования запроса: " + e.getMessage());
                }
            });
        }
    }

    private void processAPIResponse(String responseBody) {
        try {
            resultsTitle.setVisibility(View.VISIBLE);
            resultsTitle.setText("Подходящие направления:");

            StringBuilder results = new StringBuilder();

            if (responseBody.trim().startsWith("[")) {
                JSONArray directionsArray = new JSONArray(responseBody);
                for (int i = 0; i < directionsArray.length(); i++) {
                    JSONObject direction = directionsArray.getJSONObject(i);
                    String name = extractDirectionName(direction);
                    results.append("").append(name).append("\n");
                }
            }


            if (results.length() == 0) {
                resultsText.setText("К сожалению, по вашим баллам не найдено подходящих направлений.");
            } else {
                resultsText.setText(results.toString());
            }

        } catch (Exception e) {
            // В случае ошибки парсинга JSON выводим сообщение об ошибке
            resultsTitle.setVisibility(View.VISIBLE);
            resultsTitle.setText("Ошибка обработки ответа");
            resultsText.setText("Не удалось обработать ответ сервера. Попробуйте позже.");
            // Можно также записать ошибку в лог для отладки
            e.printStackTrace();
        }
    }


            private String extractDirectionName(JSONObject direction) throws JSONException {
        if (direction.has("specialty_name") && !direction.getString("specialty_name").isEmpty()) {
            return direction.getString("specialty_name");
        } else if (direction.has("name") && !direction.getString("name").isEmpty()) {
            return direction.getString("name");
        } else if (direction.has("title") && !direction.getString("title").isEmpty()) {
            return direction.getString("title");
        } else if (direction.has("slug") && !direction.getString("slug").isEmpty()) {
            String slug = direction.getString("slug");
            return slug;
        } else {
            return "Направление";
        }
    }

    private void handleNetworkError() {
        resultsTitle.setVisibility(View.VISIBLE);
        showToast("Ошибка сети. Проверьте подключение к интернету");
    }

    private void handleHttpError(int errorCode, String responseBody) {
        resultsTitle.setVisibility(View.VISIBLE);
        showToast("Ошибка сервера: " + errorCode);
    }

    private int getScoreValue(EditText editText) {
        String text = editText.getText().toString().trim();
        if (text.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}