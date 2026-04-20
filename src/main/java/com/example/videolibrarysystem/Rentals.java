package com.example.videolibrarysystem;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Rentals extends Application {
    @Override
    public void start(Stage stage) {
        // 1. Create the Labels
        Text textCustomer = new Text("Customer:");
        Text textGenre = new Text("Genre:");
        Text textMovies = new Text("Movies:");
        Text textBorrowed = new Text("Borrowed:");
        Text textReturned = new Text("Returned:");

        // 2. Create the Inputs (All ComboBoxes this time)
        ComboBox<String> comboCustomer = new ComboBox<>();
        comboCustomer.setPrefWidth(250);

        ComboBox<String> comboGenre = new ComboBox<>();
        comboGenre.setPrefWidth(250);

        ComboBox<String> comboMovies = new ComboBox<>();
        comboMovies.setPrefWidth(250);

        ComboBox<String> comboBorrowed = new ComboBox<>();
        comboBorrowed.setPrefWidth(250);

        ComboBox<String> comboReturned = new ComboBox<>();
        comboReturned.setPrefWidth(250);

        // 3. Create the Buttons
        Button btnSave = new Button("Save");
        btnSave.setPrefWidth(250); // Stretching the button to match the dropdowns

        Button btnReturn = new Button("Return");
        btnReturn.setPrefWidth(250);

        // 4. Set up the GridPane
        GridPane gridPane = new GridPane();
        gridPane.setMinSize(600, 500); // Made it slightly taller to fit everything
        gridPane.setPadding(new Insets(20, 20, 20, 20));
        gridPane.setVgap(15);
        gridPane.setHgap(15);
        gridPane.setAlignment(Pos.CENTER);

        // 5. Arrange everything in the grid
        // Row 0: Customer
        gridPane.add(textCustomer, 0, 0);
        gridPane.add(comboCustomer, 1, 0);

        // Row 1: Genre
        gridPane.add(textGenre, 0, 1);
        gridPane.add(comboGenre, 1, 1);

        // Row 2: Movies
        gridPane.add(textMovies, 0, 2);
        gridPane.add(comboMovies, 1, 2);

        // Row 3: Save Button (Placed in column 1, under the dropdowns)
        gridPane.add(btnSave, 1, 3);

        // Row 4: Borrowed
        gridPane.add(textBorrowed, 0, 4);
        gridPane.add(comboBorrowed, 1, 4);

        // Row 5: Return Button
        gridPane.add(btnReturn, 1, 5);

        // Row 6: Returned
        gridPane.add(textReturned, 0, 6);
        gridPane.add(comboReturned, 1, 6);

        // 6. Apply Styles
        String buttonStyle = "-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size: 13pt; -fx-font-weight: bold;";
        btnSave.setStyle(buttonStyle);
        btnReturn.setStyle(buttonStyle);

        String textStyle = "-fx-font: normal bold 18px 'serif';";
        textCustomer.setStyle(textStyle);
        textGenre.setStyle(textStyle);
        textMovies.setStyle(textStyle);
        textBorrowed.setStyle(textStyle);
        textReturned.setStyle(textStyle);

        gridPane.setStyle("-fx-background-color: BEIGE;");

        // 7. Prepare and show the stage
        Scene scene = new Scene(gridPane);
        stage.setTitle("Movie Library System - Rentals");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}