package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class UpdateMaintenanceProgressViewController
{
    @javafx.fxml.FXML
    private DatePicker updateDateDP;
    @javafx.fxml.FXML
    private TextField problemIdTF;
    @javafx.fxml.FXML
    private TableColumn progressRemarksTC;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TableColumn problemIdTC;
    @javafx.fxml.FXML
    private TableColumn pipelineIdTC;
    @javafx.fxml.FXML
    private TableColumn updateDateTC;
    @javafx.fxml.FXML
    private ComboBox currentWorkStatusCB;
    @javafx.fxml.FXML
    private TableColumn currentWorkStatusTC;
    @javafx.fxml.FXML
    private TextField progressRemarksTF;
    @javafx.fxml.FXML
    private TableView updateMaintenanceProgressTV;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void updateProgressButtonOA(ActionEvent actionEvent) {
    }
}