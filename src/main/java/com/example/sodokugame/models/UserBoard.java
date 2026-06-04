package com.example.sodokugame.models;

import java.util.*;

public class UserBoard implements IUserBoard {

    private final Board masterBoard;

    private final Map<Integer, Cell> playBoard = new HashMap<>();

    public UserBoard(Board masterBoard) {
        this.masterBoard = masterBoard;
        // 1. Initialize the user board empty in the game
        for (int i = 0; i < 36; i++) {
            playBoard.put(i, new Cell(i));
        }

        // 2. Generate the hint numbers based in the master board
        generateClues(masterBoard);
    }

    private void generateClues(Board masterBoard) {
        for (int i = 0; i < 36; i++) {
            playBoard.get(i).setValue(0);
            playBoard.get(i).setLocked(false);
        }

        // 2. Crear el mapa para agrupar los IDs por bloque
        Map<Integer, List<Integer>> blocksMap = new HashMap<>();
        for (int b = 0; b < 6; b++) {
            blocksMap.put(b, new ArrayList<>());
        }

        // Clasificar cada ID (0-35) en su bloque correspondiente
        for (int i = 0; i < 36; i++) {
            int blockId = playBoard.get(i).getBlock();
            blocksMap.get(blockId).add(i);
        }

        // 3. Asignar exactamente 2 pistas por bloque
        for (int b = 0; b < 6; b++) {
            List<Integer> cellIdsInBlock = blocksMap.get(b);

            // Mezclamos los IDs de ESTE bloque de forma independiente
            Collections.shuffle(cellIdsInBlock);

            // Tomamos estrictamente los primeros 2 elementos de la lista desordenada
            for (int i = 0; i < 2; i++) {
                int clueCellId = cellIdsInBlock.get(i);

                // Obtenemos el valor correcto del tablero maestro
                int correctValue = masterBoard.getBoardMap().get(clueCellId).getValue();

                // Lo aplicamos a nuestra celda de juego
                Cell userCell = playBoard.get(clueCellId);
                userCell.setValue(correctValue);
                userCell.setLocked(true);
            }
        }
    }


    public boolean isCorrectEntry(int cellId, int value) {
        int correctValue = masterBoard.getBoardMap().get(cellId).getValue();
        return value == correctValue;
    }


    public boolean isSolved() {
        for (int i = 0; i < 36; i++) {
            int userVal = playBoard.get(i).getValue();
            int correctVal = masterBoard.getBoardMap().get(i).getValue();

            if (userVal != correctVal) return false;
        }
        return true;
    }

    public boolean setUserValue(int cellId, int value) {
        Cell cell = playBoard.get(cellId);

        if (cell.isLocked()) return false;

        if (value < 0 || value > 6) return false;

        cell.setValue(value);
        return true;
    }

    public boolean playMove(int cellId, int value) {
        Cell cell = playBoard.get(cellId);

        if (cell.isLocked()) return false;

        cell.setValue(value);

        return isCorrectEntry(cellId, value);
    }

    public Map<Integer, Cell> getPlayBoardMap() {
        return playBoard;
    }

}
