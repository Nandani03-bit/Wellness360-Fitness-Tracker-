module com.wellness360 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;

    opens com.wellness360 to javafx.fxml;
    opens com.wellness360.controllers to javafx.fxml;
    opens com.wellness360.model to javafx.fxml;
    opens com.wellness360.dao to javafx.fxml;
    exports com.wellness360;
}