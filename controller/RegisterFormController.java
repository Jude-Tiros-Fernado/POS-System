package com.devstack.pos.controller;

import com.devstack.pos.db.DatabaseCode;
import com.devstack.pos.Util.passwordHash;
import com.devstack.pos.module.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.UUID;

public class RegisterFormController {
    public AnchorPane context;
    public TextField txtEmail;
    public TextField txtDisplayName;
    public TextField txtContactNumber;
    public PasswordField txtPassword;

    public void backToPriousOnAction(ActionEvent actionEvent) throws IOException {
        SetUI("MainForm");
    }

    public void RegisterOnAction(ActionEvent actionEvent) throws IOException {
        User user = new User(
                UUID.randomUUID().toString(),
                txtEmail.getText().trim(),
                txtDisplayName.getText().trim(),
                txtContactNumber.getText().trim(),
                passwordHash.hashPassword(txtPassword.getText())

        );
        try{
            boolean isSaved=DatabaseCode.registerUser(user);
            if(isSaved){

                new Alert(Alert.AlertType.INFORMATION,String.format("Use Saved %s ",user.getDisplayName())).show();
                SetUI("loginForm");
            }else {
                new Alert(Alert.AlertType.WARNING,"Try Again...!").show();
            }

        }catch (ClassNotFoundException | SQLException e){
            new Alert(Alert.AlertType.ERROR," ERROR OCCURRED....!("+e.getMessage()+")").show();
            e.printStackTrace();
        }


    }

    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }
}
