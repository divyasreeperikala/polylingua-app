package com.example.polylingua.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.polylingua.R;
import com.example.polylingua.database.AppDatabase;
import com.example.polylingua.model.User;

public class RegisterActivity extends AppCompatActivity {

    EditText username, password;
    Button createBtn;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = AppDatabase.getDB(this);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        createBtn = findViewById(R.id.createBtn);

        createBtn.setOnClickListener(v -> {

            if(db.userDao().checkUser(username.getText().toString()) != null){
                Toast.makeText(this,"User already exists",Toast.LENGTH_SHORT).show();
            } else {
                db.userDao().insert(
                        new User(
                                username.getText().toString(),
                                password.getText().toString()
                        )
                );
                Toast.makeText(this,"Account Created",Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}