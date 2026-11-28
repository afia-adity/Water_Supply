package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class SchedulePipeMaintenanceViewController
{
    @javafx.fxml.FXML
    private TableColumn scheduledDateTC;
    @javafx.fxml.FXML
    private DatePicker cheduledDateDP;
    @javafx.fxml.FXML
    private TableColumn priorityTC;
    @javafx.fxml.FXML
    private TableColumn maintenanceTypeTC;
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private ComboBox priorityCB;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TextField maintenanceLocationTF;
    @javafx.fxml.FXML
    private TableColumn problemIdTC;
    @javafx.fxml.FXML
    private TableColumn pipelineIdTC;
    @javafx.fxml.FXML
    private TableView scheduleMaintenanceTV;
    @javafx.fxml.FXML
    private ComboBox maintenanceTypeCB;
    @javafx.fxml.FXML
    private TableColumn maintenanceLocationTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void scheduleMaintenanceOA(ActionEvent actionEvent) {
    }
}