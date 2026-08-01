/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
	
	// main elements
	public static JFrame frame = new JFrame();
	public static Board board = new Board();
	public static Menu menu = new Menu();
	
    /**
     * Chinese Chess
     *
     * @param args the command line arguments
     * @return void
     */
    public static void main(String[] args) {
        
        frame.getContentPane().setBackground(new Color(150, 50, 0));
        frame.setSize(600, 440);
        
        board.setBounds(0, 0, 400, 440);
        frame.add(board);
        
        menu.setBounds(400, 0, 200, 440);
        frame.add(menu);
        
        frame.setLayout(null);
        frame.setVisible(true);
        
    }
    
}





//