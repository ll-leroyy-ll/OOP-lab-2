package com.example.videolibrarysystem;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MainMenu extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Title
        Text title = new Text("Movie Library System");
        title.setStyle("-fx-font: normal bold 24px 'serif';");

        // 2. Create the Buttons
        Button btnCustomers = new Button("Customers");
        Button btnMovies = new Button("Movies");
        Button btnRentals = new Button("Rentals");

        // 3. Style the Buttons
        String buttonStyle = "-fx-background-color: darkslateblue; -fx-text-fill: white; " +
                "-fx-font-size: 13pt; -fx-font-weight: bold; -fx-pref-width: 200px;";
        btnCustomers.setStyle(buttonStyle);
        btnMovies.setStyle(buttonStyle);
        btnRentals.setStyle(buttonStyle);

        // 4. Button Actions — each opens its own window
        btnCustomers.setOnAction(e -> {
            Stage customerStage = new Stage();
            new Customer().start(customerStage);
        });

        btnMovies.setOnAction(e -> {
            Stage movieStage = new Stage();
            new Movies().start(movieStage);
        });

        btnRentals.setOnAction(e -> {
            Stage rentalStage = new Stage();
            new Rentals().start(rentalStage);
        });

        // 5. Layout
        VBox vbox = new VBox(20, title, btnCustomers, btnMovies, btnRentals);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(40));
        vbox.setStyle("-fx-background-color: BEIGE;");

        // 6. Show the Main Menu
        Scene scene = new Scene(vbox, 400, 300);
        stage.setTitle("Movie Library System - Main Menu");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}