package com.example.beershevachesshub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class BlitzChallengeActivity extends AppCompatActivity {

    private static final long CHALLENGE_DURATION_MS = 2 * 60 * 1000L;
    private static final String PREFS_NAME = "blitz_stats_prefs";

    private TextView tvTimer, tvFeedback, tvCurrentPoints;
    private TextView tvSolvedToday, tvBestRecord, tvPointsToday, tvTotalPoints;
    private ImageView ivPuzzleBoard;
    private GridLayout gridOptions;
    private LinearLayout layoutSummary;
    private Button[] optionButtons = new Button[4];
    private Button btnPlayAgain, btnHome;

    private List<BlitzPuzzle> allPuzzles;
    private BlitzPuzzle currentPuzzle;
    private Random random = new Random();
    private CountDownTimer countDownTimer;

    private int currentStreak = 0;        // רצף חידות בסבב הנוכחי
    private int pointsInCurrentRun = 0;   // ניקוד שמתצטבר בסבב הנוכחי (מתחיל מ-0)
    private int totalPointsSaved = 0;     // נקודות מצטברות שנשמרו מכל הפעמים הקודמות
    private boolean isFirstAttempt = true;
    private boolean isGameOver = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blitz_challenge);

        tvTimer = findViewById(R.id.tvTimer);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvCurrentPoints = findViewById(R.id.tvCurrentPoints);
        ivPuzzleBoard = findViewById(R.id.ivPuzzleBoard);
        gridOptions = findViewById(R.id.gridOptions);
        layoutSummary = findViewById(R.id.layoutSummary);
        tvSolvedToday = findViewById(R.id.tvSolvedToday);
        tvBestRecord = findViewById(R.id.tvBestRecord);
        tvPointsToday = findViewById(R.id.tvPointsToday);
        tvTotalPoints = findViewById(R.id.tvTotalPoints);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnHome = findViewById(R.id.btnHome);

        optionButtons[0] = findViewById(R.id.btnOption1);
        optionButtons[1] = findViewById(R.id.btnOption2);
        optionButtons[2] = findViewById(R.id.btnOption3);
        optionButtons[3] = findViewById(R.id.btnOption4);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        totalPointsSaved = prefs.getInt("total_points", 0);

        loadPuzzles();

        for (Button btn : optionButtons) {
            btn.setOnClickListener(v -> handleAnswer(((Button) v).getText().toString()));
        }

        btnPlayAgain.setOnClickListener(v -> startChallenge());

        btnHome.setOnClickListener(v -> {
            // החליפי את MainActivity.class לשם מסך הבית שלך אם הוא נקרא אחרת
            Intent intent = new Intent(BlitzChallengeActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        startChallenge();
    }

    private void loadPuzzles() {
        allPuzzles = new ArrayList<>();
        allPuzzles.add(new BlitzPuzzle(
                R.drawable.puzzle_1,
                Arrays.asList("Qh8#", "Qg7+", "Bc5", "Rg6"),
                "Qh8#",
                BlitzPuzzle.Difficulty.EASY
        ));
        allPuzzles.add(new BlitzPuzzle(
                R.drawable.puzzle_2,
                Arrays.asList("Nf7+", "Bxf7+", "Qxd8+", "Re1"),
                "Nf7+",
                BlitzPuzzle.Difficulty.MEDIUM
        ));
        allPuzzles.add(new BlitzPuzzle(
                R.drawable.puzzle_3,
                Arrays.asList("Rxe6+", "Qxh7+", "Bf6", "Nd5"),
                "Rxe6+",
                BlitzPuzzle.Difficulty.HARD
        ));
    }

    private void startChallenge() {
        isGameOver = false;
        currentStreak = 0;
        pointsInCurrentRun = 0;
        tvFeedback.setText("");
        layoutSummary.setVisibility(View.GONE);
        gridOptions.setVisibility(View.VISIBLE);
        updateRoundPointsLabel();

        showRandomPuzzle();

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        countDownTimer = new CountDownTimer(CHALLENGE_DURATION_MS, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                long totalSeconds = millisUntilFinished / 1000;
                long minutes = totalSeconds / 60;
                long seconds = totalSeconds % 60;
                tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds));
            }

            @Override
            public void onFinish() {
                tvTimer.setText("00:00");
                finishChallenge();
            }
        }.start();
    }

    private void showRandomPuzzle() {
        if (allPuzzles.isEmpty()) return;

        BlitzPuzzle nextPuzzle;
        if (allPuzzles.size() == 1) {
            nextPuzzle = allPuzzles.get(0);
        } else {
            do {
                nextPuzzle = allPuzzles.get(random.nextInt(allPuzzles.size()));
            } while (nextPuzzle == currentPuzzle);
        }

        currentPuzzle = nextPuzzle;
        isFirstAttempt = true;
        ivPuzzleBoard.setImageResource(currentPuzzle.getImageResId());

        List<String> opts = currentPuzzle.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            if (i < opts.size()) {
                optionButtons[i].setText(opts.get(i));
                optionButtons[i].setVisibility(View.VISIBLE);
            } else {
                optionButtons[i].setVisibility(View.GONE);
            }
        }
    }

    private void handleAnswer(String selectedMove) {
        if (isGameOver || currentPuzzle == null) return;

        if (selectedMove.equals(currentPuzzle.getCorrectMove())) {
            currentStreak++;
            if (isFirstAttempt) {
                int earned = currentPuzzle.getPoints();
                pointsInCurrentRun += earned;
                updateRoundPointsLabel();
                tvFeedback.setText("מעולה! בניסיון הראשון +" + earned + " נקודות");
            } else {
                tvFeedback.setText("נכון! עוברים לחידה הבאה (ללא ניקוד)");
            }
            showRandomPuzzle();
        } else {
            isFirstAttempt = false;
            tvFeedback.setText("נסה שוב");
        }
    }

    private void updateRoundPointsLabel() {
        tvCurrentPoints.setText("נקודות בסבב: " + pointsInCurrentRun);
    }

    private void finishChallenge() {
        isGameOver = true;
        gridOptions.setVisibility(View.GONE);
        layoutSummary.setVisibility(View.VISIBLE);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int bestStreak = prefs.getInt("best_streak", 0);
        if (currentStreak > bestStreak) {
            bestStreak = currentStreak;
        }

        int newTotalPoints = totalPointsSaved + pointsInCurrentRun;
        totalPointsSaved = newTotalPoints;

        prefs.edit()
                .putInt("best_streak", bestStreak)
                .putInt("total_points", newTotalPoints)
                .apply();

        tvSolvedToday.setText("רצף חידות נוכחי: " + currentStreak);
        tvBestRecord.setText("שיא רצף חידות: " + bestStreak);
        tvPointsToday.setText("נקודות שנצברו בסבב: " + pointsInCurrentRun);
        tvTotalPoints.setText("נקודות מצטברות עד עכשיו: " + newTotalPoints);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}