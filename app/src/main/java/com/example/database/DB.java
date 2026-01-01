package com.example.database;
import android.content.Context;

import androidx.room.*;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import kotlin.jvm.Synchronized;

@Database(entities = {User.class},version = 1)
public abstract class DB extends RoomDatabase {
    private static final int NUMBER_OF_THREADS = 2;
    public static final ExecutorService dataBaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);
    public abstract UserDao userDao();

    private static volatile DB INSTANCE;

    public static DB getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (DB.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(), DB.class, "myDB").build();
                }
            }
        }
        return INSTANCE;
    }



}
