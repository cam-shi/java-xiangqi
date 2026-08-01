/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Horse extends Piece {
    
    public Horse(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "H";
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
        
        // moves in an L shape
        if (!((Math.abs(moveX) == 1 && Math.abs(moveY) == 2) || (Math.abs(moveY) == 1 && Math.abs(moveX) == 2))) {
            return false;
        }
        
        // cannot move if adjacent space in main direction is blocked
        // mostly vertical movement
        if (Math.abs(moveY) == 2) {
            if (grid[row + (moveY / 2)][col] != null) {
                return false;
            }
        }
        // mostly horizontal movement
        if (Math.abs(moveX) == 2) {
            if (grid[row][col + (moveX / 2)] != null) {
                return false;
            }
        }
        
        return true;
    }
    
}