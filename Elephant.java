/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Elephant extends Piece {
    
    public Elephant(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "E";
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
        
        int moveX = newCol - col;
        int moveY = newRow - row;
        
        // can only move exactly 2 spaces diagonal
        if (Math.abs(moveX) != 2 || Math.abs(moveY) != 2) {
            return false;
        }
        
        // can't move past river
        if (player == 0 && newRow < 5) {
            return false;
        }
        if (player == 1 && newRow > 4) {
            return false;
        }
        
        // checks if there is a piece in the way (cannot jump)
        int midRow = row + (moveY / 2);
        int midCol = col + (moveX / 2);
        if (grid[midRow][midCol] != null) {
            return false;
        }
        
        return true;
    }
    
}