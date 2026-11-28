package com.example.project.meterReader;

import com.example.project.assignedLocation;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewAssignedLocationsAndReadingScheduleViewController
{
    @javafx.fxml.FXML
    private TextField locationTF;
    @javafx.fxml.FXML
    private TableView<assignedLocation>assignedLocationsAndReadingScheduleTV;
    @javafx.fxml.FXML
    private TableColumn<assignedLocation, String> locationTC;
    @javafx.fxml.FXML
    private TextField locationIdTF;
    @javafx.fxml.FXML
    private TableColumn<assignedLocation, String>visitorNameTC;
    @javafx.fxml.FXML
    private TextField visitorNameTF;
    @javafx.fxml.FXML
    private DatePicker dateDP;
    @javafx.fxml.FXML
    private TableColumn<assignedLocation, String>dateTC;
    @javafx.fxml.FXML
    private TableColumn<assignedLocation, String>locationIdTC;

    @javafx.fxml.FXML
    public void initialize() {
        locationIdTC.setCellValueFactory(new PropertyValueFactory<>("locationId"));
        locationTC.setCellValueFactory(new PropertyValueFactory<>("location"));
        visitorNameTC.setCellValueFactory(new PropertyValueFactory<>("visitorName"));
        dateTC.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    @javafx.fxml.FXML
    public void showAssignedLocationsAndReadingScheduleOA(ActionEvent actionEvent) {
        if (locationTF.getText().isEmpty() || locationIdTF.getText().isEmpty()
                || visitorNameTF.getText().isEmpty() || dateDP.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter valid location and schedule information");
            alert.show();
            return;
        }

        assignedLocation newLocation = new assignedLocation(locationIdTF.getText(), locationTF.getText(),
                visitorNameTF.getText(), dateDP.getValue().toString());

        for (assignedLocation oldLocation : assignedLocationsAndReadingScheduleTV.getItems()) {
            if (oldLocation.isSame(newLocation)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This schedule is already shown");
                alert.show();
                return;
            }
        }

        assignedLocationsAndReadingScheduleTV.getItems().add(newLocation);
    }
}