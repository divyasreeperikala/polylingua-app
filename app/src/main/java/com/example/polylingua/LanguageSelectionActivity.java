package com.example.polylingua.activities;

import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.polylingua.R;
import com.example.polylingua.model.LanguageItem;

import java.util.ArrayList;
import java.util.List;

public class LanguageSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language_selection);

        RecyclerView recyclerView = findViewById(R.id.languageRecycler);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        List<LanguageItem> languages = new ArrayList<>();

        languages.add(new LanguageItem("Telugu", Color.parseColor("#FF6F61")));
        languages.add(new LanguageItem("Hindi", Color.parseColor("#6A5ACD")));
        languages.add(new LanguageItem("English", Color.parseColor("#20B2AA")));
        languages.add(new LanguageItem("Spanish", Color.parseColor("#FF8C00")));
        languages.add(new LanguageItem("French", Color.parseColor("#3CB371")));
        languages.add(new LanguageItem("German", Color.parseColor("#DC143C")));
        languages.add(new LanguageItem("Japanese", Color.parseColor("#8A2BE2")));
        languages.add(new LanguageItem("Korean", Color.parseColor("#FF1493")));
        languages.add(new LanguageItem("Chinese", Color.parseColor("#4682B4")));
        languages.add(new LanguageItem("Portuguese", Color.parseColor("#2E8B57")));
        languages.add(new LanguageItem("Russian", Color.parseColor("#B22222")));

        recyclerView.setAdapter(new LanguageAdapter(this, languages));
    }
}