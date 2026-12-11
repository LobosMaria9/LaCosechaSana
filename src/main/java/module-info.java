module com.example.lacosechasana {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.lacosechasana to javafx.fxml;
    opens config;
    exports com.example.lacosechasana;
}