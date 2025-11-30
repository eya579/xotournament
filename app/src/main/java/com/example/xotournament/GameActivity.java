package com.example.xotournament;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class GameActivity extends AppCompatActivity {

    private Button[] buttons = new Button[9];
    private TextView tvScores, tvGameNumber;
    private Board board;
    private Tournament tournament;
    private String playerSymbol, currentSymbol;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Récupérer les extras de MainActivity
        playerSymbol = getIntent().getStringExtra("playerSymbol");
        int numGames = getIntent().getIntExtra("numGames", 5);

        // Initialiser le tournoi et la grille
        tournament = new Tournament(numGames);
        board = new Board();
        currentSymbol = "X";

        // Initialiser les TextViews
        tvScores = findViewById(R.id.tvScores);
        tvGameNumber = findViewById(R.id.tvGameNumber);

        // Initialiser les boutons de la grille
        for (int i = 0; i < 9; i++) {
            String btnID = "btn" + i;
            int resID = getResources().getIdentifier(btnID, "id", getPackageName());
            buttons[i] = findViewById(resID);
            final int index = i;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onCellClicked(index);
                }
            });
        }

        updateUI();
    }

    private void onCellClicked(int index) {
        if (!board.setCell(index, currentSymbol)) return;

        String winner = board.checkWinner();
        if (winner != null) {
            // Mettre à jour les scores
            tournament.updateScore(winner);
            Toast.makeText(this, "Partie terminée ! Gagnant: " + winner, Toast.LENGTH_SHORT).show();

            // Réinitialiser la grille
            board.resetBoard();
            resetButtons();

            // Vérifier si toutes les parties sont terminées
            if (tournament.getCurrentGame() > tournament.getTotalGames()) {
                launchResultActivity();
                return;
            }
        }

        // Changer de symbole pour le prochain coup
        currentSymbol = currentSymbol.equals("X") ? "O" : "X";
        updateUI();
    }

    private void resetButtons() {
        for (Button b : buttons) {
            b.setText("");
        }
    }

    private void updateUI() {
        tvScores.setText("Score X: " + tournament.getScoreX() +
                " | Score O: " + tournament.getScoreO() +
                " | Parties nulles: " + tournament.getDraws());
        tvGameNumber.setText("Partie " + tournament.getCurrentGame() + " / " + tournament.getTotalGames());
    }

    private void launchResultActivity() {
        Intent intent = new Intent(GameActivity.this, ResultActivity.class);
        intent.putExtra("tournament", tournament);
        startActivity(intent);
        finish(); // Fermer GameActivity pour revenir à l'accueil depuis ResultActivity
    }
}



