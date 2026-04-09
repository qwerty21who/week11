package com.example.demo1;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLIght extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        BorderPane pane=new BorderPane();
    VBox box=new VBox(5);
        box.setAlignment(Pos.CENTER);
    box.setPadding(new Insets(20));
        Circle circle1=new Circle();
        Circle circle2=new Circle();
        Circle circle3=new Circle();

        circle1.setFill(Color.RED);
        circle1.setRadius(30);
        circle1.setStroke(Color.DARKGREY);
        circle1.setStrokeWidth(2);

        circle2.setFill(Color.YELLOW);
        circle2.setRadius(30);
        circle2.setStroke(Color.DARKGREY);
        circle2.setStrokeWidth(2);
        circle2.setOpacity(0.3);

        circle3.setFill(Color.GREEN);
        circle3.setRadius(30);
        circle3.setStroke(Color.DARKGREY);
        circle3.setStrokeWidth(2);
        circle3.setOpacity(0.3);


        Text label = new Text("Stop");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        label.setFill(Color.WHITE);
        box.getChildren().addAll(circle1,circle2,circle3,label);
        pane.setCenter(box);


        Scene scene = new Scene(pane, 300, 300);
        primaryStage.setTitle("Traffic Light");
        scene.setFill(Color.DARKGREY);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
