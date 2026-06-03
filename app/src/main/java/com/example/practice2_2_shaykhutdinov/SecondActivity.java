package com.example.practice2_2_shaykhutdinov;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView lastNameDisplay, firstNameDisplay, subjectDisplay, lessonInfoDisplay;
    private Button enterInfoBtn, backToMainBtn;
    private String lastName, firstName;
    private String selectedSubject = "";

    // Регистрируем ActivityResultLauncher для получения результата от третьей Activity
    private ActivityResultLauncher<Intent> lessonResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String lessonInfo = data.getStringExtra("lessonInfo");
                            lessonInfoDisplay.setText(lessonInfo);
                            Toast.makeText(SecondActivity.this, "Время занятия успешно передано!", Toast.LENGTH_LONG).show();
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        lastNameDisplay = findViewById(R.id.lastNameDisplay);
        firstNameDisplay = findViewById(R.id.firstNameDisplay);
        subjectDisplay = findViewById(R.id.subjectDisplay);
        lessonInfoDisplay = findViewById(R.id.lessonInfoDisplay);
        enterInfoBtn = findViewById(R.id.enterInfoBtn);
        backToMainBtn = findViewById(R.id.backToMainBtn);

        // Получаем переданные данные
        lastName = getIntent().getStringExtra("lastName");
        firstName = getIntent().getStringExtra("firstName");

        lastNameDisplay.setText(lastName);
        firstNameDisplay.setText(firstName);

        // Обработчик для предмета
        subjectDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Простой выбор предмета через диалог
                String[] subjects = {"Математика", "Физика", "Программирование", "Английский язык", "Рисование"};
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(SecondActivity.this);
                builder.setTitle("Выберите дополнительный предмет");
                builder.setItems(subjects, new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        selectedSubject = subjects[which];
                        subjectDisplay.setText(selectedSubject);
                    }
                });
                builder.show();
            }
        });

        enterInfoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedSubject.isEmpty()) {
                    Toast.makeText(SecondActivity.this, "Сначала выберите предмет", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
                intent.putExtra("selectedSubject", selectedSubject);
                lessonResultLauncher.launch(intent);
            }
        });

        backToMainBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}