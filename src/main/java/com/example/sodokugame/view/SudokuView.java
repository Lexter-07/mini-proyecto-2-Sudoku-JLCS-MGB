package com.example.sodokugame.view;

import com.example.sodokugame.controller.EndGameController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SudokuView implements IView {
    private static Stage primaryStage;

    public SudokuView(Stage primaryStage){
        this.primaryStage = primaryStage;
    }

    public void showMenu() {
        loadScene("/com/example/sodokugame/menu-view.fxml");
    }

    public static void showGame() {
        loadScene("/com/example/sodokugame/sudoku-view.fxml");
    }

    public static void showEndGame(boolean isWin, String time) {
        FXMLLoader loader = new FXMLLoader(
                SudokuView.class.getResource("/com/example/sodokugame/endGame-view.fxml")
        );

        try {
            Parent root = loader.load();

            EndGameController controller = loader.getController();
            controller.setData(isWin, time);

            Stage popup = new Stage();
            popup.setScene(new Scene(root));
            popup.setTitle("Resultado");

            popup.initOwner(primaryStage);
            popup.initModality(javafx.stage.Modality.APPLICATION_MODAL);

            popup.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void loadScene(String path) {
        try {
            Parent root = FXMLLoader.load(SudokuView.class.getResource(path));
            primaryStage.setScene(new Scene(root));
            primaryStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
