import javafx.scene.canvas.Canvas;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import javax.swing.*;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.function.Consumer;

public class CanvasExample extends Application {
    private Color color;
    private Consumer<MouseEvent> elementDraw;

    @Override
    public void start(Stage stage) {
        Button button1 = new Button("Color");    // Dark green -> dark blue -> dark red
        Button button2 = new Button("Element");  // Circle -> Rectangle -> Oval
        Canvas canvas = new Canvas(200, 200);
        color = Color.RED;
        GraphicsContext gc = canvas.getGraphicsContext2D();

        Deque<Consumer<MouseEvent>> drawers = createDrawers(gc); // Double-ended queue (take first, and place it last)
        elementDraw = drawers.getFirst(); // Pick the first drawing method (circle)

        gc.setFill(color);
        gc.fillOval(10, 10, 30, 30);

        gc.moveTo(0, 0);
        gc.lineTo(20, 20);
        gc.stroke();        // this is needed to actually draw the line

        TilePane layout = new TilePane();
        layout.getChildren().add(canvas);
        layout.getChildren().add(button1);
        layout.getChildren().add(button2);

        canvas.setFocusTraversable(true);
        canvas.setOnKeyPressed(event -> {
            KeyCode keyCode = event.getCode();
            System.out.println("Key pressed: " + keyCode);
        });

        canvas.setOnMouseMoved(event -> {
            double x = event.getX();
            double y = event.getY();
            System.out.println("Mouse moved to (" + x + ", " + y + ")");
        });

        canvas.setOnMouseClicked(event -> elementDraw.accept(event));

        button1.setOnAction(event -> {
            if (color.equals(Color.DARKGREEN)) {
                color = Color.DARKRED;
            } else if (color.equals(Color.DARKRED)) {
                color = Color.DARKBLUE;
            } else if (color.equals(Color.DARKBLUE)) {
                color = Color.DARKGREEN;
            } else {
                color = Color.DARKGREEN;
            }
            gc.setFill(color);
        });

        button2.setOnAction(event -> {
            drawers.addLast(drawers.removeFirst());
            elementDraw = drawers.getFirst();
        });

        Scene scene = new Scene(layout);
        stage.setScene(scene);
        stage.show();
    }

    /** Method for creating the drawing methods. it's easy to add a new one to the circulation.
     *
     * @param gc GraphicsContext to draw on.
     * @return
     */
    private static Deque<Consumer<MouseEvent>> createDrawers(GraphicsContext gc) {
        return new ArrayDeque<>(Arrays.asList(
                e -> gc.fillOval(e.getX(), e.getY(), 20, 20),
                e -> gc.fillRoundRect(e.getX(), e.getY(), 20, 20, 2, 2),
                e -> gc.fillOval(e.getX(), e.getY(), 30, 15),
                e -> gc.fillText("1", e.getX(), e.getY())
        ));
    }
}
