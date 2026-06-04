package com.example.sodokugame.controller;

import com.example.sodokugame.models.Cell;
import com.example.sodokugame.models.Board;
import com.example.sodokugame.models.UserBoard;
import com.example.sodokugame.view.SudokuView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

import java.net.URL;
import java.util.*;

public class SudokuController implements Initializable{

    @FXML
    private GridPane sudokuGrid;

    @FXML
    private Label errorLabel;

    @FXML
    private Label timeLabel;

    private Timeline timeline;
    private int seconds = 0;

    private Board masterBoard;
    private UserBoard userBoard;
    private TextField selectedCell = null;

    private List<TextField> cells = new ArrayList<>();

    private int errorCount = 0;
    public String time;
    private boolean isGameFinished = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        createBoard();
    }

    private void createBoard(){
        masterBoard = new Board();
        masterBoard.generate();

        userBoard = new UserBoard(masterBoard); // Generate the hints

        startGame(userBoard);
        startTimer();
    }

    public void startGame(UserBoard userBoard) {

        sudokuGrid.getChildren().clear();
        errorLabel.setText(errorCount + " / 3");
        isGameFinished = false;

        for (int i = 0; i < 36; i++) {

            Cell cell = userBoard.getPlayBoardMap().get(i);

            int row = i / 6;
            int col = i % 6;

            TextField txt = new TextField();
            txt.setPrefHeight(41);
            txt.setStyle("-fx-alignment: center; -fx-font-size: 16px;");

            if (cell.isLocked()) {
                txt.setText(String.valueOf(cell.getValue()));
                txt.setStyle("-fx-alignment: center; -fx-font-size: 16px; -fx-font-style: bold; -fx-background-color: lightgray;");
                txt.setEditable(false);
            } else {
                txt.setText("");

                // Save the ID
                txt.getProperties().put("cellId", i);

                txt.setTextFormatter(new TextFormatter<>(change -> {
                    String newText = change.getControlNewText();

                    if (newText.isEmpty()) {
                        return change;
                    }

                    // Just numbers from 1 to 6
                    if (newText.matches("[1-6]")) {
                        return change;
                    }

                    return null;
                }));

                txt.textProperty().addListener((obs, oldValue, newValue) -> {
                    validateMove(txt, newValue);
                });

                txt.setOnMouseClicked(e -> {
                    selectedCell = txt;
                });

            }

            sudokuGrid.add(txt, col, row);
        }
    }


    private void validateMove(TextField txt, String newValue) {

        // if the user clean or delete the cell
        if (newValue.isEmpty()) {
            txt.setStyle("-fx-alignment: center; -fx-font-size: 16px;");
            return;
        }

        int cellId = (int) txt.getProperties().get("cellId");
        int userValue = Integer.parseInt(newValue);

        // use the model (UserBoard)
        boolean isCorrect = userBoard.playMove(cellId, userValue);
        int correctValue = masterBoard.getBoardMap().get(cellId).getValue();

        if (isCorrect) {
            txt.setStyle("-fx-alignment: center; -fx-font-size: 16px; -fx-background-color: lightgreen;");
        } else {
            if (userValue != correctValue) {
                errorCount++;
                errorLabel.setText(errorCount + " / 3");

                if (errorCount >= 3) {
                    gameOver();
                }
            }
            txt.setStyle("-fx-alignment: center; -fx-font-size: 16px; -fx-background-color: #ff7b7b;");

        }

        // validate if user won
        if (userBoard.isSolved()) {
            isGameFinished = true;
            if (timeline != null) {timeline.stop();}
            SudokuView.showEndGame(true, time);
        }
    }



    private void startTimer(){
        seconds = 0;
        updateTimeLabel();

        if(timeline != null){
            timeline.stop();
        }

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    seconds++;
                    updateTimeLabel();
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

    }
    private void updateTimeLabel() {

        int minutes = seconds / 60;
        int secs = seconds % 60;

        time = String.format("%02d:%02d", minutes, secs);

        timeLabel.setText(time);
    }



    private void gameOver() {
        isGameFinished = true;

        for (Node node : sudokuGrid.getChildren()) {
            if (node instanceof TextField) {
                ((TextField) node).setEditable(false);
            }
        }
        if (timeline != null) {timeline.stop();}

        SudokuView.showEndGame(false, time);
    }



    @FXML
    void onHandleHelp(ActionEvent event){

        if (isGameFinished) return;
        if (selectedCell == null)return;
        handleHelpClick(selectedCell);
    }

    private void handleHelpClick(TextField txt) {

        int cellId = (int) txt.getProperties().get("cellId");

        int correctValue = masterBoard.getBoardMap().get(cellId).getValue();

        userBoard.setUserValue(cellId, correctValue);
        userBoard.getPlayBoardMap().get(cellId).setLocked(true);

        txt.setText(String.valueOf(correctValue));
        txt.setEditable(false);

        txt.setStyle("-fx-alignment: center; -fx-font-size: 16px; -fx-background-color: lightgreen;");
    }



    private void buttonNumberInput(int value) {

        // 1. Validate if user won or if the cell is empty
        if (isGameFinished) return;
        if (selectedCell == null) return;

        // 2. Get ID
        int cellId = (int) selectedCell.getProperties().get("cellId");

        // 3. Validate if isn't locked
        if (userBoard.getPlayBoardMap().get(cellId).isLocked()) {
            return;
        }

        // 4. Insert the value in UI
        selectedCell.setText(String.valueOf(value));

    }

    @FXML
    void onHandleButton1(ActionEvent event) {
        buttonNumberInput(1);
    }
    @FXML
    void onHandleButton2(ActionEvent event) {
        buttonNumberInput(2);
    }
    @FXML
    void onHandleButton3(ActionEvent event) {
        buttonNumberInput(3);
    }
    @FXML
    void onHandleButton4(ActionEvent event) {
        buttonNumberInput(4);
    }
    @FXML
    void onHandleButton5(ActionEvent event) {
        buttonNumberInput(5);
    }
    @FXML
    void onHandleButton6(ActionEvent event) {
        buttonNumberInput(6);
    }


    @FXML
    void onHandleInstructions(ActionEvent event) {
        System.out.println("Instrucciones...");
    }


    @FXML
    private void onHandleDelete(){

        if (isGameFinished) return;
        if (selectedCell == null) {
            return;
        }

        int cellId = (int) selectedCell.getProperties().get("cellId");

        // Validate if is locked
        if (userBoard.getPlayBoardMap().get(cellId).isLocked()) {
            return;
        }

        // Clean cell
        selectedCell.setText("");

        // Clean model
        userBoard.setUserValue(cellId, 0);

        selectedCell.setStyle("-fx-alignment: center; -fx-font-size: 16px;");
    }


    @FXML
    private void onHandleRestart(ActionEvent event) {
        errorCount = 0;
        createBoard();
    }

}