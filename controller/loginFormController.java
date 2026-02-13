package com.devstack.pos.controller;

import com.devstack.pos.db.DatabaseCode;
import com.devstack.pos.env.staticResource;
import com.devstack.pos.module.loginData;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;

public class loginFormController {


    public AnchorPane context;
    public Label lblcompany;
    public Label lblversion;
    public TextField txtEmail;
    public PasswordField txtPassword;

    public void initialize() {
        setStaticData();

    }

    private void setStaticData() {
        lblcompany.setText("From"+ staticResource.getCompanyName());
        lblversion.setText("Version: "+ staticResource.getVersion());
    }


    public void LogingOnAction(ActionEvent actionEvent) throws IOException {
        try{
            loginData loginData = DatabaseCode.login(
                    txtEmail.getText().trim(),
                    txtPassword.getText()
            );
            if(loginData.isStatus()){

                new Alert(Alert.AlertType.INFORMATION,loginData.getDisplayName()).show();
                SetUI("dashboardForm");
            }else {
                new Alert(Alert.AlertType.WARNING,loginData.getMsg()).show();
            }

        }catch (ClassNotFoundException | SQLException e){
            new Alert(Alert.AlertType.ERROR," ERROR OCCURRED....!("+e.getMessage()+")").show();
            e.printStackTrace();
        }
    }

    public void forgotPaswordOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("ForgetpasswordForm");
    }

    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }

    public void backToPrivousPageOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("MainForm");
    }
}
