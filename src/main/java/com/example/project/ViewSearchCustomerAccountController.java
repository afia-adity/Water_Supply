package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewSearchCustomerAccountController {
    @javafx.fxml.FXML
    private TableColumn customerNameTableColumn;
    @javafx.fxml.FXML
    private TableColumn phoneNumberTableColumn;
    @javafx.fxml.FXML
    private TextField EnterCustomerIDTextField;
    @javafx.fxml.FXML
    private TableColumn AdressTableColumn;
    @javafx.fxml.FXML
    private TableColumn CustomerIDTableColumn;
    @javafx.fxml.FXML
    private TableView customerTableView;

    @javafx.fxml.FXML
    public void SearchOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void CleanOnAction(ActionEvent actionEvent) {
    }
}
