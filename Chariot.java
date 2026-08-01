/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Chariot extends Piece {
    
    public Chariot(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "R";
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
        
        // can only move in a straight line
        if (row != newRow && col != newCol) {
            return false;
        }
        
        // variable for direction it moves (up, down, left or right)
        int direction;
        
        // checks if the path between its current position and the destination is empty (cannot jump over pieces)
        // vertical movement
        if (col == newCol) {
            // moving up or down
            if (newRow > row) {
                direction = 1;
            } else {
                direction = -1;
            }
            
            for (int r = row + direction; r != newRow; r += direction) {
                if (grid[r][col] != null) {
                    return false;
                }
            }
        }
        // horizontal movement
        if (row == newRow) {
            // moving left or right
            if (newCol > col) {
                direction = 1;
            } else {
                direction = -1;
            }
            
            for (int c = col + direction; c != newCol; c += direction) {
                if (grid[row][c] != null) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
}