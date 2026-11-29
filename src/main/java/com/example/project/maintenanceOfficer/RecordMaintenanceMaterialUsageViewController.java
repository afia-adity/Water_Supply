package com.example.project.maintenanceOfficer;

import com.example.project.materialUsage;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordMaintenanceMaterialUsageViewController
{
    @javafx.fxml.FXML
    private TextField quantityUsedTF;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String> quantityUsedTC;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String> usageDateTC;
    @javafx.fxml.FXML
    private TextField usageRemarksTF;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String>materialNameTC;
    @javafx.fxml.FXML
    private DatePicker usageDateDP;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String>usageRemarksTC;
    @javafx.fxml.FXML
    private TableView<materialUsage>recordMaintenanceMaterialUsageTV;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String>materialIDTC;
    @javafx.fxml.FXML
    private TextField problemIDTF;
    @javafx.fxml.FXML
    private TextField materialIDTF;
    @javafx.fxml.FXML
    private TableColumn<materialUsage, String>problemIDTC;
    @javafx.fxml.FXML
    private ComboBox<String> materialNameCB;

    @javafx.fxml.FXML
    public void initialize() {
        materialNameCB.getItems().addAll("Pipe", "Valve", "Joint", "Sealant");
        problemIDTC.setCellValueFactory(new PropertyValueFactory<>("problemId"));
        materialIDTC.setCellValueFactory(new PropertyValueFactory<>("materialId"));
        materialNameTC.setCellValueFactory(new PropertyValueFactory<>("materialName"));
        quantityUsedTC.setCellValueFactory(new PropertyValueFactory<>("quantityUsed"));
        usageDateTC.setCellValueFactory(new PropertyValueFactory<>("usageDate"));
        usageRemarksTC.setCellValueFactory(new PropertyValueFactory<>("usageRemarks"));
    }

    @javafx.fxml.FXML
    public void saveMaterialUsageOA(ActionEvent actionEvent) {
        if (problemIDTF.getText().isEmpty() || materialIDTF.getText().isEmpty() || materialNameCB.getValue() == null
                || quantityUsedTF.getText().isEmpty() || usageDateDP.getValue() == null || usageRemarksTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        int quantityUsed = 0;
        try {
            quantityUsed = Integer.parseInt(quantityUsedTF.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Quantity used must be a number");
            alert.show();
            return;
        }

        if (quantityUsed <= 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Quantity used must be a positive number");
            alert.show();
            return;
        }

        materialUsage newUsage = new materialUsage(problemIDTF.getText(), materialIDTF.getText(), materialNameCB.getValue(),
                quantityUsed, usageDateDP.getValue().toString(), usageRemarksTF.getText());

        for (materialUsage oldUsage : recordMaintenanceMaterialUsageTV.getItems()) {
            if (oldUsage.isSame(newUsage)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This material usage is already added");
                alert.show();
                return;
            }
        }

        recordMaintenanceMaterialUsageTV.getItems().add(newUsage);
    }
}