
/*
 * Name: Natalia
 * Date: November 29, 2026
 * Assignment: Module 7 Programming Assignment
 * Description: Displays four circles using an external CSS stylesheet.
 * The first two circles are white with black outlines.
 * The third circle is red, and the fourth circle is green.
 */

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Exercise31_01 extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create the first white circle with a CSS class.
        Circle circle1 = new Circle(25);
        circle1.getStyleClass().add("white-circle");

        // Create the second white circle with the same CSS class.
        Circle circle2 = new Circle(25);
        circle2.getStyleClass().add("white-circle");

        // Create the third circle using its CSS ID.
        Circle circle3 = new Circle(25);
        circle3.setId("red-circle");

        // Create the fourth circle using its CSS ID.
        Circle circle4 = new Circle(25);
        circle4.setId("green-circle");

        // Place the first circle inside a tall bordered box
        // to match the example image.
        StackPane firstBox = new StackPane(circle1);
        firstBox.setPrefSize(56, 200);
        firstBox.setStyle("-fx-border-color: black; -fx-border-width: 4;");

        // Place all four circles horizontally.
        HBox root = new HBox(8);
        root.setAlignment(javafx.geometry.Pos.CENTER);
        root.getChildren().addAll(firstBox, circle2, circle3, circle4);

        // Create the scene and connect the external CSS file.
        Scene scene = new Scene(root, 450, 220);
        scene.getStylesheets().add(
            getClass().getResource("mystyle.css").toExternalForm()
        );

        // Apply CSS before checking the circle styles.
        root.applyCss();

        // Run tests to make sure the CSS styles work correctly.
        testCircleStyles(circle1, circle2, circle3, circle4);

        // Set up and display the JavaFX window.
        primaryStage.setTitle("Exercise31_01");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // This method checks that all four circles have the correct styles.
    public static void testCircleStyles(
            Circle circle1, Circle circle2,
            Circle circle3, Circle circle4) {

        // Verify that the first two circles are white with black outlines.
        if (!Color.WHITE.equals(circle1.getFill()) ||
            !Color.BLACK.equals(circle1.getStroke())) {
            throw new AssertionError("First circle test failed.");
        }

        if (!Color.WHITE.equals(circle2.getFill()) ||
            !Color.BLACK.equals(circle2.getStroke())) {
            throw new AssertionError("Second circle test failed.");
        }

        // Verify that the third circle is red.
        if (!Color.RED.equals(circle3.getFill())) {
            throw new AssertionError("Third circle test failed.");
        }

        // Verify that the fourth circle is green.
        if (!Color.GREEN.equals(circle4.getFill())) {
            throw new AssertionError("Fourth circle test failed.");
        }

        // Print a message when every test passes.
        System.out.println("All four circle tests passed!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
