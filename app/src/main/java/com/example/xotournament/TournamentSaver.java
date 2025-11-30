package com.example.xotournament;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TournamentSaver {

    private static final String FILE_NAME = "lastTournament.dat";

    public static void saveTournament(Context context, Tournament tournament) {
        try {
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(tournament);
            oos.close();
            fos.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static Tournament loadTournament(Context context) {
        Tournament tournament = null;
        try {
            FileInputStream fis = context.openFileInput(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            tournament = (Tournament) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) { e.printStackTrace(); }
        return tournament;
    }
}

