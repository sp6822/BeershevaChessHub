package com.example.beershevachesshub;

import java.util.List;

public class BlitzPuzzle {

    public enum Difficulty {
        EASY(60),
        MEDIUM(100),
        HARD(150);

        private final int points;

        Difficulty(int points) {
            this.points = points;
        }

        public int getPoints() {
            return points;
        }
    }

    private final int imageResId;
    private final List<String> options;
    private final String correctMove;
    private final Difficulty difficulty;

    public BlitzPuzzle(int imageResId, List<String> options, String correctMove, Difficulty difficulty) {
        this.imageResId = imageResId;
        this.options = options;
        this.correctMove = correctMove;
        this.difficulty = difficulty;
    }

    public int getImageResId() {
        return imageResId;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrectMove() {
        return correctMove;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getPoints() {
        return difficulty.getPoints();
    }
}