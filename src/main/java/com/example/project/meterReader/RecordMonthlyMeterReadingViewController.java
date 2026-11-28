package com.example.project.meterReader;

import com.example.project.monthlyReading;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordMonthlyMeterReadingViewController
{
    @javafx.fxml.FXML
    private TableColumn <monthlyReading, String> waterUsageTC;
    @javafx.fxml.FXML
    private TextField currentReadingTF;
    @javafx.fxml.FXML
    private TableColumn <monthlyReading, String> customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;
    @javafx.fxml.FXML
    private TableColumn<monthlyReading, String>currentReadingTC;
    @javafx.fxml.FXML
    private DatePicker readingDateDP;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private TableView<monthlyReading> recordMonthlyMeterReadingTV;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private TableColumn<monthlyReading, String>readingDateTC;
    @javafx.fxml.FXML
    private TableColumn<monthlyReading, String> meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn<monthlyReading, String>previousReadingTC;
    @javafx.fxml.FXML
    private TextField previousReadingTF;

    @javafx.fxml.FXML
    public void initialize() {
        customerIdTC.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        meterNumberTC.setCellValueFactory(new PropertyValueFactory<>("meterNumber"));
        previousReadingTC.setCellValueFactory(new PropertyValueFactory<>("previousReading"));
        readingDateTC.setCellValueFactory(new PropertyValueFactory<>("readingDate"));
        currentReadingTC.setCellValueFactory(new PropertyValueFactory<>("currentReading"));
        waterUsageTC.setCellValueFactory(new PropertyValueFactory<>("waterUsage"));
    }

    @javafx.fxml.FXML
    public void showAllInformationAboutReadingOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty() || previousReadingTF.getText().isEmpty()
                || currentReadingTF.getText().isEmpty() || readingDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        int previousReading = 0;
        int currentReading = 0;
        try {
            previousReading = Integer.parseInt(previousReadingTF.getText());
            currentReading = Integer.parseInt(currentReadingTF.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Readings must be numbers");
            alert.show();
            return;
        }

        if (currentReading < previousReading) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Current reading cannot be less than previous reading");
            alert.show();
            return;
        }

        monthlyReading reading = new monthlyReading(customerIdTF.getText(), meterNumberTF.getText(),
                previousReading, readingDateDP.getValue().toString(), currentReading);
        outputLabel.setText("Water usage: " + reading.getWaterUsage());
    }

    @javafx.fxml.FXML
    public void showWaterUsageOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty() || previousReadingTF.getText().isEmpty()
                || currentReadingTF.getText().isEmpty() || readingDateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        int previousReading = 0;
        int currentReading = 0;
        try {
            previousReading = Integer.parseInt(previousReadingTF.getText());
            currentReading = Integer.parseInt(currentReadingTF.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Readings must be numbers");
            alert.show();
            return;
        }

        if (currentReading < previousReading) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Current reading cannot be less than previous reading");
            alert.show();
            return;
        }

        monthlyReading newReading = new monthlyReading(customerIdTF.getText(), meterNumberTF.getText(),
                previousReading, readingDateDP.getValue().toString(), currentReading);

        for (monthlyReading oldReading : recordMonthlyMeterReadingTV.getItems()) {
            if (oldReading.isSame(newReading)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This reading is already added");
                alert.show();
                return;
            }
        }

        recordMonthlyMeterReadingTV.getItems().add(newReading);
    }
}