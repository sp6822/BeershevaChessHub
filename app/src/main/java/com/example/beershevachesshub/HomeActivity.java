package com.example.beershevachesshub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class HomeActivity extends AppCompatActivity {

    private MaterialCardView cardQuickChallenge, cardTrainingCenter, cardLeaderboard,
            cardDailyPuzzle, cardTournaments, cardAiAssistant;
    private LinearLayout navSettings, navForum, navEvents, navHome;
    private ImageView ivProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();
        setupClickListeners();
    }

    private void initViews() {
        cardQuickChallenge = findViewById(R.id.cardQuickChallenge);
        cardTrainingCenter = findViewById(R.id.cardTrainingCenter);
        cardLeaderboard = findViewById(R.id.cardLeaderboard);
        cardDailyPuzzle = findViewById(R.id.cardDailyPuzzle);
        cardTournaments = findViewById(R.id.cardTournaments);
        cardAiAssistant = findViewById(R.id.cardAiAssistant);

        navSettings = findViewById(R.id.navSettings);
        navForum = findViewById(R.id.navForum);
        navEvents = findViewById(R.id.navEvents);
        navHome = findViewById(R.id.navHome);

        ivProfile = findViewById(R.id.ivProfile);
    }

    private void setupClickListeners() {
        // 1. אתגר מהיר
        cardQuickChallenge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לאתגר מהיר...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, QuickChallengeActivity.class));
            }
        });

        // 2. מרכז אימונים
        cardTrainingCenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר למרכז אימונים...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, TrainingCenterActivity.class));
            }
        });

        // 3. טבלת מובילים
        cardLeaderboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לטבלת מובילים...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, LeaderboardActivity.class));
            }
        });

        // 4. חידת היום
        cardDailyPuzzle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לחידת היום...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, DailyPuzzleActivity.class));
            }
        });

        // 5. ניהול טורנירים
        cardTournaments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לניהול טורנירים...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, TournamentsActivity.class));
            }
        });

        // 6. עוזר AI
        cardAiAssistant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לעוזר AI...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, AiAssistantActivity.class));
            }
        });

        // פרופיל משתמש (סרגל עליון)
        ivProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לפרופיל...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
            }
        });

        // סרגל ניווט תחתון
        navEvents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לאירועים...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, EventsActivity.class));
            }
        });

        navForum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר לפורום...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, ForumActivity.class));
            }
        });

        navSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(HomeActivity.this, "עובר להגדרות...", Toast.LENGTH_SHORT).show();
                // startActivity(new Intent(HomeActivity.this, SettingsActivity.class));
            }
        });
    }
}