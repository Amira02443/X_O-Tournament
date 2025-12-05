package com.fss.xotournament;

import java.io.Serializable;


/**
 * Classe pour stocker les données du tournoi
 * Implémente Serializable pour la sauvegarde dans un fichier interne
 */
public class TournamentData implements Serializable {
    private static final long serialVersionUID = 1L;

    private int scoreX;
    private int scoreO;
    private int drawCount;
    private int totalGames;
    private String winner;
    private long timestamp;

    public TournamentData() {
        this.timestamp = System.currentTimeMillis();
    }

    public TournamentData(int scoreX, int scoreO, int drawCount, int totalGames, String winner) {
        this.scoreX = scoreX;
        this.scoreO = scoreO;
        this.drawCount = drawCount;
        this.totalGames = totalGames;
        this.winner = winner;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters
    public int getScoreX() {
        return scoreX;
    }

    public int getScoreO() {
        return scoreO;
    }

    public int getDrawCount() {
        return drawCount;
    }

    public int getTotalGames() {
        return totalGames;
    }

    public String getWinner() {
        return winner;
    }

    public long getTimestamp() {
        return timestamp;
    }

    // Setters
    public void setScoreX(int scoreX) {
        this.scoreX = scoreX;
    }

    public void setScoreO(int scoreO) {
        this.scoreO = scoreO;
    }

    public void setDrawCount(int drawCount) {
        this.drawCount = drawCount;
    }

    public void setTotalGames(int totalGames) {
        this.totalGames = totalGames;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "TournamentData{" +
                "scoreX=" + scoreX +
                ", scoreO=" + scoreO +
                ", drawCount=" + drawCount +
                ", totalGames=" + totalGames +
                ", winner='" + winner + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}