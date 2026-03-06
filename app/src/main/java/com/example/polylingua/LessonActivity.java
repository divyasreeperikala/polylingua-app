package com.example.polylingua.activities;

import androidx.room.Room;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.polylingua.database.AppDatabase;
import com.example.polylingua.model.Progress;
import com.example.polylingua.utils.StreakManager;
import com.example.polylingua.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.*;

public class LessonActivity extends AppCompatActivity {

    TextView questionText, xpText, heartsText, streakText;
    ProgressBar progressBar;

    ImageButton speakButton;
    Button option1, option2, option3, speakPracticeBtn;

    TextToSpeech tts;

    AppDatabase db;
    Progress progress;

    List<String[]> questions = new ArrayList<>();

    int index = 0;
    int xp = 0;
    int hearts = 3;

    String language;
    String jsonFile;
    String correctAnswer;

    static final int SPEECH_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        language = getIntent().getStringExtra("language");
        jsonFile = getIntent().getStringExtra("jsonFile");

        if (jsonFile == null) {
            Toast.makeText(this, "JSON file missing!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        questionText = findViewById(R.id.questionText);
        xpText = findViewById(R.id.xpText);
        heartsText = findViewById(R.id.heartsText);
        streakText = findViewById(R.id.streakText);
        progressBar = findViewById(R.id.progressBar);

        speakButton = findViewById(R.id.speakButton);
        speakPracticeBtn = findViewById(R.id.speakPracticeBtn);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);

        db = Room.databaseBuilder(
                        getApplicationContext(),
                        AppDatabase.class,
                        "polylingua_db"
                ).fallbackToDestructiveMigration()
                .allowMainThreadQueries()
                .build();

        progress = db.progressDao().getProgress();

        if (progress != null) {
            xp = progress.xp;
            index = progress.lessonIndex;
        }

        int streak = StreakManager.getStreak(this);
        streakText.setText("🔥 " + streak);

        setupTTS();
        loadQuestions();

        if (questions.isEmpty()) {
            Toast.makeText(this, "No data loaded!", Toast.LENGTH_LONG).show();
            return;
        }

        progressBar.setMax(questions.size());

        loadQuestion();

        speakButton.setOnClickListener(v -> {
            if (tts != null && correctAnswer != null) {
                tts.speak(correctAnswer, TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });

        speakPracticeBtn.setOnClickListener(v -> startVoiceRecognition());

        option1.setOnClickListener(v -> checkAnswer(option1.getText().toString()));
        option2.setOnClickListener(v -> checkAnswer(option2.getText().toString()));
        option3.setOnClickListener(v -> checkAnswer(option3.getText().toString()));
    }

    // VOICE RECOGNITION START
    private void startVoiceRecognition() {

        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);

        intent.putExtra(RecognizerIntent.EXTRA_PROMPT,
                "Say: " + correctAnswer);

        startActivityForResult(intent, SPEECH_REQUEST_CODE);
    }

    // VOICE RESULT
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == SPEECH_REQUEST_CODE && resultCode == Activity.RESULT_OK) {

            ArrayList<String> results =
                    data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);

            String spokenText = results.get(0);

            if (spokenText.equalsIgnoreCase(correctAnswer)) {

                Toast.makeText(this,
                        "✔ Correct Pronunciation!",
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(this,
                        "❌ You said: " + spokenText,
                        Toast.LENGTH_LONG).show();
            }
        }
    }

    // LOAD JSON QUESTIONS
    private void loadQuestions() {

        try {

            InputStream is = getAssets().open(jsonFile);

            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");

            JSONArray array = new JSONArray(json);

            List<String> allTranslations = new ArrayList<>();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                allTranslations.add(obj.getString("translation"));
            }

            Random random = new Random();

            for (int i = 0; i < array.length(); i++) {

                JSONObject obj = array.getJSONObject(i);

                String english = obj.getString("english");
                String correct = obj.getString("translation");

                List<String> options = new ArrayList<>();
                options.add(correct);

                while (options.size() < 3) {

                    String randomWord =
                            allTranslations.get(random.nextInt(allTranslations.size()));

                    if (!options.contains(randomWord)) {
                        options.add(randomWord);
                    }
                }

                Collections.shuffle(options);

                questions.add(new String[]{
                        english,
                        options.get(0),
                        options.get(1),
                        options.get(2),
                        correct
                });
            }

        } catch (Exception e) {

            e.printStackTrace();
            Toast.makeText(this, "Error loading file!", Toast.LENGTH_LONG).show();
        }
    }

    private void loadQuestion() {

        if (index >= questions.size()) {

            int streak = StreakManager.updateStreak(this);

            Toast.makeText(this,
                    "Lesson Finished 🔥 Streak: " + streak,
                    Toast.LENGTH_LONG).show();

            saveProgress();
            finish();
            return;
        }

        String[] q = questions.get(index);

        questionText.setText("Translate: " + q[0]);

        option1.setText(q[1]);
        option2.setText(q[2]);
        option3.setText(q[3]);

        correctAnswer = q[4];

        xpText.setText("XP: " + xp);
        heartsText.setText("❤️ " + hearts);

        progressBar.setProgress(index + 1);
    }

    private void checkAnswer(String answer) {

        if (answer.equals(correctAnswer)) {

            xp += 10;
            Toast.makeText(this, "Correct! +10 XP", Toast.LENGTH_SHORT).show();

        } else {

            hearts--;
            Toast.makeText(this, "Wrong!", Toast.LENGTH_SHORT).show();
        }

        if (hearts == 0) {

            Toast.makeText(this, "No hearts left!", Toast.LENGTH_LONG).show();
            saveProgress();
            finish();
            return;
        }

        index++;
        saveProgress();
        loadQuestion();
    }

    private void saveProgress() {

        if (progress == null) {

            progress = new Progress();
            progress.language = language;
            progress.level = jsonFile;
        }

        progress.xp = xp;
        progress.lessonIndex = index;

        if (progress.id == 0) {
            db.progressDao().insertProgress(progress);
        } else {
            db.progressDao().updateProgress(progress);
        }
    }

    private void setupTTS() {

        tts = new TextToSpeech(this, status -> {

            if (status == TextToSpeech.SUCCESS) {

                tts.setLanguage(Locale.ENGLISH);
            }
        });
    }

    @Override
    protected void onDestroy() {

        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }

        super.onDestroy();
    }
}