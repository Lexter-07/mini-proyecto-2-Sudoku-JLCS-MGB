package com.example.sodokugame.models;

import java.util.*;

public class Board implements IBoard {

    private final Map<Integer, Cell> board = new HashMap<>();
    //private final Random random = new Random();

    public Board() {
        // Initialize the 36 cells
        for (int i = 0; i < 36; i++) {
            board.put(i, new Cell(i));
        }
    }


    private boolean isValidAssign(Cell currentCell, int num) {
        for (int i = 0; i < 36; i++) {
            Cell other = board.get(i);

            // Ignore actual cell
            if (other.getId() == currentCell.getId()) continue;

            // if the another cell has the assigned number...
            if (other.getValue() == num) {
                // ...and share row, column or block, so is not valid
                if (other.getRow() == currentCell.getRow() ||
                        other.getColumn() == currentCell.getColumn() ||
                        other.getBlock() == currentCell.getBlock()) {
                    return false;
                }
            }
        }
        return true;
    }


    // principal method to start the generation
    public boolean generate() {
        return fillCell(0);
    }


    //  Backtracking
    private boolean fillCell(int cellId) {
        if (cellId == 36) return true;

        Cell currentCell = board.get(cellId);
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        Collections.shuffle(numbers);

        for (int num : numbers) {
            if (isValidAssign(currentCell, num)) {
                currentCell.setValue(num);

                if (fillCell(cellId + 1)) {
                    return true;
                }

                currentCell.setValue(0); // Backtrack
            }
        }
        return false;
    }

    public Map<Integer, Cell> getBoardMap() {
        return board;
    }


    // Method to see results in console
    public void printBoard() {
        for (int i = 0; i < 36; i++) {
            System.out.print(board.get(i).getValue() + " ");
            if ((i + 1) % 6 == 0) System.out.println();
        }
    }


}
