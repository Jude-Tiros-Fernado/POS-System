package com.devstack.pos.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;

public class ProductManagementFormController {
    public AnchorPane context;

    public void openDashboardOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("dashboardForm");

    }


    public void openGenrateQrOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("GenrateQrForm");
    }
    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));



    }

}
