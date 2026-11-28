package com.example.project.meterReader;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class RecordAbnormalMeterReadingViewController
{
    @javafx.fxml.FXML
    private TableView recordAbnormalMeterReadingTV;
    @javafx.fxml.FXML
    private TextField recordedReadingTF;
    @javafx.fxml.FXML
    private DatePicker readingDateDP;
    @javafx.fxml.FXML
    private TableColumn recordedReadingTC;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private ComboBox abnormalityTypeCB;
    @javafx.fxml.FXML
    private TableColumn abnormalityTypeTC;
    @javafx.fxml.FXML
    private TableColumn readingDateTC;
    @javafx.fxml.FXML
    private TableColumn meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void reportAbnormalityOA(ActionEvent actionEvent) {
    }
}