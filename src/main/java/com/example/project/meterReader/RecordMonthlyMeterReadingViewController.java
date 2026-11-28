package com.example.project.meterReader;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RecordMonthlyMeterReadingViewController
{
    @javafx.fxml.FXML
    private TableColumn waterUsageTC;
    @javafx.fxml.FXML
    private TextField currentReadingTF;
    @javafx.fxml.FXML
    private TableColumn customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;
    @javafx.fxml.FXML
    private TableColumn currentReadingTC;
    @javafx.fxml.FXML
    private DatePicker readingDateDP;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private TableView recordMonthlyMeterReadingTV;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private TableColumn readingDateTC;
    @javafx.fxml.FXML
    private TableColumn meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn previousReadingTC;
    @javafx.fxml.FXML
    private TextField previousReadingTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void showAllInformationAboutReadingOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void showWaterUsageOA(ActionEvent actionEvent) {
    }
}