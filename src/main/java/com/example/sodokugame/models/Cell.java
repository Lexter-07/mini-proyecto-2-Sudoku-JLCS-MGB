package com.example.sodokugame.models;

import java.util.*;

public class Cell {

    private final int id;
    private final int row;
    private final int column;
    private final int block;
    private boolean isLocked;
    private int value;

    public Cell(int id) {
        this.id = id;
        this.row = id / 6;
        this.column = id % 6;
        // Bloques de 2 filas x 3 columnas
        this.block = ((this.row / 2) * 2) + (this.column / 3);
        this.value = 0;
        this.isLocked = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public int getRow() { return row; }
    public int getColumn() { return column; }
    public int getBlock() { return block; }
    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }

    public boolean isLocked() { return isLocked; }
    public void setLocked(boolean locked) { isLocked = locked; }

}
