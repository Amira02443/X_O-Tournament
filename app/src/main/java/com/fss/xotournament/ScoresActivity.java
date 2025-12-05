package com.fss.xotournament;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ScoresActivity extends AppCompatActivity {

    private TextView tvNoData, tvScoreX, tvScoreO, tvDraws, tvTotalGames, tvWinner;
    private Button btnBack;
    private FileManager fileManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scores);

        initializeViews();
        loadTournamentData();
    }

    private void initializeViews() {
        tvNoData = findViewById(R.id.tvNoData);
        tvScoreX = findViewById(R.id.tvSavedScoreX);
        tvScoreO = findViewById(R.id.tvSavedScoreO);
        tvDraws = findViewById(R.id.tvSavedDraws);
        tvTotalGames = findViewById(R.id.tvSavedTotalGames);
        tvWinner = findViewById(R.id.tvSavedWinner);
        btnBack = findViewById(R.id.btnBackFromScores);

        fileManager = new FileManager(this);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            });
        }
    }

    private void loadTournamentData() {
        TournamentData data = fileManager.loadTournament();

        // Trouver les layouts
        android.view.View layoutScores = findViewById(R.id.layoutScores);
        android.view.View layoutNoData = findViewById(R.id.layoutNoData);

        if (data != null) {
            // Afficher les données
            if (layoutScores != null) layoutScores.setVisibility(android.view.View.VISIBLE);
            if (layoutNoData != null) layoutNoData.setVisibility(android.view.View.GONE);

            if (tvScoreX != null) tvScoreX.setText(String.valueOf(data.getScoreX()));
            if (tvScoreO != null) tvScoreO.setText(String.valueOf(data.getScoreO()));
            if (tvDraws != null) tvDraws.setText(String.valueOf(data.getDrawCount()));
            if (tvTotalGames != null) tvTotalGames.setText("(" + data.getTotalGames() + " parties)");
            if (tvWinner != null) tvWinner.setText(data.getWinner());
        } else {
            // Aucune donnée sauvegardée
            if (layoutScores != null) layoutScores.setVisibility(android.view.View.GONE);
            if (layoutNoData != null) layoutNoData.setVisibility(android.view.View.VISIBLE);
        }
    }
}