package com.example.project.maintenanceOfficer;

import com.example.project.workReport;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class GenerateMaintenanceWorkReportViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> maintenanceStatusCB;
    @javafx.fxml.FXML
    private TableView<workReport> generateMaintenanceWorkReportTV;
    @javafx.fxml.FXML
    private TableColumn<workReport, String> maintenanceStatusTC;
    @javafx.fxml.FXML
    private DatePicker endDateDP;
    @javafx.fxml.FXML
    private ComboBox<String>reportTypeCB;
    @javafx.fxml.FXML
    private TableColumn<workReport, String> reportTypeTC;
    @javafx.fxml.FXML
    private DatePicker startDateDP;
    @javafx.fxml.FXML
    private TableColumn<workReport, String>startDateTC;
    @javafx.fxml.FXML
    private TableColumn<workReport, String> endDateTC;

    @javafx.fxml.FXML
    public void initialize() {
        maintenanceStatusCB.getItems().addAll("Pending", "In Progress", "Completed");
        reportTypeCB.getItems().addAll("Summary", "Detailed");
        startDateTC.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateTC.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        maintenanceStatusTC.setCellValueFactory(new PropertyValueFactory<>("maintenanceStatus"));
        reportTypeTC.setCellValueFactory(new PropertyValueFactory<>("reportType"));
    }

    @javafx.fxml.FXML
    public void generateReportButtonOA(ActionEvent actionEvent) {
        if (startDateDP.getValue() == null || endDateDP.getValue() == null
                || maintenanceStatusCB.getValue() == null || reportTypeCB.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select all report filters");
            alert.show();
            return;
        }

        if (startDateDP.getValue().isAfter(endDateDP.getValue())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Start date cannot be later than end date");
            alert.show();
            return;
        }

        workReport newReport = new workReport(startDateDP.getValue().toString(), endDateDP.getValue().toString(),
                maintenanceStatusCB.getValue(), reportTypeCB.getValue());

        for (workReport oldReport : generateMaintenanceWorkReportTV.getItems()) {
            if (oldReport.isSame(newReport)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This report is already generated");
                alert.show();
                return;
            }
        }

        generateMaintenanceWorkReportTV.getItems().add(newReport);
    }
}