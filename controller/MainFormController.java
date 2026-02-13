package com.devstack.pos.controller;

import com.devstack.pos.env.staticResource;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.net.URL;

public class MainFormController {
    public Label lblCompany;
    public Label lblVersion;
    public ImageView context;

    public void initialize(){
        setStaticData();
    }

    private void setStaticData() {
        lblVersion.setText("version:"+ staticResource.getVersion());
        lblCompany.setText("From:"+ staticResource.getCompanyName());


    }

    public void OpenRegisterFormOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("registerForm");


    }

    public void oenLogingFormOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("loginForm");




    }
    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }
}
