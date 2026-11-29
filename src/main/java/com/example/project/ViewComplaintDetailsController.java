package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import javax.swing.table.TableColumn;

public class ViewComplaintDetailsController {
    @javafx.fxml.FXML
    private TableColumn statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn customerIDTableColumn;
    @javafx.fxml.FXML
    private TextField complaintIDTextField;
    @javafx.fxml.FXML
    private TextField customerNameTextField;
    @javafx.fxml.FXML
    private TableColumn complaintIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn subjectTableColumn;
    @javafx.fxml.FXML
    private TextField subjectTextField;
    @javafx.fxml.FXML
    private DatePicker complaintDatePicker;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TextArea completecomplaintdetailsTextArea;

    @javafx.fxml.FXML
    public void viewDetailsOnAction(ActionEvent actionEvent) {
    }
}
