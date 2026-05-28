package com.example.sodokugame.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SudokuView implements IView {
    private Stage primaryStage;

    public SudokuView(Stage primaryStage){
        this.primaryStage = primaryStage;
        showWindow();
    }



    @Override
    public void showWindow() {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/sodokugame/sudoku-view.fxml")
        );

        Parent root = null;
        try{
            root = loader.load();
        }catch (IOException e){
            e.printStackTrace();
        }

        primaryStage.setTitle("Sudoku");
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();

    }



    @Override
    public void deleteView() {

    }
}
