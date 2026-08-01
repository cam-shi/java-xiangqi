/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Advisor extends Piece {
    
    public Advisor(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "A";
    }
    
    public boolean isLegalMove(Piece[][] grid, int newRow, int newCol) {
        
        // cannot move to current square
        if (row == newRow && col == newCol) {
            return false;
        }
        
        // cannot capture own piece
        if (grid[newRow][newCol] != null && grid[newRow][newCol].player == player) {
            return false;
        }
        
        int moveX = Math.abs(newCol - col);
        int moveY = Math.abs(newRow - row);
        
        // can't move outside of own palace
        if ((newCol < 3 || newCol > 5) || ((player == 0 && newRow < 7) || (player == 1 && newRow > 2))) {
            return false;
        }
        
        // can only move in diaconal
        return moveX == 1 && moveY == 1;
    }
}