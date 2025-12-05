package com.fss.xotournament;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AppCompatActivity;


public class HomeActivity extends AppCompatActivity {

    private RadioGroup symbolRadioGroup;
    private RadioButton radioX, radioO;
    private Spinner gamesSpinner;
    private Button btnPlay, btnRules, btnScores;

    private String selectedSymbol = "X";
    private int selectedGames = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initializeViews();
        setupSpinner();
        setupListeners();
        startButtonAnimations();
    }

    private void initializeViews() {
        symbolRadioGroup = findViewById(R.id.symbolRadioGroup);
        radioX = findViewById(R.id.radioX);
        radioO = findViewById(R.id.radioO);
        gamesSpinner = findViewById(R.id.gamesSpinner);
        btnPlay = findViewById(R.id.btnPlay);
        btnRules = findViewById(R.id.btnRules);
        btnScores = findViewById(R.id.btnScores);

        // X est sélectionné par défaut
        radioX.setChecked(true);
    }

    private void setupSpinner() {
        // Créer un adapter pour le spinner avec les options 5, 10, 15
        Integer[] gamesOptions = {5, 10, 15};
        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                gamesOptions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        gamesSpinner.setAdapter(adapter);
        gamesSpinner.setSelection(0); // 5 parties par défaut
    }

    private void setupListeners() {
        // Listener pour la sélection du symbole
        symbolRadioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioX) {
                selectedSymbol = "X";
            } else if (checkedId == R.id.radioO) {
                selectedSymbol = "O";
            }
        });

        // Bouton Jouer
        btnPlay.setOnClickListener(v -> {
            selectedGames = (Integer) gamesSpinner.getSelectedItem();
            Intent intent = new Intent(HomeActivity.this, GameActivity.class);
            intent.putExtra("PLAYER_SYMBOL", selectedSymbol);
            intent.putExtra("TOTAL_GAMES", selectedGames);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        // Bouton Principe du jeu
        btnRules.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, RulesActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        // Bouton Scores
        btnScores.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ScoresActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void startButtonAnimations() {
        // Animation de pulsation pour les boutons
        Animation pulse = AnimationUtils.loadAnimation(this, R.anim.pulse);
        btnPlay.startAnimation(pulse);

        // Animation décalée pour les autres boutons
        btnRules.postDelayed(() -> {
            Animation pulse2 = AnimationUtils.loadAnimation(this, R.anim.pulse);
            btnRules.startAnimation(pulse2);
        }, 200);

        btnScores.postDelayed(() -> {
            Animation pulse3 = AnimationUtils.loadAnimation(this, R.anim.pulse);
            btnScores.startAnimation(pulse3);
        }, 400);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Redémarrer les animations quand on revient à l'écran
        startButtonAnimations();
    }
}