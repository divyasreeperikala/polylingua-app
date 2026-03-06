package com.example.polylingua.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Progress {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public int xp;

    public int lessonIndex;

    public String language;

    public String level;
}