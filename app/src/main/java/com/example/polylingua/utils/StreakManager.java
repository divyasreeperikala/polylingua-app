package com.example.polylingua.utils;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StreakManager {

    private static final String PREF_NAME = "streak_pref";
    private static final String KEY_STREAK = "streak";
    private static final String KEY_LAST_DATE = "last_date";

    public static int updateStreak(Context context){

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        String lastDate = prefs.getString(KEY_LAST_DATE, "");
        int streak = prefs.getInt(KEY_STREAK, 0);

        String today = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());

        if(lastDate.equals("")){
            streak = 1;
        }
        else if(!lastDate.equals(today)){
            streak += 1;
        }

        prefs.edit()
                .putString(KEY_LAST_DATE, today)
                .putInt(KEY_STREAK, streak)
                .apply();

        return streak;
    }

    public static int getStreak(Context context){

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        return prefs.getInt(KEY_STREAK,0);
    }
}