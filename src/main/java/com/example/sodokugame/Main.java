package com.example.sodokugame;

import com.example.sodokugame.models.Board;
import com.example.sodokugame.models.UserBoard;
import com.example.sodokugame.view.SudokuView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        SudokuView sudokuView = new SudokuView(primaryStage);
        sudokuView.showMenu();
    }
}
