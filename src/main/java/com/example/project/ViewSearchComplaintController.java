package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewSearchComplaintController {
    @javafx.fxml.FXML
    private TableColumn statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn complainIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn customerIDTableColumn;
    @javafx.fxml.FXML
    private TextField complaintIDTextField;
    @javafx.fxml.FXML
    private TableColumn subjectTableColumn;
    @javafx.fxml.FXML
    private TableColumn categoryTableColumn;

    @javafx.fxml.FXML
    public void searchOnAction(ActionEvent actionEvent) {
    }
}
