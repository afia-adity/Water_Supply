package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewCustomerBillController {
    @javafx.fxml.FXML
    private TextField customerIDTextField;
    @javafx.fxml.FXML
    private TableColumn customerIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn billamountTableField;
    @javafx.fxml.FXML
    private TableColumn billingmonthTableField;
    @javafx.fxml.FXML
    private TableColumn paymentstatusTableColumn;
    @javafx.fxml.FXML
    private TableColumn duedateTableColumn;

    @javafx.fxml.FXML
    public void clearOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewbilldetailsOnAction(ActionEvent actionEvent) {
    }
}
