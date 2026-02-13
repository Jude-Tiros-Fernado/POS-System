package com.devstack.pos.controller;

import com.devstack.pos.env.staticResource;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardFormController {
    public AnchorPane context;
    public Label lblTime;
    public Label companionably;
    public Label lblUserName;
    public Label lblVersion;
    public Label lblDate;

    public void initialize() {
        setStaticData();

    }

    private void setStaticData() {
        lblVersion.setText("Version: "+ staticResource.getVersion());
        companionably.setText("From :"+ staticResource.getCompanyName());
    }


    private void SetUI(String location) throws IOException {
        URL resource = getClass().getResource("/com/devstack/pos/viw/"+location+".fxml");
        Parent root = FXMLLoader.load(resource);
        Stage window =(Stage) context.getScene().getWindow();
        window.setScene(new Scene(root));

    }

    public void openCustomerFormOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("CustomerManagementForm");
    }

    public void openProductFormOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("ProductManagementForm");
    }

    public void OpenPlaceOrderFoemOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("placeOrderForm");
    }

    public void OpenOderHistoryFormOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("orderHistoryForm");
    }

    public void OpenStatisticFormOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("StatisticsForm");
    }

    public void openBackupFormOnAction(MouseEvent mouseEvent) throws IOException {
        SetUI("bacupForm");
    }
}
