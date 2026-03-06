package com.example.polylingua.database;

import androidx.room.*;
import android.content.Context;

import com.example.polylingua.model.User;
import com.example.polylingua.model.Progress;

@Database(entities = {User.class, Progress.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract UserDao userDao();

    public abstract ProgressDao progressDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getDB(Context context){

        if(INSTANCE == null){
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "poly_db"
            ).allowMainThreadQueries().build();
        }

        return INSTANCE;
    }
}