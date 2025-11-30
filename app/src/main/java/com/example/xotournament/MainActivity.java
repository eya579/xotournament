package com.example.xotournament;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroupSymbol;
    private RadioButton radioX, radioO;
    private Spinner spinnerNumGames;
    private Button btnPlay, btnRules, btnShowScores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupSymbol = findViewById(R.id.radioGroupSymbol);
        radioX = findViewById(R.id.radioX);
        radioO = findViewById(R.id.radioO);
        spinnerNumGames = findViewById(R.id.spinnerNumGames);
        btnPlay = findViewById(R.id.btnPlay);
        btnRules = findViewById(R.id.btnRules);
        btnShowScores = findViewById(R.id.btnShowScores);

        // Spinner 5, 10, 15
        Integer[] numGames = {5, 10, 15};
        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, numGames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNumGames.setAdapter(adapter);

        // Bouton Jouer
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String playerSymbol = radioX.isChecked() ? "X" : "O";
                int numParties = (int) spinnerNumGames.getSelectedItem();

                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                intent.putExtra("playerSymbol", playerSymbol);
                intent.putExtra("numGames", numParties);
                startActivity(intent);
            }
        });

        // Bouton Principe du jeu
        btnRules.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rules = "Le jeu X-O se joue sur une grille 3x3.\n" +
                        "Chaque joueur place son symbole à tour de rôle.\n" +
                        "La partie se termine quand un joueur aligne 3 symboles ou toutes les cases sont remplies.";
                Toast.makeText(MainActivity.this, rules, Toast.LENGTH_LONG).show();
            }
        });

        // Bouton Afficher scores sauvegardés
        btnShowScores.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Tournament tournament = TournamentSaver.loadTournament(MainActivity.this);
                if (tournament == null) {
                    Toast.makeText(MainActivity.this, "Aucun tournoi sauvegardé", Toast.LENGTH_SHORT).show();
                } else {
                    String result = "Vainqueur: " + tournament.getWinner() +
                            "\nScore X: " + tournament.getScoreX() +
                            "\nScore O: " + tournament.getScoreO() +
                            "\nParties nulles: " + tournament.getDraws();
                    Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
