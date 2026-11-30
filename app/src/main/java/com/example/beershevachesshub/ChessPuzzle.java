package com.example.beershevachesshub;

import java.util.List;

public class ChessPuzzle {
    private int id;
    private int imageResId;
    private String question;
    private String difficulty;
    private List<String> solutionMoves;

    public ChessPuzzle(int id, int imageResId, String question, String difficulty,
                       List<String> solutionMoves) {
        this.id = id;
        this.imageResId = imageResId;
        this.question = question;
        this.difficulty = difficulty;
        this.solutionMoves = solutionMoves;
    }

    public int getId() {
        return id;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getQuestion() {
        return question;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public List<String> getSolutionMoves() {
        return solutionMoves;
    }
}