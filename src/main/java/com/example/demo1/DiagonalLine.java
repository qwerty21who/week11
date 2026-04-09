package com.example.demo1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiagonalLine extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Pane pane=new Pane();
        Line line=new Line();
        pane.getChildren().add(line);
        line.setStartX(0);
        line.setStartY(0);
        line.endXProperty().bind(pane.widthProperty());
        line.endYProperty().bind(pane.heightProperty());
        line.setStroke(Color.GREEN);
        line.setStrokeWidth(3);

        Scene scene=new Scene(pane,400,300);
        primaryStage.setTitle("Diagonal_line");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
}
