package com.devstack.pos.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class changePasswordFormController {
    public AnchorPane context;

    public void backToVirfyOTPOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("verifyForm");
    }

    public void goToLogingFormOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("loginForm");
    }
    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }
}
