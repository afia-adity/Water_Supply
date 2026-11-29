package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewCoustomerInformationController {
    @javafx.fxml.FXML
    private TextField phoneNumberTextField;
    @javafx.fxml.FXML
    private TableColumn customerNameTableColumn;
    @javafx.fxml.FXML
    private TextField CustomerNameTextField;
    @javafx.fxml.FXML
    private TableColumn customerIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn addressTableColumn;
    @javafx.fxml.FXML
    private TableColumn phoneNumberTableColumn;
    @javafx.fxml.FXML
    private TextField CustomerIDTextField;
    @javafx.fxml.FXML
    private ComboBox addressComboBox;
    @javafx.fxml.FXML
    private TableView customerTableView;

    @javafx.fxml.FXML
    public void SearchOnAction(ActionEvent actionEvent) {
    }
}
