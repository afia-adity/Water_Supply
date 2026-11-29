package com.example.project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MeterReaderDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void viewAssignedLocationsAndReadingScheduleOA(ActionEvent actionEvent)throws IOException {
        openPage("InspectMeterConditionView.fxml", "Inspect Meter Condition");
    }

    @javafx.fxml.FXML
    public void recordAbnormalMeterReadingButtonOA(ActionEvent actionEvent)throws IOException {
        openPage("RecordAbnormalMeterReadingView.fxml", "Record Abnormal Meter Reading");

    }

    @javafx.fxml.FXML
    public void recordMonthlyMeterReadingOA(ActionEvent actionEvent)throws IOException {
        openPage("RecordMonthlyMeterReadingView.fxml", "Record Monthly Meter Reading");
    }

    @javafx.fxml.FXML
    public void updateMeterReaderDeviceInformationOA(ActionEvent actionEvent) throws IOException {
        openPage("UpdateMeterReaderDeviceInformationView.fxml", "Update Meter Reader Device Information");
    }

    @javafx.fxml.FXML
    public void registerANewMeterOA(ActionEvent actionEvent)throws IOException {
        openPage("RegisterANewMeterView.fxml", "Register A New Meter");
    }

    @javafx.fxml.FXML
    public void recordInaccesibleMeterVisitButtonOA(ActionEvent actionEvent)throws IOException {
        openPage("RecordInaccesibleMeterVisitView.fxml", "Record Inaccesible Meter Visit");
    }

    @javafx.fxml.FXML
    public void submitDailyReadingActivityOA(ActionEvent actionEvent)throws IOException {
        openPage("SubmitDailyReadingActivityView.fxml", "Submit Daily Reading Activity");
    }

    @javafx.fxml.FXML
    public void inspectMeterConditionButtonOA(ActionEvent actionEvent)throws IOException {
        openPage("InspectMeterConditionView.fxml", "Inspect Meter Condition");
    }
    public void openPage(String fileName, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fileName));
        Scene scene = new Scene(loader.load());

        Stage newStage = new Stage();
        newStage.setTitle(title);
        newStage.setScene(scene);
        newStage.show();
    }
}