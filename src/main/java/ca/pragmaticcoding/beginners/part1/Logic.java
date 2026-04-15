package ca.pragmaticcoding.beginners.part1;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.Node;
import java.util.ArrayList;
import java.util.List;

public class Logic {

    private GridPane gridPane;
    private List<Pawn> pawns;
    private boolean ifMoved = false;

    public Logic(GridPane gridPane) {
        this.gridPane = gridPane;
        this.pawns = new ArrayList<>();

        // Add 8 pawns to row 6, spreading them across columns 0 to 7
        for (int col = 0; col < 8; col++) {
            Pawn pawn = new Pawn("RED", col, 6);
            pawn.setNode(new Circle(20, Color.RED));
            pawns.add(pawn);
            updatePawnPosition(pawn);
        }

        // Add click listeners to all squares
        addClickListeners();
    }

    private void addClickListeners() {
        for (Node node : gridPane.getChildren()) {
            if (node instanceof StackPane) {
                StackPane cell = (StackPane) node;
                
                Integer row = GridPane.getRowIndex(node);
                Integer col = GridPane.getColumnIndex(node);
                
                if (row != null && col != null) {
                    final int r = row;
                    final int c = col;
                    cell.setOnMouseClicked(event -> handleSquareClick(r, c));
                }
            }
        }
    }

    public void handleSquareClick(int clickedRow, int clickedCol) {
        // Logic for moving 1 square forward.
        // Look for a pawn directly behind the clicked square and ensure destination is empty.
        Pawn thisPawn = getPawnAt(clickedRow, clickedCol);
        Pawn movingPawn = getPawnAt(clickedRow - 1, clickedCol);
        Pawn blockingPawn = getPawnAt(clickedRow, clickedCol);

        if (movingPawn != null && blockingPawn == null && thisPawn != null) {

            // Remove moving pawn from its old cell
            StackPane oldCell = getCell(thisPawn.getPawnRow(), thisPawn.getPawnCol());
            if (oldCell != null) {
                oldCell.getChildren().remove(thisPawn.getNode());
            }

            // Update position
            movingPawn.setPawnRow(clickedRow);
            movingPawn.setPawnCol(clickedCol);

            // Add pawn to the new cell
            updatePawnPosition(movingPawn);
        } else {
            System.out.println("Invalid move! No pawn can move here, or the square is blocked.");
        }
    }

    private Pawn getPawnAt(int row, int col) {
        for (Pawn pawn : pawns) {
            if (pawn.getPawnRow() == row && pawn.getPawnCol() == col) {
                return pawn;
            }
        }
        return null;
    }

    private void updatePawnPosition(Pawn pawn) {
        StackPane newCell = getCell(pawn.getPawnRow(), pawn.getPawnCol());
        if (newCell != null && !newCell.getChildren().contains(pawn.getNode())) {
            newCell.getChildren().add(pawn.getNode());
        }
    }

    private StackPane getCell(int row, int col) {
        for (javafx.scene.Node node : gridPane.getChildren()) {
            // Check if node matches the given row and column
            Integer r = GridPane.getRowIndex(node);
            Integer c = GridPane.getColumnIndex(node);
            
            if (r != null && c != null && r == row && c == col) {
                return (StackPane) node;
            }
        }
        return null;
    }
}
