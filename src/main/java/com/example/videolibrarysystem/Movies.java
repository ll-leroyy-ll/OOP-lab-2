package com.example.videolibrarysystem;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Movies extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Create the Labels
        Text textGenre = new Text("Genre:");
        Text textName = new Text("Name:");
        Text textRegistered = new Text("Registered:");

        // 2. Create the Inputs
        ComboBox<String> comboGenre = new ComboBox<>();
        comboGenre.setPrefWidth(250);

        TextField fieldName = new TextField();
        fieldName.setPrefWidth(250);

        ComboBox<String> comboRegistered = new ComboBox<>();
        comboRegistered.setPrefWidth(250);

        // 3. Create the Buttons
        Button btnSave = new Button("Save");
        btnSave.setPrefWidth(250);

        Button btnRemove = new Button("Remove");
        btnRemove.setPrefWidth(250);

        // 4. Set up the GridPane
        GridPane gridPane = new GridPane();
        gridPane.setMinSize(600, 400);
        gridPane.setPadding(new Insets(20, 20, 20, 20));
        gridPane.setVgap(15);
        gridPane.setHgap(15);
        gridPane.setAlignment(Pos.CENTER);

        // 5. Arrange everything in the grid
        // Row 0: Genre
        gridPane.add(textGenre, 0, 0);
        gridPane.add(comboGenre, 1, 0);

        // Row 1: Name
        gridPane.add(textName, 0, 1);
        gridPane.add(fieldName, 1, 1);

        // Row 2: Save Button
        gridPane.add(btnSave, 1, 2);

        // Row 3: Registered
        gridPane.add(textRegistered, 0, 3);
        gridPane.add(comboRegistered, 1, 3);

        // Row 4: Remove Button
        gridPane.add(btnRemove, 1, 4);

        // 6. Apply Styles
        String buttonStyle = "-fx-background-color: darkslateblue; -fx-text-fill: white; -fx-font-size: 13pt; -fx-font-weight: bold;";
        btnSave.setStyle(buttonStyle);
        btnRemove.setStyle(buttonStyle);

        String textStyle = "-fx-font: normal bold 18px 'serif';";
        textGenre.setStyle(textStyle);
        textName.setStyle(textStyle);
        textRegistered.setStyle(textStyle);

        gridPane.setStyle("-fx-background-color: BEIGE;");

        // 7. Prepare and show the stage
        Scene scene = new Scene(gridPane);
        stage.setTitle("Movie Library System - Movies");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}