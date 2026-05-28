package com.example.sodokugame.models;

import java.util.*;

public class UserBoard {

    private final Map<Integer, Cell> playBoard = new HashMap<>();

    public UserBoard(Board masterBoard) {
        // 1. Initialize the user board empty in the game
        for (int i = 0; i < 36; i++) {
            playBoard.put(i, new Cell(i));
        }

        // 2. Generate the hint numbers based in the master board
        generateClues(masterBoard);
    }

    private void generateClues(Board masterBoard) {
        // Create a list for to group the cells IDs to his block number
        // List of IDs that belong to that block
        Map<Integer, List<Integer>> blocksMap = new HashMap<>();
        for (int b = 0; b < 6; b++) {
            blocksMap.put(b, new ArrayList<>());
        }

        // Sort each cell ID (0-35) into its corresponding block
        for (int i = 0; i < 36; i++) {
            int blockId = playBoard.get(i).getBlock();
            blocksMap.get(blockId).add(i);
        }

        // 2 cells for to be hints
        Random random = new Random();
        for (int b = 0; b < 6; b++) {
            List<Integer> cellIdsInBlock = blocksMap.get(b);

            Collections.shuffle(cellIdsInBlock);

            // take the first two Ids
            for (int i = 0; i < 2; i++) {
                int clueCellId = cellIdsInBlock.get(i);

                int correctValue = masterBoard.getBoardMap().get(clueCellId).getValue();

                Cell userCell = playBoard.get(clueCellId);
                userCell.setValue(correctValue);
                userCell.setFixed(true);
            }
        }
    }


    public void printUserBoard() {
        System.out.println("--- TABLERO DEL USUARIO (CON PISTAS) ---");
        for (int i = 0; i < 36; i++) {
            int val = playBoard.get(i).getValue();
            if (val == 0) {
                System.out.print(". ");
            } else {
                System.out.print(val + " ");
            }
            if ((i + 1) % 6 == 0) System.out.println();
        }
    }

    public Map<Integer, Cell> getPlayBoardMap() {
        return playBoard;
    }

}
