module com.example.sodokugame {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sodokugame to javafx.fxml;
    opens com.example.sodokugame.controller to javafx.fxml;
    exports com.example.sodokugame;
}