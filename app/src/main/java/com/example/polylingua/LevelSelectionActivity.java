package com.example.polylingua.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.polylingua.R;

public class LevelSelectionActivity extends AppCompatActivity {

    Button btnNew;
    Button btnBeginner;
    Button btnIntermediate;
    Button btnPro;

    String language;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_selection);

        language = getIntent().getStringExtra("language");

        if (language == null) {
            finish();
            return;
        }

        TextView title = findViewById(R.id.titleText);
        title.setText("How much " + language + " do you know?");

        btnNew = findViewById(R.id.btnNew);
        btnBeginner = findViewById(R.id.btnBeginner);
        btnIntermediate = findViewById(R.id.btnIntermediate);
        btnPro = findViewById(R.id.btnPro);

        String base = language.toLowerCase();

        btnNew.setOnClickListener(v -> openLesson(base + ".json"));
        btnBeginner.setOnClickListener(v -> openLesson(base + "_beginner.json"));
        btnIntermediate.setOnClickListener(v -> openLesson(base + "_intermediate.json"));
        btnPro.setOnClickListener(v -> openLesson(base + "_pro.json"));
    }

    private void openLesson(String fileName) {
        Intent intent = new Intent(this, LessonActivity.class);
        intent.putExtra("jsonFile", fileName);
        intent.putExtra("language", language);
        startActivity(intent);
    }
}