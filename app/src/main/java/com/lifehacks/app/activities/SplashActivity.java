package com.lifehacks.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.lifehacks.app.R;
import com.lifehacks.app.database.DatabaseHelper;
import com.lifehacks.app.utils.SampleDataGenerator;
import com.lifehacks.app.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {
    private static final int SPLASH_DURATION = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Initialize database with sample data if needed
        DatabaseHelper db = new DatabaseHelper(this);
        if (db.getAllCategories().isEmpty()) {
            SampleDataGenerator.generateSampleData(db);
        }

        SessionManager sessionManager = new SessionManager(this);

        new Handler().postDelayed(() -> {
            Intent intent;
            if (sessionManager.isLoggedIn()) {
                intent = new Intent(SplashActivity.this, MainActivity.class);
            } else {
                intent = new Intent(SplashActivity.this, LoginActivity.class);
            }
            startActivity(intent);
            finish();
        }, SPLASH_DURATION);
    }
}
