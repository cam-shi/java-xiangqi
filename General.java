/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class General extends Piece {
    
    public General(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "G";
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
        
        // Code for Flying General rule (Generals cannot face each other on open file)
        Piece space = grid[newRow][newCol];
        
        if (space instanceof General) {
            // must be on same file (column)
            if (col != newCol) {
                return false;
            }
            
            // borrowed code from Chariot/Cannon to check if file is empty
            int direction;
            
            if (newRow > row) {
                direction = 1;
            } else {
                direction = -1;
            }
            
            // loop through column to see if theres any intervening peices
            for (int r = row + direction; r != newRow; r += direction) {
                if (grid[r][col] != null) {
                    return false;
                }
            }
            
            return true;
        }
        
        int moveX = Math.abs(newCol - col);
        int moveY = Math.abs(newRow - row);
        
        // can't move outside of own palace
        if ((newCol < 3 || newCol > 5) || ((player == 0 && newRow < 7) || (player == 1 && newRow > 2))) {
            return false;
        }
        
        // moves 1 space horizontally or vertically (no diagonal)
        return (moveX == 1 && moveY == 0) || (moveX == 0 && moveY == 1);
        
    }
}