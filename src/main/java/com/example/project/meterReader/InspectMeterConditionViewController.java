package com.example.project.meterReader;

import com.example.project.meterInspection;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class InspectMeterConditionViewController
{
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableColumn<meterInspection, String> remarksTC;
    @javafx.fxml.FXML
    private TableColumn<meterInspection, String> meterConditionTC;
    @javafx.fxml.FXML
    private ComboBox<String> meterConditionCB;
    @javafx.fxml.FXML
    private TableColumn<meterInspection, String> inspectionDateTC;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDP;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private TableColumn<meterInspection, String> customerIDTC;
    @javafx.fxml.FXML
    private TableColumn<meterInspection, String>meterNumberTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;
    @javafx.fxml.FXML
    private TableView<meterInspection>inspectMeterConditionTV;

    @javafx.fxml.FXML
    public void initialize() {
        meterConditionCB.getItems().addAll("Good", "Damaged", "Faulty", "Needs Replacement");
        customerIDTC.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        meterNumberTC.setCellValueFactory(new PropertyValueFactory<>("meterNumber"));
        inspectionDateTC.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("remarks"));
        meterConditionTC.setCellValueFactory(new PropertyValueFactory<>("meterCondition"));
    }

    @javafx.fxml.FXML
    public void inspectMeterConditionOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty() || inspectionDateDP.getValue() == null
                || remarksTF.getText().isEmpty() || meterConditionCB.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please complete all required inspection fields");
            alert.show();
            return;
        }

        meterInspection newInspection = new meterInspection(customerIdTF.getText(), meterNumberTF.getText(),
                inspectionDateDP.getValue().toString(), remarksTF.getText(), meterConditionCB.getValue());

        for (meterInspection oldInspection : inspectMeterConditionTV.getItems()) {
            if (oldInspection.isSame(newInspection)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This inspection is already added");
                alert.show();
                return;
            }
        }

        inspectMeterConditionTV.getItems().add(newInspection);
    }
}