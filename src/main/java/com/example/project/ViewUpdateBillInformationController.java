package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ViewUpdateBillInformationController {
    @javafx.fxml.FXML
    private TextField customerIDTextField;
    @javafx.fxml.FXML
    private TextArea updateInformationTextArea;
    @javafx.fxml.FXML
    private TextField billAmountTextField;
    @javafx.fxml.FXML
    private TextField billIDTextField;
    @javafx.fxml.FXML
    private ComboBox paymentStatusComboBox;
    @javafx.fxml.FXML
    private DatePicker dueDateDatePicker;
    @javafx.fxml.FXML
    private TextField billingMonthTextField;

    @javafx.fxml.FXML
    public void clearOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void SearchOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void saveupdateOnAction(ActionEvent actionEvent) {
    }
}
