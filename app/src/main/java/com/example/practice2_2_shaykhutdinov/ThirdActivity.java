package com.example.practice2_2_shaykhutdinov;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText dayInput, timeInput, commentInput;
    private Button okBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        dayInput = findViewById(R.id.dayInput);
        timeInput = findViewById(R.id.timeInput);
        commentInput = findViewById(R.id.commentInput);
        okBtn = findViewById(R.id.okBtn);

        String selectedSubject = getIntent().getStringExtra("selectedSubject");

        okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String day = dayInput.getText().toString();
                String time = timeInput.getText().toString();
                String comment = commentInput.getText().toString();

                if (day.isEmpty() || time.isEmpty()) {
                    android.widget.Toast.makeText(ThirdActivity.this, "Заполните день и время", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }

                String lessonInfo = "📚 " + selectedSubject + "\n📅 " + day + "\n⏰ " + time;
                if (!comment.isEmpty()) {
                    lessonInfo += "\n💬 " + comment;
                }

                Intent resultIntent = new Intent();
                resultIntent.putExtra("lessonInfo", lessonInfo);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}