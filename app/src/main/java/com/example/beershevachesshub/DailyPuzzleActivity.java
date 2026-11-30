package com.example.beershevachesshub;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class DailyPuzzleActivity extends AppCompatActivity {

    private ImageButton btnBackHome;
    private ImageView ivPuzzleBoard;
    private TextView tvPuzzleQuestion, tvDifficultyBadge, tvFeedback;
    private Spinner spinnerPiece, spinnerFile, spinnerRank;
    private MaterialButton btnCheckAnswer, btnNextPuzzle;

    private final List<ChessPuzzle> allPuzzles = new ArrayList<>();
    private final Set<Integer> shownPuzzleIds = new HashSet<>();
    private final Random random = new Random();

    private ChessPuzzle currentPuzzle;
    private int currentStepIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_puzzle);

        initViews();
        setupSpinners();
        loadPuzzles();
        pickRandomPuzzle();
        setupListeners();
    }

    private void initViews() {
        btnBackHome = findViewById(R.id.btnBackHome);
        ivPuzzleBoard = findViewById(R.id.ivPuzzleBoard);
        tvPuzzleQuestion = findViewById(R.id.tvPuzzleQuestion);
        tvDifficultyBadge = findViewById(R.id.tvDifficultyBadge);
        tvFeedback = findViewById(R.id.tvFeedback);

        spinnerPiece = findViewById(R.id.spinnerPiece);
        spinnerFile = findViewById(R.id.spinnerFile);
        spinnerRank = findViewById(R.id.spinnerRank);

        btnCheckAnswer = findViewById(R.id.btnCheckAnswer);
        btnNextPuzzle = findViewById(R.id.btnNextPuzzle);
    }

    private void setupSpinners() {
        String[] pieces = {"רגלי", "פרש", "רץ", "צריח", "מלכה", "מלך"};
        String[] files = {"a", "b", "c", "d", "e", "f", "g", "h"};
        String[] ranks = {"1", "2", "3", "4", "5", "6", "7", "8"};

        ArrayAdapter<String> pieceAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, pieces);
        pieceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPiece.setAdapter(pieceAdapter);

        ArrayAdapter<String> fileAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, files);
        fileAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFile.setAdapter(fileAdapter);

        ArrayAdapter<String> rankAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, ranks);
        rankAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRank.setAdapter(rankAdapter);
    }

    private void loadPuzzles() {
        allPuzzles.clear();

        // חידה 1 (מהלך אחד) עם התמונה puzzle_1
        allPuzzles.add(new ChessPuzzle(
                1,
                R.drawable.puzzle_1,
                "לבן משחק — מט ב2 מהלכים?",
                "קל",
                Collections.singletonList("מלכה:h1")
        ));

        // דוגמה לחידה עם יותר ממהלך אחד (2 מהלכים):
        // כשתוסיפי תמונה נוספת (למשל puzzle_2) החליפי את ה-drawable
        allPuzzles.add(new ChessPuzzle(
                2,
                R.drawable.puzzle_1,
                "שחור משחק — מצא את סדרת המהלכים (2 מהלכים)",
                "קשה",
                Arrays.asList("צריח:z1", "מלכה:h1")
        ));
    }

    private void pickRandomPuzzle() {
        if (allPuzzles.isEmpty()) {
            Toast.makeText(this, "אין חידות זמינות במאגר", Toast.LENGTH_SHORT).show();
            return;
        }

        List<ChessPuzzle> availablePuzzles = new ArrayList<>();
        for (ChessPuzzle puzzle : allPuzzles) {
            if (!shownPuzzleIds.contains(puzzle.getId())) {
                availablePuzzles.add(puzzle);
            }
        }

        if (availablePuzzles.isEmpty()) {
            shownPuzzleIds.clear();
            availablePuzzles.addAll(allPuzzles);
            Toast.makeText(this, "סיימת את כל החידות! מתחילים סבב חדש", Toast.LENGTH_SHORT).show();
        }

        currentPuzzle = availablePuzzles.get(random.nextInt(availablePuzzles.size()));
        shownPuzzleIds.add(currentPuzzle.getId());
        currentStepIndex = 0;

        ivPuzzleBoard.setImageResource(currentPuzzle.getImageResId());
        tvPuzzleQuestion.setText(currentPuzzle.getQuestion());
        tvDifficultyBadge.setText(currentPuzzle.getDifficulty());

        tvFeedback.setText("");
        tvFeedback.setVisibility(View.GONE);
        btnCheckAnswer.setEnabled(true);
    }

    private void checkAnswer() {
        if (currentPuzzle == null) {
            return;
        }

        List<String> moves = currentPuzzle.getSolutionMoves();
        if (moves == null || moves.isEmpty() || currentStepIndex >= moves.size()) {
            return;
        }

        String selectedPiece = spinnerPiece.getSelectedItem().toString();
        String selectedFile = spinnerFile.getSelectedItem().toString();
        String selectedRank = spinnerRank.getSelectedItem().toString();
        String selectedSquare = selectedFile + selectedRank;

        String userMove = selectedPiece + ":" + selectedSquare.toLowerCase();
        String expectedMove = moves.get(currentStepIndex).trim();

        tvFeedback.setVisibility(View.VISIBLE);

        if (userMove.equalsIgnoreCase(expectedMove)) {
            currentStepIndex++;

            // אם יש עוד מהלכים בהמשך החידה
            if (currentStepIndex < moves.size()) {
                tvFeedback.setText("מהלך " + currentStepIndex + " מתוך " + moves.size()
                        + " נכון! בחר את המהלך הבא");
                tvFeedback.setTextColor(Color.parseColor("#1B5E20"));
                tvFeedback.setBackgroundColor(Color.parseColor("#E8F5E9"));
            } else {
                // הושלמו כל המהלכים של החידה
                tvFeedback.setText("כל הכבוד! פתרת את החידה בהצלחה");
                tvFeedback.setTextColor(Color.parseColor("#1B5E20"));
                tvFeedback.setBackgroundColor(Color.parseColor("#E8F5E9"));
                btnCheckAnswer.setEnabled(false);
            }
        } else {
            // במקרה של טעות — מאפסים את התקדמות המהלכים בחידה הנוכחית
            currentStepIndex = 0;
            tvFeedback.setText("תשובה לא נכונה — נסי שוב מההתחלה");
            tvFeedback.setTextColor(Color.parseColor("#B71C1C"));
            tvFeedback.setBackgroundColor(Color.parseColor("#FFEBEE"));
        }
    }

    private void setupListeners() {
        btnBackHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnCheckAnswer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });

        btnNextPuzzle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pickRandomPuzzle();
            }
        });
    }
}