package com.example.project.meterReader;

import com.example.project.abnormalReading;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordAbnormalMeterReadingViewController
{
    @javafx.fxml.FXML
    private TableView<abnormalReading>recordAbnormalMeterReadingTV;
    @javafx.fxml.FXML
    private TextField recordedReadingTF;
    @javafx.fxml.FXML
    private DatePicker readingDateDP;
    @javafx.fxml.FXML
    private TableColumn<abnormalReading,Integer>recordedReadingTC;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private ComboBox<String>abnormalityTypeCB;
    @javafx.fxml.FXML
    private TableColumn<abnormalReading, String>abnormalityTypeTC;
    @javafx.fxml.FXML
    private TableColumn<abnormalReading, String>readingDateTC;
    @javafx.fxml.FXML
    private TableColumn<abnormalReading, String>meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn<abnormalReading, String>customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        abnormalityTypeCB.getItems().addAll("Very High Reading", "Zero Reading", "Meter Stuck", "Leakage Suspected");
        customerIdTC.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        meterNumberTC.setCellValueFactory(new PropertyValueFactory<>("meterNumber"));
        recordedReadingTC.setCellValueFactory(new PropertyValueFactory<>("recordedReading"));
        abnormalityTypeTC.setCellValueFactory(new PropertyValueFactory<>("abnormalityType"));
        readingDateTC.setCellValueFactory(new PropertyValueFactory<>("readingDate"));
    }

    @javafx.fxml.FXML
    public void reportAbnormalityOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty() || recordedReadingTF.getText().isEmpty()
                || abnormalityTypeCB.getValue() == null || readingDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter valid meter reading information");
            alert.show();
            return;
        }

        int recordedReading = 0;
        try {
            recordedReading = Integer.parseInt(recordedReadingTF.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Recorded reading must be a number");
            alert.show();
            return;
        }

        if (recordedReading < 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Recorded reading cannot be negative");
            alert.show();
            return;
        }

        abnormalReading newReading = new abnormalReading(customerIdTF.getText(), meterNumberTF.getText(),
                recordedReading, abnormalityTypeCB.getValue(), readingDateDP.getValue().toString());

        for (abnormalReading oldReading : recordAbnormalMeterReadingTV.getItems()) {
            if (oldReading.isSame(newReading)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This report is already added");
                alert.show();
                return;
            }
        }

        recordAbnormalMeterReadingTV.getItems().add(newReading);
    }
}