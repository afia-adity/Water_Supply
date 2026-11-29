package com.example.project.meterReader;

import com.example.project.inaccessibleVisit;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class RecordInaccessibleMeterVisitViewController
{
    @javafx.fxml.FXML
    private TextField remarksTF;
    @javafx.fxml.FXML
    private TableView<inaccessibleVisit>recordInaccesibleMeterVisitTV;
    @javafx.fxml.FXML
    private TableColumn <inaccessibleVisit, String> visitDateTC;
    @javafx.fxml.FXML
    private TableColumn <inaccessibleVisit, String> remarksTC;
    @javafx.fxml.FXML
    private TextField meterNumberTF;
    @javafx.fxml.FXML
    private DatePicker visitDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> reasonCB;
    @javafx.fxml.FXML
    private TableColumn<inaccessibleVisit, String>reasonTC;
    @javafx.fxml.FXML
    private TableColumn<inaccessibleVisit, String>meterNumberTC;
    @javafx.fxml.FXML
    private TableColumn<inaccessibleVisit, String>customerIdTC;
    @javafx.fxml.FXML
    private TextField customerIdTF;

    @javafx.fxml.FXML
    public void initialize() {
        reasonCB.getItems().addAll("Locked Gate", "Customer Not Home", "Meter Blocked", "Dangerous Area");
        customerIdTC.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        meterNumberTC.setCellValueFactory(new PropertyValueFactory<>("meterNumber"));
        visitDateTC.setCellValueFactory(new PropertyValueFactory<>("visitDate"));
        reasonTC.setCellValueFactory(new PropertyValueFactory<>("reason"));
        remarksTC.setCellValueFactory(new PropertyValueFactory<>("remarks"));
    }

    @javafx.fxml.FXML
    public void showInaccesibleMeterVisitOA(ActionEvent actionEvent) {
        if (customerIdTF.getText().isEmpty() || meterNumberTF.getText().isEmpty() || visitDateDP.getValue() == null
                || reasonCB.getValue() == null || remarksTF.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please complete all required fields");
            alert.show();
            return;
        }

        inaccessibleVisit newVisit = new inaccessibleVisit(customerIdTF.getText(), meterNumberTF.getText(),
                visitDateDP.getValue().toString(), reasonCB.getValue(), remarksTF.getText());

        for (inaccessibleVisit oldVisit : recordInaccesibleMeterVisitTV.getItems()) {
            if (oldVisit.isSame(newVisit)) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("This visit is already added");
                alert.show();
                return;
            }
        }

        recordInaccesibleMeterVisitTV.getItems().add(newVisit);
    }
}