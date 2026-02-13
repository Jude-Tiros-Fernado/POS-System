package com.devstack.pos.controller;

import com.devstack.pos.env.staticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CustomerManagementFormController {
    public AnchorPane context;
    public Label lblcompany;
    public Label lblversion;

    public void initialize() {
        setStaticData();
    }

    private void setStaticData() {
        lblcompany.setText("From:"+ staticResource.getCompanyName());
        lblversion.setText("Version:"+staticResource.getVersion());
    }


    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));



    }

    public void openDashbordFormOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("dashboardForm");
    }
}
