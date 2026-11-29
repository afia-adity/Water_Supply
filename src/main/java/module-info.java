module com.example.project {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.project to javafx.fxml;
    exports com.example.project;
    exports com.example.project.meterReader;
    opens com.example.project.meterReader to javafx.fxml;
}