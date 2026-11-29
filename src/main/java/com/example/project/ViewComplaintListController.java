package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;

import javax.swing.table.TableColumn;

public class ViewComplaintListController {
    @javafx.fxml.FXML
    private TableColumn statusTableColumn;
    @javafx.fxml.FXML
    private ComboBox selectcategoryComboBox;
    @javafx.fxml.FXML
    private TableColumn customerIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn complaintIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn subjectTableColumn;
    @javafx.fxml.FXML
    private TableColumn categoryTableColumn;

    @javafx.fxml.FXML
    public void viewOnAction(ActionEvent actionEvent) {
    }
}
