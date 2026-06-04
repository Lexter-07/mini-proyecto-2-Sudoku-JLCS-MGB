package com.example.sodokugame.models;

import java.util.Map;

public interface IUserBoard {

    boolean isCorrectEntry(int cellId, int value);
    boolean isSolved();
    boolean setUserValue(int cellId, int value);
    boolean playMove(int cellId, int value);
    Map<Integer, Cell> getPlayBoardMap();

}
