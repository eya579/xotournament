package com.example.xotournament;

public class Board {

    private String[] cells;
    private final int SIZE = 9;

    public Board() {
        cells = new String[SIZE];
        resetBoard();
    }

    public void resetBoard() {
        for (int i = 0; i < SIZE; i++) cells[i] = "";
    }

    public boolean setCell(int index, String symbol) {
        if (index < 0 || index >= SIZE || !cells[index].isEmpty()) return false;
        cells[index] = symbol;
        return true;
    }

    public String checkWinner() {
        int[][] winPositions = {
                {0,1,2},{3,4,5},{6,7,8},
                {0,3,6},{1,4,7},{2,5,8},
                {0,4,8},{2,4,6}
        };

        for (int[] pos : winPositions) {
            if (!cells[pos[0]].isEmpty() &&
                    cells[pos[0]].equals(cells[pos[1]]) &&
                    cells[pos[0]].equals(cells[pos[2]])) {
                return cells[pos[0]];
            }
        }

        for (String cell : cells) if (cell.isEmpty()) return null;
        return "Draw";
    }
}

