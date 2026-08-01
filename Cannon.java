/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Cannon extends Piece {
    
    public Cannon(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "C";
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
        
        // destination space, determines whether the piece is capturing or not
        Piece space = grid[newRow][newCol];
        
        // pieces in between current and new space
        int jumped = 0;
        
        // similar movement to chariot, but can only capture by jumping exactly one piece
        // this block is identical to that in the chariot but instead of returning false it increases the number of jumped pieces (if any)
        int direction;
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
                    jumped++;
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
                    jumped++;
                }
            }
        }
        
        // if destination is empty, cannon did not capture and thus cannot have jumped any pieces
        if (space == null && jumped != 0) {
            return false;
        }
        
        // if destination is occupied, cannon must jump over exactly 1 piece to capture 
        if (space != null && jumped != 1) {
            return false;
        }
        
        return true;
    }
    
}