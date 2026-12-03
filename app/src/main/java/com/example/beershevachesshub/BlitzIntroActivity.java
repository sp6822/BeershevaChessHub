package com.example.beershevachesshub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class BlitzIntroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blitz_intro);

        Button btnStartBlitz = findViewById(R.id.btnStartBlitz);
        btnStartBlitz.setOnClickListener(v -> {
            Intent intent = new Intent(BlitzIntroActivity.this, BlitzChallengeActivity.class);
            startActivity(intent);
        });
    }
}