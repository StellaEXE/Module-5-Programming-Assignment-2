import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ChangeCircleColor extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Create a Pane to hold the circle
        Pane pane = new Pane();

        // Create a Circle
        Circle circle = new Circle(150, 150, 50); // Center (150, 150), radius 50
        circle.setFill(Color.WHITE); // Initial color is white
        circle.setStroke(Color.BLACK); // Outline color

        // Add the circle to the pane
        pane.getChildren().add(circle);

        // Set event handlers for mouse press and release
        circle.setOnMousePressed(e -> {
            circle.setFill(Color.BLACK); // Change color to black on mouse press
        });

        circle.setOnMouseReleased(e -> {
            circle.setFill(Color.WHITE); // Change color to white on mouse release
        });

        // Create a Scene and set it on the Stage
        Scene scene = new Scene(pane, 300, 300); // Scene size 300x300
        primaryStage.setTitle("Change Circle Color");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}