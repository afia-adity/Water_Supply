package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegisterNewMaintenanceProblemViewController
{
    @javafx.fxml.FXML
    private TextField locationTF;
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private TextField descriptionTF;
    @javafx.fxml.FXML
    private DatePicker reportDateDP;
    @javafx.fxml.FXML
    private ComboBox problemTypeCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void registerProblemButtonOA(ActionEvent actionEvent) {
    }
}