package com.example.sodokugame.controller;

import com.example.sodokugame.view.SudokuView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class MenuController {


    @FXML
    void onHandleStart(ActionEvent event) {
        SudokuView.showGame();
    }



}
