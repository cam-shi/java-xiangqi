/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public abstract class Piece {
    
    public int row;
    public int col;
    public int player;
    
    public Piece(int row, int col, int player) {
        this.row = row;
        this.col = col;
        this.player = player;
    }
    
    // the symbol on the peice
    public abstract String getSymbol();
    
    // checks if the move is legal
    public abstract boolean isLegalMove(Piece[][] grid, int newRow, int newCol);
    
}