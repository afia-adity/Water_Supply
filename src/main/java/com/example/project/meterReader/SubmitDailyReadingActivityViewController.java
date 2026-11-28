package com.example.project.meterReader;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class SubmitDailyReadingActivityViewController
{
    @javafx.fxml.FXML
    private TableColumn activityDateTC;
    @javafx.fxml.FXML
    private DatePicker activityDateDP;
    @javafx.fxml.FXML
    private TableColumn totalReadingsCollectedTC;
    @javafx.fxml.FXML
    private TextField totalMetersVisitedTF;
    @javafx.fxml.FXML
    private TextField totalReadingsCollectedTF;
    @javafx.fxml.FXML
    private TextField areaVisitedTF;
    @javafx.fxml.FXML
    private TableView submitDailyReadingActivityTV;
    @javafx.fxml.FXML
    private TableColumn totalMetersVisitedTC;
    @javafx.fxml.FXML
    private TableColumn areaVisitedTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void submitDailyReadingActivityOA(ActionEvent actionEvent) {
    }
}