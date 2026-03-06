package com.example.polylingua.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.polylingua.model.Progress;

@Dao
public interface ProgressDao {

    @Insert
    void insertProgress(Progress progress);

    @Update
    void updateProgress(Progress progress);

    @Query("SELECT * FROM Progress LIMIT 1")
    Progress getProgress();
}