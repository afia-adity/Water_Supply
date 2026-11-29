package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewPaymentHistoryController {
    @javafx.fxml.FXML
    private TextField customerIDTextField;
    @javafx.fxml.FXML
    private TableColumn paymentStatusTableColumn;
    @javafx.fxml.FXML
    private TableColumn paymentDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn paymentAmountTableColumn;

    @javafx.fxml.FXML
    public void searchOnAction(ActionEvent actionEvent) {
    }
}
