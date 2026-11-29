package com.example.project;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;

import javax.swing.table.TableColumn;

public class DeleteComplaintRecordController {
    @javafx.fxml.FXML
    private TableColumn complaintDateTableColumn;
    @javafx.fxml.FXML
    private TableColumn complaintTableColumn;
    @javafx.fxml.FXML
    private TableColumn complaintIDTableColumn;
    @javafx.fxml.FXML
    private ComboBox selectcpmplaintIDComboBox;
    @javafx.fxml.FXML
    private TableColumn customerTableColumn;

    @javafx.fxml.FXML
    public void deleteOnAction(ActionEvent actionEvent) {
    }
}
