module com.example.videolibrarysystem {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.videolibrarysystem to javafx.fxml;
    exports com.example.videolibrarysystem;
}