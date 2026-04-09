package com.example.demo1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class ProfileCard extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        HBox hbox = new HBox();
        hbox.setPadding(new Insets(12));
        hbox.setAlignment(Pos.CENTER);

        Text label = new Text("Abbos");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        hbox.getChildren().add(label);

        GridPane centerGrid = new GridPane();
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);
        centerGrid.setPadding(new Insets(20));
        centerGrid.setAlignment(Pos.CENTER);

        Label deptLabel = new Label("Department:");
        Label deptValue = new Label("Computer Science");

        Label yearLabel = new Label("Year:");
        Label yearValue = new Label("2");

        Label gpaLabel = new Label("GPA:");
        Label gpaValue = new Label("3.8");

        centerGrid.add(deptLabel, 0, 0);
        centerGrid.add(deptValue, 1, 0);

        centerGrid.add(yearLabel, 0, 1);
        centerGrid.add(yearValue, 1, 1);

        centerGrid.add(gpaLabel, 0, 2);
        centerGrid.add(gpaValue, 1, 2);

        Label name = new Label("New Uzbekistan University");
        name.setStyle("-fx-font-size: 13;");

        VBox wrapper = new VBox(15);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.getChildren().addAll(hbox, centerGrid, name);

        root.setCenter(wrapper);

        Scene scene = new Scene(root, 400, 250);
        primaryStage.setTitle("Student Card");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
