package com.example.xotournament;

import java.io.Serializable;

public class Tournament implements Serializable {

    private int scoreX;
    private int scoreO;
    private int draws;
    private int totalGames;
    private int currentGame;

    public Tournament(int totalGames) {
        this.totalGames = totalGames;
        this.currentGame = 1;
        this.scoreX = 0;
        this.scoreO = 0;
        this.draws = 0;
    }

    public void updateScore(String winner) {
        if (winner.equals("X")) scoreX++;
        else if (winner.equals("O")) scoreO++;
        else if (winner.equals("Draw")) draws++;
        currentGame++;
    }

    public int getScoreX() { return scoreX; }
    public int getScoreO() { return scoreO; }
    public int getDraws() { return draws; }
    public int getTotalGames() { return totalGames; }
    public int getCurrentGame() { return currentGame; }

    public String getWinner() {
        if (scoreX > scoreO) return "X";
        else if (scoreO > scoreX) return "O";
        else return "Egalité";
    }
}

