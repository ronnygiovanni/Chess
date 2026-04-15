package ca.pragmaticcoding.beginners.part1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Board extends Application {

    private GridPane gridPane;
    private Logic logic;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Scene scene = new Scene(createContents());
        primaryStage.setTitle("Checkerboard with Pawn");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Region createContents() {
        gridPane = new GridPane();
        int size = 60; // Slightly larger for easier clicking

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // StackPane allows us to place pieces on top of squares
                StackPane cell = new StackPane();
                
                Rectangle square = new Rectangle(size, size);
                if ((row + col) % 2 == 0) {
                    square.setFill(Color.WHITE);
                } else {
                    square.setFill(Color.BLACK);
                }
                
                cell.getChildren().add(square);

                gridPane.add(cell, col, row);
            }
        }

        // Initialize Logic after adding all cells to the board
        logic = new Logic(gridPane);
        
        return gridPane;
    }
}
