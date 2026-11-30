package com.example.beershevachesshub;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        Button btnLoginWelcome = findViewById(R.id.btnLoginWelcome);
        Button btnRegisterWelcome = findViewById(R.id.btnRegisterWelcome);

        if (btnLoginWelcome != null) {
            btnLoginWelcome.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
                    startActivity(intent);
                }
            });
        }

        if (btnRegisterWelcome != null) {
            btnRegisterWelcome.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(WelcomeActivity.this, RegisterActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
}