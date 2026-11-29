package com.example.project.maintenanceOfficer;

import com.example.project.maintenanceSchedule;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class SchedulePipeMaintenanceViewController
{
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String> scheduledDateTC;
    @javafx.fxml.FXML
    private DatePicker cheduledDateDP;
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String> priorityTC;
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String>maintenanceTypeTC;
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> priorityCB;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TextField maintenanceLocationTF;
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String> problemIdTC;
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String> pipelineIdTC;
    @javafx.fxml.FXML
    private TableView<maintenanceSchedule> scheduleMaintenanceTV;
    @javafx.fxml.FXML
    private ComboBox<String>maintenanceTypeCB;
    @javafx.fxml.FXML
    private TableColumn<maintenanceSchedule, String> maintenanceLocationTC;

    @javafx.fxml.FXML
    public void initialize() {
        maintenanceTypeCB.getItems().addAll("Repair", "Replacement", "Cleaning");
        priorityCB.getItems().addAll("Low", "Medium", "High");
        problemIdTC.setCellValueFactory(new PropertyValueFactory<>("problemId"));
        pipelineIdTC.setCellValueFactory(new PropertyValueFactory<>("pipelineId"));
        maintenanceLocationTC.setCellValueFactory(new PropertyValueFactory<>("maintenanceLocation"));
        maintenanceTypeTC.setCellValueFactory(new PropertyValueFactory<>("maintenanceType"));
        scheduledDateTC.setCellValueFactory(new PropertyValueFactory<>("scheduledDate"));
        priorityTC.setCellValueFactory(new PropertyValueFactory<>("priority"));
    }

    @javafx.fxml.FXML
    public void scheduleMaintenanceOA(ActionEvent actionEvent) {
        if (problemIdTF.getText().isEmpty() || pipelineIdTF.getText().isEmpty() || maintenanceLocationTF.getText().isEmpty()
                || maintenanceTypeCB.getValue() == null || cheduledDateDP.getValue() == null || priorityCB.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        if (cheduledDateDP.getValue().isBefore(LocalDate.now())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Scheduled date cannot be in the past");
            alert.show();
            return;
        }

        maintenanceSchedule newSchedule = new maintenanceSchedule(problemIdTF.getText(), pipelineIdTF.getText(),
                maintenanceLocationTF.getText(), maintenanceTypeCB.getValue(),
                cheduledDateDP.getValue().toString(), priorityCB.getValue());

        for (maintenanceSchedule oldSchedule : scheduleMaintenanceTV.getItems()) {
            if (oldSchedule.isSame(newSchedule)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Scheduling conflict: this pipeline already has maintenance on this date");
                alert.show();
                return;
            }
        }

        scheduleMaintenanceTV.getItems().add(newSchedule);
    }
}