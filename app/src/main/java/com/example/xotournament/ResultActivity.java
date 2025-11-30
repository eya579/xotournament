package com.example.xotournament;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    private TextView tvFinalScores, tvWinner;
    private Button btnSaveTournament, btnBackHome;
    private Tournament tournament;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvFinalScores = findViewById(R.id.tvFinalScores);
        tvWinner = findViewById(R.id.tvWinner);
        btnSaveTournament = findViewById(R.id.btnSaveTournament);
        btnBackHome = findViewById(R.id.btnBackHome);

        // Récupérer le tournoi passé depuis GameActivity
        tournament = (Tournament) getIntent().getSerializableExtra("tournament");

        tvFinalScores.setText("Score X: " + tournament.getScoreX() +
                " | Score O: " + tournament.getScoreO() +
                " | Parties nulles: " + tournament.getDraws());
        tvWinner.setText("Vainqueur: " + tournament.getWinner());

        // Sauvegarder le tournoi
        btnSaveTournament.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TournamentSaver.saveTournament(ResultActivity.this, tournament);
                finish(); // Retour à l'accueil après sauvegarde
            }
        });

        // Retour à l'accueil
        btnBackHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}


