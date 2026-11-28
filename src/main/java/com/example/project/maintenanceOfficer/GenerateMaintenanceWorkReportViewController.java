package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class GenerateMaintenanceWorkReportViewController
{
    @javafx.fxml.FXML
    private ComboBox maintenanceStatusCB;
    @javafx.fxml.FXML
    private TableView generateMaintenanceWorkReportTV;
    @javafx.fxml.FXML
    private TableColumn maintenanceStatusTC;
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private ComboBox reportTypeCB;
    @javafx.fxml.FXML
    private TableColumn reportTypeTC;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TableColumn startDateTC;
    @javafx.fxml.FXML
    private TableColumn endDateTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void generateReportButtonOA(ActionEvent actionEvent) {
    }
}