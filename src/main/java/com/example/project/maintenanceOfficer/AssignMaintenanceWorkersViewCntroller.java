package com.example.project.maintenanceOfficer;

import com.example.project.workerAssignment;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AssignMaintenanceWorkersViewCntroller
{
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private DatePicker assignmentDateDP;
    @javafx.fxml.FXML
    private ComboBox<String>workerNameCB;
    @javafx.fxml.FXML
    private TableColumn<workerAssignment, String>workerNameTC;
    @javafx.fxml.FXML
    private TableColumn<workerAssignment, String> problemIdTC;
    @javafx.fxml.FXML
    private TextField workerIdTF;
    @javafx.fxml.FXML
    private TableColumn<workerAssignment, String> assignmentDateTC;
    @javafx.fxml.FXML
    private ComboBox<String> workRoleCB;
    @javafx.fxml.FXML
    private TableColumn<workerAssignment, String>workRoleTC;
    @javafx.fxml.FXML
    private TableColumn<workerAssignment, String> workerIdTC;
    @javafx.fxml.FXML
    private TableView<workerAssignment>assignWorkersTV;

    @javafx.fxml.FXML
    public void initialize() {
        workerNameCB.getItems().addAll("Rahim", "Karim", "Salma", "Nadia");
        workRoleCB.getItems().addAll("Plumber", "Technician", "Supervisor");
        problemIdTC.setCellValueFactory(new PropertyValueFactory<>("problemId"));
        workerIdTC.setCellValueFactory(new PropertyValueFactory<>("workerId"));
        workerNameTC.setCellValueFactory(new PropertyValueFactory<>("workerName"));
        workRoleTC.setCellValueFactory(new PropertyValueFactory<>("workRole"));
        assignmentDateTC.setCellValueFactory(new PropertyValueFactory<>("assignmentDate"));
    }

    @javafx.fxml.FXML
    public void assignworkersButtonOA(ActionEvent actionEvent) {
        if (problemIdTF.getText().isEmpty() || workerIdTF.getText().isEmpty() || workerNameCB.getValue() == null
                || workRoleCB.getValue() == null || assignmentDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required information");
            alert.show();
            return;
        }

        workerAssignment newAssignment = new workerAssignment(problemIdTF.getText(), workerIdTF.getText(),
                workerNameCB.getValue(), workRoleCB.getValue(), assignmentDateDP.getValue().toString());

        for (workerAssignment oldAssignment : assignWorkersTV.getItems()) {
            if (oldAssignment.isSame(newAssignment)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This worker is already assigned on this date");
                alert.show();
                return;
            }
        }

        assignWorkersTV.getItems().add(newAssignment);
    }
}