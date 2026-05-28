package com.example.sodokugame.models;

import java.util.Map;

public interface IBoard {

    boolean generate();
    Map<Integer, Cell> getBoardMap();

}
