package ca.pragmaticcoding.beginners.part1;

import javafx.scene.shape.Circle;

public class Pawn {

    private String color;
    private int pawnCol;
    private int pawnRow;
    private Circle node;

    public Pawn(String color, int pawnCol, int pawnRow){
        this.color = color;
        this.pawnCol = pawnCol;
        this.pawnRow = pawnRow;
    }

    public String getColor(){
        return color;
    }
    public int getPawnCol(){
        return pawnCol;
    }
    public int getPawnRow(){
        return pawnRow;
    }

    public void setPawnCol(int pawnCol){
        this.pawnCol = pawnCol;
    }
    public void setPawnRow(int pawnRow){
        this.pawnRow = pawnRow;
    }
    public Circle getNode() {
        return node;
    }
    public void setNode(Circle node) {
        this.node = node;
    }
}
