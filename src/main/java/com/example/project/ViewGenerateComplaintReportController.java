package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;

import javax.swing.table.TableColumn;

public class ViewGenerateComplaintReportController {
    @javafx.fxml.FXML
    private TableColumn complaintTableColumn;
    @javafx.fxml.FXML
    private TableColumn complaintIDTableColumn;
    @javafx.fxml.FXML
    private TableColumn customerTableColumn;
    @javafx.fxml.FXML
    private TableColumn DateTableColumn;
    @javafx.fxml.FXML
    private DatePicker FromDatePicker;
    @javafx.fxml.FXML
    private DatePicker ToDatePicker;

    @javafx.fxml.FXML
    public void generatereportOnAction(ActionEvent actionEvent) {
    }
}
