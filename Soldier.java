import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Soldier extends Piece {
    
    public Soldier(int row, int col, int player) {
        super(row, col, player);
    }
    
    public String getSymbol() {
        return "S";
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
        
        // can only move 1 space forward, but can also move sideways after crossing the "river"
        
        // red
        if (player == 0) {
            // before river
            if (row >= 5) {
                return moveX == 0 && moveY == -1;
            }
            // after river (can also move to the side)
            if (row <= 4) {
                return (moveX == 0 && moveY == -1) || (moveY == 0 && Math.abs(moveX) == 1);
            }
        }
        
        // black 
        if (player == 1) {
            if (row <= 4) {
                return moveX == 0 && moveY == 1;
            }
            
            if (row >= 5) {
                return (moveX == 0 && moveY == 1) || (moveY == 0 && Math.abs(moveX) == 1);
            }
        }
        
        return false;
    }
    
}