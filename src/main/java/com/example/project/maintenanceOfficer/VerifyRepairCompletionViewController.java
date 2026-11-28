package com.example.project.maintenanceOfficer;

import com.example.project.repairVerification;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class VerifyRepairCompletionViewController
{
    @javafx.fxml.FXML
    private TextField problemIDTF;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TableColumn<repairVerification, String> verificationDateTC;
    @javafx.fxml.FXML
    private TableColumn<repairVerification, String> verificationRemarksTC;
    @javafx.fxml.FXML
    private TableColumn<repairVerification, String> problemIdTC;
    @javafx.fxml.FXML
    private TableColumn<repairVerification, String>pipelineIdTC;
    @javafx.fxml.FXML
    private TextField verificationRemarksTF;
    @javafx.fxml.FXML
    private TableView<repairVerification> veerifyRepairCompletionTV;
    @javafx.fxml.FXML
    private DatePicker validationDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> repairVerificationResultCB;
    @javafx.fxml.FXML
    private TableColumn<repairVerification, String> repairVerificationResultTC;

    @javafx.fxml.FXML
    public void initialize() {
        repairVerificationResultCB.getItems().addAll("Verified", "Further Repair Required");
        problemIdTC.setCellValueFactory(new PropertyValueFactory<>("problemId"));
        pipelineIdTC.setCellValueFactory(new PropertyValueFactory<>("pipelineId"));
        verificationDateTC.setCellValueFactory(new PropertyValueFactory<>("verificationDate"));
        repairVerificationResultTC.setCellValueFactory(new PropertyValueFactory<>("repairVerificationResult"));
        verificationRemarksTC.setCellValueFactory(new PropertyValueFactory<>("verificationRemarks"));
    }

    @javafx.fxml.FXML
    public void verifyCompletionButtonOA(ActionEvent actionEvent) {
        if (problemIDTF.getText().isEmpty() || pipelineIdTF.getText().isEmpty() || validationDateDP.getValue() == null
                || repairVerificationResultCB.getValue() == null || verificationRemarksTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill in all required fields");
            alert.show();
            return;
        }

        repairVerification newVerification = new repairVerification(problemIDTF.getText(), pipelineIdTF.getText(),
                validationDateDP.getValue().toString(), repairVerificationResultCB.getValue(), verificationRemarksTF.getText());

        for (repairVerification oldVerification : veerifyRepairCompletionTV.getItems()) {
            if (oldVerification.isSame(newVerification)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This verification is already added");
                alert.show();
                return;
            }
        }

        veerifyRepairCompletionTV.getItems().add(newVerification);
    }
}