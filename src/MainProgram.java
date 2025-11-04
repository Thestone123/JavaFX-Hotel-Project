package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainProgram {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("You clicked the button!");
    }
}
