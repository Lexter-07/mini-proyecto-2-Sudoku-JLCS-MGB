package com.example.sodokugame.controller;

import com.example.sodokugame.view.SudokuView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class EndGameController {


    @FXML
    private Label endTimeLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Label titleLabel;

    @FXML
    private Button restartButton;


    public void setData(boolean isWin, String time) {

        if (isWin) {
            titleLabel.setText("FELICIDADES");
            messageLabel.setText("Completaste el sudoku");
            titleLabel.setStyle("-fx-text-fill: #4e29ab;");
        } else {
            titleLabel.setText("HAS PERDIDO");
            messageLabel.setText("Fallaste 3 veces");
            titleLabel.setStyle("-fx-text-fill: red;");
            restartButton.setText("Reintentar");
        }

        endTimeLabel.setText("Tiempo: " + time);
    }



    @FXML
    void onHandleRestart(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();

        SudokuView.showGame();
    }


    @FXML
    void onHandleExit(ActionEvent event) {
        System.exit(0);
    }

}
