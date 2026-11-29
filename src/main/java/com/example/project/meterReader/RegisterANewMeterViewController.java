package com.example.project.meterReader;

import com.example.project.newMeter;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RegisterANewMeterViewController
{
    @javafx.fxml.FXML
    private TableView<newMeter>showNewMeterTV;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private TableColumn<newMeter, String> installationDateTC;
    @javafx.fxml.FXML
    private DatePicker installationDateDP;
    @javafx.fxml.FXML
    private TableColumn <newMeter, String> meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn <newMeter, String> customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;
    @javafx.fxml.FXML
    private ComboBox<String> meterTypeCB;
    @javafx.fxml.FXML
    private TableColumn<newMeter, String>meterTypeTC;

    @javafx.fxml.FXML
    public void initialize() {
        meterTypeCB.getItems().addAll("Domestic", "Commercial", "Industrial");
        customerIdTC.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        meterNumberTC.setCellValueFactory(new PropertyValueFactory<>("meterNumber"));
        installationDateTC.setCellValueFactory(new PropertyValueFactory<>("installationDate"));
        meterTypeTC.setCellValueFactory(new PropertyValueFactory<>("meterType"));
    }

    @javafx.fxml.FXML
    public void registerANewMeterOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty()
                || installationDateDP.getValue() == null || meterTypeCB.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        newMeter newMeter = new newMeter(customerIdTF.getText(), meterNumberTF.getText(),
                installationDateDP.getValue().toString(), meterTypeCB.getValue());

        for (newMeter oldMeter : showNewMeterTV.getItems()) {
            if (oldMeter.isSame(newMeter)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This meter is already registered");
                alert.show();
                return;
            }
        }

        showNewMeterTV.getItems().add(newMeter);

    }
}