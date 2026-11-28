package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RecordMaintenanceMaterialUsageViewController
{
    @javafx.fxml.FXML
    private TextField quantityUsedTF;
    @javafx.fxml.FXML
    private TableColumn quantityUsedTC;
    @javafx.fxml.FXML
    private TableColumn usageDateTC;
    @javafx.fxml.FXML
    private TextField usageRemarksTF;
    @javafx.fxml.FXML
    private TableColumn materialNameTC;
    @javafx.fxml.FXML
    private DatePicker usageDateDP;
    @javafx.fxml.FXML
    private TableColumn usageRemarksTC;
    @javafx.fxml.FXML
    private TableView recordMaintenanceMaterialUsageTV;
    @javafx.fxml.FXML
    private TableColumn materialIDTC;
    @javafx.fxml.FXML
    private TextField problemIDTF;
    @javafx.fxml.FXML
    private TextField materialIDTF;
    @javafx.fxml.FXML
    private TableColumn problemIDTC;
    @javafx.fxml.FXML
    private ComboBox materialNameCB;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void saveMaterialUsageOA(ActionEvent actionEvent) {
    }
}