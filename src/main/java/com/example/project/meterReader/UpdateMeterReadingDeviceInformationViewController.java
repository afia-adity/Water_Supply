package com.example.project.meterReader;

import com.example.project.deviceInformation;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class UpdateMeterReadingDeviceInformationViewController
{
    @javafx.fxml.FXML
    private TableView<deviceInformation> updateMeterReadingDeviceInformationTV;
    @javafx.fxml.FXML
    private TextField deviceModelTF;
    @javafx.fxml.FXML
    private TableColumn<deviceInformation, String>deviceModelTC;
    @javafx.fxml.FXML
    private TableColumn<deviceInformation, String> deviceAssignmentDateTC;
    @javafx.fxml.FXML
    private TextField deviceIDTF;
    @javafx.fxml.FXML
    private ComboBox<String> deviceStatusCB;
    @javafx.fxml.FXML
    private TableColumn<deviceInformation, String>deviceStatusTC;
    @javafx.fxml.FXML
    private DatePicker deviceAssignmentDateDP;
    @javafx.fxml.FXML
    private TableColumn<deviceInformation, String> deviceIdTC;
    @javafx.fxml.FXML
    private TextField assignedMeterReaderIDTF;
    @javafx.fxml.FXML
    private TableColumn<deviceInformation, String>assignedMeterReaderIdTC;

    @javafx.fxml.FXML
    public void initialize() {
        deviceStatusCB.getItems().addAll("Active", "Under Repair", "Inactive");
        deviceIdTC.setCellValueFactory(new PropertyValueFactory<>("deviceId"));
        deviceModelTC.setCellValueFactory(new PropertyValueFactory<>("deviceModel"));
        assignedMeterReaderIdTC.setCellValueFactory(new PropertyValueFactory<>("assignedMeterReaderId"));
        deviceAssignmentDateTC.setCellValueFactory(new PropertyValueFactory<>("deviceAssignmentDate"));
        deviceStatusTC.setCellValueFactory(new PropertyValueFactory<>("deviceStatus"));
    }

    @javafx.fxml.FXML
    public void updateDeviceInformationOA(ActionEvent actionEvent) {
        if (deviceIDTF.getText().isEmpty() || deviceModelTF.getText().isEmpty() || assignedMeterReaderIDTF.getText().isEmpty()
                || deviceAssignmentDateDP.getValue() == null || deviceStatusCB.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter valid device information");
            alert.show();
            return;
        }

        deviceInformation newDevice = new deviceInformation(deviceIDTF.getText(), deviceModelTF.getText(),
                assignedMeterReaderIDTF.getText(), deviceAssignmentDateDP.getValue().toString(), deviceStatusCB.getValue());

        for (int i = 0; i < updateMeterReadingDeviceInformationTV.getItems().size(); i++) {
            deviceInformation oldDevice = updateMeterReadingDeviceInformationTV.getItems().get(i);

            if (oldDevice.isSame(newDevice)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This device information is already added");
                alert.show();
                return;
            }

            if (oldDevice.getDeviceId().equals(newDevice.getDeviceId())) {
                updateMeterReadingDeviceInformationTV.getItems().set(i, newDevice);
                return;
            }
        }

        updateMeterReadingDeviceInformationTV.getItems().add(newDevice);
    }
}