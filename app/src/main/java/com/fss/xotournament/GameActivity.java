package com.fss.xotournament;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    private TextView tvGameNumber, tvCurrentPlayer, tvScoreX, tvScoreO, tvScoreDraws;
    private Button[] boardButtons = new Button[9];
    private Button btnSave, btnHome;

    private String playerSymbol;
    private int totalGames;
    private int currentGame = 1;
    private String currentPlayer = "X";

    private int scoreX = 0;
    private int scoreO = 0;
    private int scoreDraws = 0;

    private String[] board = new String[9];
    private boolean gameActive = true;
    private FileManager fileManager;

    // Patterns de victoire
    private final int[][] winPatterns = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Lignes
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Colonnes
            {0, 4, 8}, {2, 4, 6}             // Diagonales
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Récupérer les données de l'intent
        playerSymbol = getIntent().getStringExtra("PLAYER_SYMBOL");
        totalGames = getIntent().getIntExtra("TOTAL_GAMES", 5);

        fileManager = new FileManager(this);

        initializeViews();
        initializeBoard();
        updateGameInfo();
    }

    private void initializeViews() {
        tvGameNumber = findViewById(R.id.tvGameNumber);
        tvCurrentPlayer = findViewById(R.id.tvCurrentPlayer);
        tvScoreX = findViewById(R.id.tvScoreX);
        tvScoreO = findViewById(R.id.tvScoreO);
        tvScoreDraws = findViewById(R.id.tvScoreDraws);

        // Initialiser les boutons de la grille
        boardButtons[0] = findViewById(R.id.btn0);
        boardButtons[1] = findViewById(R.id.btn1);
        boardButtons[2] = findViewById(R.id.btn2);
        boardButtons[3] = findViewById(R.id.btn3);
        boardButtons[4] = findViewById(R.id.btn4);
        boardButtons[5] = findViewById(R.id.btn5);
        boardButtons[6] = findViewById(R.id.btn6);
        boardButtons[7] = findViewById(R.id.btn7);
        boardButtons[8] = findViewById(R.id.btn8);

        // Configurer les listeners pour chaque case
        for (int i = 0; i < 9; i++) {
            final int index = i;
            boardButtons[i].setOnClickListener(v -> onCellClicked(index));
        }
    }

    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            board[i] = "";
            boardButtons[i].setText("");
            boardButtons[i].setEnabled(true);
            boardButtons[i].setBackgroundResource(R.drawable.button_cell_empty);
        }
        gameActive = true;
        currentPlayer = "X";
    }

    private void updateGameInfo() {
        tvGameNumber.setText("Partie " + currentGame + " / " + totalGames);
        tvCurrentPlayer.setText("Tour du joueur: " + currentPlayer);
        tvScoreX.setText(String.valueOf(scoreX));
        tvScoreO.setText(String.valueOf(scoreO));
        tvScoreDraws.setText(String.valueOf(scoreDraws));
    }

    private void onCellClicked(int index) {
        if (!gameActive || !board[index].isEmpty()) {
            return;
        }

        // Placer le symbole
        board[index] = currentPlayer;
        boardButtons[index].setText(currentPlayer);

        // Animation et couleur
        Animation scale = AnimationUtils.loadAnimation(this, R.anim.scale_button);
        boardButtons[index].startAnimation(scale);

        if (currentPlayer.equals("X")) {
            boardButtons[index].setBackgroundResource(R.drawable.button_cell_x);
            boardButtons[index].setTextColor(Color.parseColor("#FF6600"));
        } else {
            boardButtons[index].setBackgroundResource(R.drawable.button_cell_o);
            boardButtons[index].setTextColor(Color.parseColor("#FF006E"));
        }

        // Vérifier la victoire
        if (checkWinner()) {
            gameActive = false;
            handleGameEnd(currentPlayer);
        } else if (isBoardFull()) {
            gameActive = false;
            handleGameEnd("DRAW");
        } else {
            // Changer de joueur
            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            updateGameInfo();
        }
    }

    private boolean checkWinner() {
        for (int[] pattern : winPatterns) {
            String pos1 = board[pattern[0]];
            String pos2 = board[pattern[1]];
            String pos3 = board[pattern[2]];

            if (!pos1.isEmpty() && pos1.equals(pos2) && pos2.equals(pos3)) {
                highlightWinningCells(pattern);
                return true;
            }
        }
        return false;
    }

    private void highlightWinningCells(int[] pattern) {
        for (int index : pattern) {
            boardButtons[index].setBackgroundResource(R.drawable.button_cell_winner);
            Animation blink = AnimationUtils.loadAnimation(this, R.anim.blink);
            boardButtons[index].startAnimation(blink);
        }
    }

    private boolean isBoardFull() {
        for (String cell : board) {
            if (cell.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private void handleGameEnd(String result) {
        String message;

        if (result.equals("DRAW")) {
            scoreDraws++;
            message = "Partie nulle!";
        } else {
            if (result.equals("X")) {
                scoreX++;
            } else {
                scoreO++;
            }
            message = "Joueur " + result + " gagne!";
        }

        updateGameInfo();
        tvCurrentPlayer.setText(message);

        // Attendre 2 secondes avant de passer à la partie suivante
        new Handler().postDelayed(() -> {
            if (currentGame < totalGames) {
                currentGame++;
                initializeBoard();
                updateGameInfo();
            } else {
                showTournamentResults();
            }
        }, 2000);
    }

    private void showTournamentResults() {
        String winner;
        if (scoreX > scoreO) {
            winner = "Victoire du joueur X!";
        } else if (scoreO > scoreX) {
            winner = "Victoire du joueur O!";
        } else {
            winner = "Égalité!";
        }

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_tournament_result, null);
        TextView tvResult = dialogView.findViewById(R.id.tvTournamentResult);
        TextView tvFinalScore = dialogView.findViewById(R.id.tvFinalScore);
        btnSave = dialogView.findViewById(R.id.btnSaveTournament);
        btnHome = dialogView.findViewById(R.id.btnReturnHome);

        tvResult.setText(winner);
        tvFinalScore.setText("Score final:\nX: " + scoreX + " - O: " + scoreO + " - Nulles: " + scoreDraws);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(false)
                .create();

        btnSave.setOnClickListener(v -> {
            saveTournament();
        });

        btnHome.setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        dialog.show();
    }

    private void saveTournament() {
        String winner;
        if (scoreX > scoreO) {
            winner = "Joueur X";
        } else if (scoreO > scoreX) {
            winner = "Joueur O";
        } else {
            winner = "Égalité";
        }

        TournamentData data = new TournamentData(scoreX, scoreO, scoreDraws, totalGames, winner);

        if (fileManager.saveTournament(data)) {
            Toast.makeText(this, "Tournoi sauvegardé avec succès!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_SHORT).show();
        }
    }
}