package com.example.sodokugame;

import com.example.sodokugame.models.Board;
import com.example.sodokugame.models.UserBoard;
import com.example.sodokugame.view.SudokuView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);

        Board master = new Board();
        if (master.generate()) {
            // 1. Print the entire board (hidden from the user)
            master.printBoard();
            System.out.println();

            // 2. Generate the board game based from master board
            UserBoard userGame = new UserBoard(master);
            userGame.printUserBoard();

        } else {
            System.out.println("Error al generar el tablero maestro.");
        }

    }

    @Override
    public void start(Stage primaryStage) {
        new SudokuView(primaryStage);
    }
}
