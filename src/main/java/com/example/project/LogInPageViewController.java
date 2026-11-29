package com.example.project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LogInPageViewController
{
    @javafx.fxml.FXML
    private TextField passwordTF;
    @javafx.fxml.FXML
    private TextField idTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void logInButtonOA(ActionEvent actionEvent)throws IOException {
        String id = idTF.getText();
        String password = passwordTF.getText();

        if (id.equals("mr101") && password.equals("1234")) {
            openPage(actionEvent, "MeterReaderDashboardView.fxml", "Meter Reader");
        }
        else if (id.equals("mo101") && password.equals("5678")) {
            openPage(actionEvent, "MaintenanceOfficerDashboardView.fxml", "Maintenance Officer");
        }
        else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Wrong ID or password");
            alert.show();
        }
    }

    public void openPage(ActionEvent actionEvent, String fileName, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fileName));
        Scene scene = new Scene(loader.load());

        Stage newStage = new Stage();
        newStage.setTitle(title);
        newStage.setScene(scene);
        newStage.show();

        Stage loginStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        loginStage.close();


    }
}