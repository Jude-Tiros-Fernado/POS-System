package com.devstack.pos.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class ForgotPasswordFormController {
    public AnchorPane context;

    public void backToLoginOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("loginForm");
    }

    public void sendOtpOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("verifyForm");

    }

    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }
}
