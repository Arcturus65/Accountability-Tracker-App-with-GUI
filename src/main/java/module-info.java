module com.example.accountabilitytrackergui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.accountabilitytrackergui to javafx.fxml;
    exports com.example.accountabilitytrackergui;
}