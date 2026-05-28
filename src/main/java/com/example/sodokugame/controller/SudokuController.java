package com.example.sodokugame.controller;

import com.example.sodokugame.models.Cell;
import com.example.sodokugame.models.Board;
import com.example.sodokugame.models.UserBoard;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class SudokuController implements Initializable{

    @FXML
    private GridPane sudokuGrid;

    private UserBoard userBoard;
    private Board masterBoard;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        this.masterBoard = new Board();
        this.masterBoard.generate(); // Generate the entire board

        this.userBoard = new UserBoard(this.masterBoard); // Generate the hints

        startGame();
    }

    private void startGame(){
        sudokuGrid.getChildren().clear();

        for (int i=0; i<36; i++){
            Cell cell = userBoard.getPlayBoardMap().get(i);

            int rowP = cell.getRow();
            int columnP = cell.getColumn();

            TextField txt = new TextField();
            txt.setPrefHeight(34);
            txt.setStyle("-fx-alignment: center; -fx-font-size: 16px;");

            if(cell.isFixed()){
                txt.setText(String.valueOf(cell.getValue()));
                txt.setEditable(false);
            } else {
                txt.setText("");
                txt.getProperties().put("cellID", cell.getId());

            }

            sudokuGrid.add(txt, rowP, columnP);
        }
    }




    @FXML
    void onHandleRestart(ActionEvent event) {
        startGame();
    }

}
