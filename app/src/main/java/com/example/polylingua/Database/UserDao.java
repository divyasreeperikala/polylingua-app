package com.example.polylingua.database;

import androidx.room.*;
import com.example.polylingua.model.User;

@Dao
public interface UserDao {

    @Insert
    void insert(User user);

    @Query("SELECT * FROM User WHERE username = :u LIMIT 1")
    User checkUser(String u);

    @Query("SELECT * FROM User WHERE username = :u AND password = :p LIMIT 1")
    User login(String u, String p);
}