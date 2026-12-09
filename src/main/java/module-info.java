module com.example.lacosechasana {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lacosechasana to javafx.fxml;
    exports com.example.lacosechasana;
}