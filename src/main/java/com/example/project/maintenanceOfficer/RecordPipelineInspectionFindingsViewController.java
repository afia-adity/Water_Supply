package com.example.project.maintenanceOfficer;

import com.example.project.pipelineInspection;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordPipelineInspectionFindingsViewController
{
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String> inspectionLocationTC;
    @javafx.fxml.FXML
    private TextField inspectionLocationTF;
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String>inspectionResultTC;
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String> inspectionDateTC;
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String>infrastructureConditionTC;
    @javafx.fxml.FXML
    private TableView<pipelineInspection>recordPipelineInspectionFindingsTV;
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String>inspectionRemarksTC;
    @javafx.fxml.FXML
    private TextField inspectionRemarksTF;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private ComboBox<String>inspectionResultCB;
    @javafx.fxml.FXML
    private TableColumn<pipelineInspection, String>pipelineIDTC;
    @javafx.fxml.FXML
    private DatePicker inspectionDateDP;
    @javafx.fxml.FXML
    private ComboBox<String>infrastuctureConditionCB;

    @javafx.fxml.FXML
    public void initialize() {
        infrastuctureConditionCB.getItems().addAll("Good", "Fair", "Poor");
        inspectionResultCB.getItems().addAll("No Action Needed", "Maintenance Required");
        pipelineIDTC.setCellValueFactory(new PropertyValueFactory<>("pipelineId"));
        inspectionLocationTC.setCellValueFactory(new PropertyValueFactory<>("inspectionLocation"));
        inspectionDateTC.setCellValueFactory(new PropertyValueFactory<>("inspectionDate"));
        infrastructureConditionTC.setCellValueFactory(new PropertyValueFactory<>("infrastructureCondition"));
        inspectionResultTC.setCellValueFactory(new PropertyValueFactory<>("inspectionResult"));
        inspectionRemarksTC.setCellValueFactory(new PropertyValueFactory<>("inspectionRemarks"));
    }

    @javafx.fxml.FXML
    public void submitInspectionButtonOA(ActionEvent actionEvent) {
        if (pipelineIdTF.getText().isEmpty() || inspectionLocationTF.getText().isEmpty() || inspectionDateDP.getValue() == null
                || infrastuctureConditionCB.getValue() == null || inspectionResultCB.getValue() == null
                || inspectionRemarksTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        pipelineInspection newInspection = new pipelineInspection(pipelineIdTF.getText(), inspectionLocationTF.getText(),
                inspectionDateDP.getValue().toString(), infrastuctureConditionCB.getValue(),
                inspectionResultCB.getValue(), inspectionRemarksTF.getText());

        for (pipelineInspection oldInspection : recordPipelineInspectionFindingsTV.getItems()) {
            if (oldInspection.isSame(newInspection)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This inspection record is already added");
                alert.show();
                return;
            }
        }

        recordPipelineInspectionFindingsTV.getItems().add(newInspection);
    }
}