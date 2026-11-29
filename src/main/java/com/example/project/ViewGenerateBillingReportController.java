package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.layout.AnchorPane;

public class ViewGenerateBillingReportController {
    @javafx.fxml.FXML
    private TreeTableColumn billIDTableColumn;
    @javafx.fxml.FXML
    private DatePicker startingDatePicker;
    @javafx.fxml.FXML
    private DatePicker endingDatePicker;
    @javafx.fxml.FXML
    private Label totalBillsLabel;
    @javafx.fxml.FXML
    private AnchorPane totalPaymentsLabel;
    @javafx.fxml.FXML
    private TreeTableColumn billAmountTableColumn;
    @javafx.fxml.FXML
    private TreeTableColumn CustomerIDTableColumn;
    @javafx.fxml.FXML
    private TreeTableColumn paymentAmountTableColumn;

    @javafx.fxml.FXML
    public void generateReportOnAction(ActionEvent actionEvent) {
    }
}
