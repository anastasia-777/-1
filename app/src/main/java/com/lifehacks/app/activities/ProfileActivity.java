package com.lifehacks.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.lifehacks.app.R;
import com.lifehacks.app.database.DatabaseHelper;
import com.lifehacks.app.models.UserStats;
import com.lifehacks.app.utils.SessionManager;

public class ProfileActivity extends AppCompatActivity {
    private TextView tvUsername, tvLifehacksViewed, tvPopularCategory;
    private Button btnLogout;
    private SessionManager sessionManager;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.profile);
        }

        sessionManager = new SessionManager(this);
        db = new DatabaseHelper(this);

        tvUsername = findViewById(R.id.tvUsername);
        tvLifehacksViewed = findViewById(R.id.tvLifehacksViewed);
        tvPopularCategory = findViewById(R.id.tvPopularCategory);
        btnLogout = findViewById(R.id.btnLogout);

        loadUserData();

        btnLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void loadUserData() {
        String username = sessionManager.getUsername();
        int userId = sessionManager.getUserId();

        tvUsername.setText(username);

        UserStats stats = db.getUserStats(userId);
        tvLifehacksViewed.setText(String.valueOf(stats.getLifehacksViewed()));
        tvPopularCategory.setText(stats.getPopularCategory());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
