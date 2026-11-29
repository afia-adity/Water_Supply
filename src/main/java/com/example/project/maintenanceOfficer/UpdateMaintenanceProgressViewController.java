package com.example.project.maintenanceOfficer;

import com.example.project.progressUpdate;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class UpdateMaintenanceProgressViewController
{
    @javafx.fxml.FXML
    private DatePicker updateDateDP;
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private TableColumn<progressUpdate, String>progressRemarksTC;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TableColumn<progressUpdate, String>problemIdTC;
    @javafx.fxml.FXML
    private TableColumn<progressUpdate, String>pipelineIdTC;
    @javafx.fxml.FXML
    private TableColumn<progressUpdate, String>updateDateTC;
    @javafx.fxml.FXML
    private ComboBox<String>currentWorkStatusCB;
    @javafx.fxml.FXML
    private TableColumn<progressUpdate, String>currentWorkStatusTC;
    @javafx.fxml.FXML
    private TextField progressRemarksTF;
    @javafx.fxml.FXML
    private TableView<progressUpdate>updateMaintenanceProgressTV;

    @javafx.fxml.FXML
    public void initialize() {
        currentWorkStatusCB.getItems().addAll("Pending", "In Progress", "Completed");
        problemIdTC.setCellValueFactory(new PropertyValueFactory<>("problemId"));
        pipelineIdTC.setCellValueFactory(new PropertyValueFactory<>("pipelineId"));
        currentWorkStatusTC.setCellValueFactory(new PropertyValueFactory<>("currentWorkStatus"));
        updateDateTC.setCellValueFactory(new PropertyValueFactory<>("updateDate"));
        progressRemarksTC.setCellValueFactory(new PropertyValueFactory<>("progressRemarks"));
    }

    @javafx.fxml.FXML
    public void updateProgressButtonOA(ActionEvent actionEvent) {
        if (problemIdTF.getText().isEmpty() || pipelineIdTF.getText().isEmpty() || currentWorkStatusCB.getValue() == null
                || updateDateDP.getValue() == null || progressRemarksTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        progressUpdate newUpdate = new progressUpdate(problemIdTF.getText(), pipelineIdTF.getText(),
                currentWorkStatusCB.getValue(), updateDateDP.getValue().toString(), progressRemarksTF.getText());

        for (progressUpdate oldUpdate : updateMaintenanceProgressTV.getItems()) {
            if (oldUpdate.isSame(newUpdate)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This progress update is already added");
                alert.show();
                return;
            }
        }

        updateMaintenanceProgressTV.getItems().add(newUpdate);
    }
}