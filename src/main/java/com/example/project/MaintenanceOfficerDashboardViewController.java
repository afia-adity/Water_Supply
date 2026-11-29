package com.example.project;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MaintenanceOfficerDashboardViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void registerNewMaintenanceProblemOA(ActionEvent actionEvent)throws IOException {
        openPage("RegisterNewMaintenanceProblemView.fxml", "Register New Maintenance Problem");
    }

    @javafx.fxml.FXML
    public void generateMaintenanceWorkReportOA(ActionEvent actionEvent)throws IOException {
        openPage("GenerateMaintenanceWorkReportView.fxml", "Generate Maintenance Work Report");
    }

    @javafx.fxml.FXML
    public void recordMaintenanceMaterialUsageOA(ActionEvent actionEvent)throws IOException {
        openPage("RecordMaintenanceMaterialUsageView.fxml", "Record Maintenance Material Usage");
    }

    @javafx.fxml.FXML
    public void schedulePipeMaintenanceOA(ActionEvent actionEvent)throws IOException {
        openPage("SchedulePipeMaintenanceView.fxml", "Schedule Pipe Maintenance");
    }

    @javafx.fxml.FXML
    public void recordPipelineInspectionFindingOA(ActionEvent actionEvent)throws IOException {
        openPage("RecordPipelineInspectionFindingView.fxml", "Record Pipeline Inspection Finding");
    }

    @javafx.fxml.FXML
    public void assignMaintenanceWorkerOA(ActionEvent actionEvent)throws IOException {
        openPage("AssignMaintenanceWorkerView.fxml", "Assign Maintenance Worker");
    }

    @javafx.fxml.FXML
    public void verifyRepairCompletionOA(ActionEvent actionEvent)throws IOException {
        openPage("VerifyRepairCompletionView.fxml", "Verify Repair Completion");
    }

    @javafx.fxml.FXML
    public void updateMaintenanceProgressOA(ActionEvent actionEvent)throws IOException {
        openPage("UpdateMaintenanceProgressView.fxml", "Update Maintenance Progress");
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