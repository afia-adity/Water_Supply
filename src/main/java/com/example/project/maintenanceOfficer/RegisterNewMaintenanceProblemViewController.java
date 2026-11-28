package com.example.project.maintenanceOfficer;

import com.example.project.maintenanceProblem;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.util.ArrayList;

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
    private ComboBox<String> problemTypeCB;

    private ArrayList<maintenanceProblem> problemList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        problemTypeCB.getItems().addAll("Pipe Leakage", "Pipe Burst", "Low Pressure", "Blockage");

    }

    @javafx.fxml.FXML
    public void registerProblemButtonOA(ActionEvent actionEvent) {
        if (problemIdTF.getText().isEmpty() || pipelineIdTF.getText().isEmpty() || locationTF.getText().isEmpty()
                || descriptionTF.getText().isEmpty() || problemTypeCB.getValue() == null || reportDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        maintenanceProblem newProblem = new maintenanceProblem(problemIdTF.getText(), pipelineIdTF.getText(),
                locationTF.getText(), descriptionTF.getText(), problemTypeCB.getValue(), reportDateDP.getValue().toString());

        for (maintenanceProblem oldProblem : problemList) {
            if (oldProblem.isSame(newProblem)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This Problem ID already exists");
                alert.show();
                return;
            }
        }

        problemList.add(newProblem);
        outputLabel.setText("Maintenance Problem Registered Successfully");
    }
}