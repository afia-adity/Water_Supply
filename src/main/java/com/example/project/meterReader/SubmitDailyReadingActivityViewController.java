package com.example.project.meterReader;

import com.example.project.dailyActivity;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class SubmitDailyReadingActivityViewController
{
    @javafx.fxml.FXML
    private TableColumn<dailyActivity, String>activityDateTC;
    @javafx.fxml.FXML
    private DatePicker activityDateDP;
    @javafx.fxml.FXML
    private TableColumn<dailyActivity, String>totalReadingsCollectedTC;
    @javafx.fxml.FXML
    private TextField totalMetersVisitedTF;
    @javafx.fxml.FXML
    private TextField totalReadingsCollectedTF;
    @javafx.fxml.FXML
    private TextField areaVisitedTF;
    @javafx.fxml.FXML
    private TableView<dailyActivity>submitDailyReadingActivityTV;
    @javafx.fxml.FXML
    private TableColumn<dailyActivity, String>totalMetersVisitedTC;
    @javafx.fxml.FXML
    private TableColumn<dailyActivity, String>areaVisitedTC;

    @javafx.fxml.FXML
    public void initialize() {
        activityDateTC.setCellValueFactory(new PropertyValueFactory<>("activityDate"));
        areaVisitedTC.setCellValueFactory(new PropertyValueFactory<>("areaVisited"));
        totalMetersVisitedTC.setCellValueFactory(new PropertyValueFactory<>("totalMetersVisited"));
        totalReadingsCollectedTC.setCellValueFactory(new PropertyValueFactory<>("totalReadingsCollected"));
    }

    @javafx.fxml.FXML
    public void submitDailyReadingActivityOA(ActionEvent actionEvent) {
        if (activityDateDP.getValue() == null || areaVisitedTF.getText().isEmpty()
                || totalMetersVisitedTF.getText().isEmpty() || totalReadingsCollectedTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter valid activity details and meter totals");
            alert.show();
            return;
        }

        int totalMeters = 0;
        int totalReadings = 0;
        try {
            totalMeters = Integer.parseInt(totalMetersVisitedTF.getText());
            totalReadings = Integer.parseInt(totalReadingsCollectedTF.getText());
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Totals must be numbers");
            alert.show();
            return;
        }

        if (totalMeters < 0 || totalReadings < 0 || totalReadings > totalMeters) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Totals cannot be negative and readings cannot be more than meters visited");
            alert.show();
            return;
        }

        dailyActivity newActivity = new dailyActivity(activityDateDP.getValue().toString(),
                areaVisitedTF.getText(), totalMeters, totalReadings);

        for (dailyActivity oldActivity : submitDailyReadingActivityTV.getItems()) {
            if (oldActivity.isSame(newActivity)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This activity is already submitted");
                alert.show();
                return;
            }
        }

        submitDailyReadingActivityTV.getItems().add(newActivity);
    }
}