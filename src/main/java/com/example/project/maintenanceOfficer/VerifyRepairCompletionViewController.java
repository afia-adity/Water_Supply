package com.example.project.maintenanceOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class VerifyRepairCompletionViewController
{
    @javafx.fxml.FXML
    private TextField problemIDTF;
    @javafx.fxml.FXML
    private TextField pipelineIdTF;
    @javafx.fxml.FXML
    private TableColumn verificationDateTC;
    @javafx.fxml.FXML
    private TableColumn verificationRemarksTC;
    @javafx.fxml.FXML
    private TableColumn problemIdTC;
    @javafx.fxml.FXML
    private TableColumn pipelineIdTC;
    @javafx.fxml.FXML
    private TextField verificationRemarksTF;
    @javafx.fxml.FXML
    private TableView veerifyRepairCompletionTV;
    @javafx.fxml.FXML
    private DatePicker validationDateDP;
    @javafx.fxml.FXML
    private ComboBox repairVerificationResultCB;
    @javafx.fxml.FXML
    private TableColumn repairVerificationResultTC;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void verifyCompletionButtonOA(ActionEvent actionEvent) {
    }
}