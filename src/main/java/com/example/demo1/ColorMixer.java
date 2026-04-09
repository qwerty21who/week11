package com.example.demo1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ColorMixer extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

        double r = 0.13;
        double g = 0.20;
        double b = 0.50;

        Rectangle rect = new Rectangle(200, 200);
        rect.setFill(new Color(r, g, b, 1));

        Text rText = new Text("R: " + String.format("%.2f", r));
        Text gText = new Text("G: " + String.format("%.2f", g));
        Text bText = new Text("B: " + String.format("%.2f", b));

        String hex = String.format("#%02X%02X%02X",
                (int)(r * 255),
                (int)(g * 255),
                (int)(b * 255));

        Text hexText = new Text(hex);
        hexText.setFont(Font.font("Arial", FontWeight.BOLD, 16));


        VBox root = new VBox(8);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(rect, rText, gText, bText, hexText);

        Scene scene = new Scene(root, 300, 400);
        primaryStage.setTitle("Color Mixer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
