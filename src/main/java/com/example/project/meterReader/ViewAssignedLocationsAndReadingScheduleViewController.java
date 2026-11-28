package com.example.project.meterReader;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ViewAssignedLocationsAndReadingScheduleViewController
{
    @javafx.fxml.FXML
    private TextField locationTF;
    @javafx.fxml.FXML
    private TableView assignedLocationsAndReadingScheduleTV;
    @javafx.fxml.FXML
    private TableColumn locationTC;
    @javafx.fxml.FXML
    private TextField locationIdTF;
    @javafx.fxml.FXML
    private TableColumn visitorNameTC;
    @javafx.fxml.FXML
    private TextField visitorNameTF;
    @javafx.fxml.FXML
    private DatePicker dateDP;
    @javafx.fxml.FXML
    private TableColumn dateTC;
    @javafx.fxml.FXML
    private TableColumn locationIdTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void showAssignedLocationsAndReadingScheduleOA(ActionEvent actionEvent) {
    }
}