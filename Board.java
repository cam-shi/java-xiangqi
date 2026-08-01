/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Board extends JPanel{
    
    // Constants
    public final int TILE_SIZE = 40;
    
    // Board data
    public Piece[][] grid = new Piece[10][9]; //[y][x] 10 rows, 9 cols
    public Piece selectedPiece = null;
    public int player = 0;
    public boolean flipped = false;
    public boolean gameOver = false;
    
    // Swimg elements
    public JLabel turnText = new JLabel("Playing: BKUE");
    public JButton rematchButton = new JButton("Rematch!");
    
    // storing last/current position for move highligting
    public int initialRow = -67;
    public int initialCol = -67;
    
    public int finalRow = -67;
    public int finalCol = -67;
    
    public Board() {
        // bg colour
        setBackground(new Color(210, 100, 0));
        setLayout(null);
        
        // turn text
        turnText.setBounds(10, 418, 200, 20);
        turnText.setFont(new Font("Serif", Font.BOLD, 12));
        add(turnText);
        
        // restart button that shows up when game ends
        rematchButton.setBounds(293, 418, 100, 20);
        rematchButton.setBackground(new Color(240, 170, 40));
        rematchButton.setForeground(Color.black);
        rematchButton.setFont(new Font("Serif", Font.BOLD, 12));
        add(rematchButton);
        
        // reset all board variables and pieces to a Fresh New Board!
        rematchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                player = 0;
                grid = new Piece[10][9];
                selectedPiece = null;
                flipped = false;
                gameOver = false;
                initialRow = -67;
                initialCol = -67;
                finalRow = -67;
                finalCol = -67;
                
                setupBoard();
                repaint();
            }
            
        });
        
        // Board interaction
        addMouseListener(new MouseAdapter() {
            
            public void mousePressed(MouseEvent e) {
                // gets your mouse position that corresponds to the spot on the grid you clicked
                int x = (e.getX() - 20) / 40;
                int y = (e.getY() - 20) / 40;
                
                // inverts if board is rotated
                if (flipped) {
                    x = 8 - x;
                    y = 9 - y;
                }
                
                // doesn't take clicks outside of the board
                if (x < 0 || x > 8 || y < 0 || y > 9) {
                    return;
                }
                //System.out.println(x + ", " + y);
                
                // Moving and capturing
                Piece selectedSpace = grid[y][x];
                // selecting piece
                if (selectedPiece == null || selectedPiece.player == player) {
                    if (selectedSpace != null && selectedSpace.player == player)  {
                        selectedPiece = selectedSpace;
                        //System.out.println("Selectar!");
                    }
                }
                // moving/capturing
                if (selectedSpace == null || selectedSpace.player != player) {
                    if (selectedPiece != null) {
                        if (selectedPiece.isLegalMove(grid, y, x) && isSafeMove(selectedPiece, y, x)) {
                            movePiece(selectedPiece, y, x);
                            selectedPiece = null;
                            
                            rotateBoard();
                        }
                    }
                }
                repaint();
            }
        });
        
        // board setup
        setupBoard();
        
    }
    
    // Places the Pieces onto the Board in their starting locations
    public void setupBoard() {
        // Red
        
        grid[9][4] = new General(9, 4, 0);
        grid[9][3] = new Advisor(9, 3, 0);
        grid[9][5] = new Advisor(9, 5, 0);
        grid[9][2] = new Elephant(9, 2, 0);
        grid[9][6] = new Elephant(9, 6, 0);
        grid[9][1] = new Horse(9, 1, 0);
        grid[9][7] = new Horse(9, 7, 0);
        grid[9][0] = new Chariot(9, 0, 0);
        grid[9][8] = new Chariot(9, 8, 0);
        grid[6][0] = new Soldier(6, 0, 0);
        grid[6][2] = new Soldier(6, 2, 0);
        grid[6][4] = new Soldier(6, 4, 0);
        grid[6][6] = new Soldier(6, 6, 0);
        grid[6][8] = new Soldier(6, 8, 0);
        grid[7][1] = new Cannon(7, 1, 0);
        grid[7][7] = new Cannon(7, 7, 0);
        
        // Black
        grid[0][4] = new General(0, 4, 1);
        grid[0][3] = new Advisor(0, 3, 1);
        grid[0][5] = new Advisor(0, 5, 1);
        grid[0][2] = new Elephant(0, 2, 1);
        grid[0][6] = new Elephant(0, 6, 1);
        grid[0][1] = new Horse(0, 1, 1);
        grid[0][7] = new Horse(0, 7, 1);
        grid[0][0] = new Chariot(0, 0, 1);
        grid[0][8] = new Chariot(0, 8, 1);
        grid[3][0] = new Soldier(3, 0, 1);
        grid[3][2] = new Soldier(3, 2, 1);
        grid[3][4] = new Soldier(3, 4, 1);
        grid[3][6] = new Soldier(3, 6, 1);
        grid[3][8] = new Soldier(3, 8, 1);
        grid[2][1] = new Cannon(2, 1, 1);
        grid[2][7] = new Cannon(2, 7, 1);
        
        /*
        // Easy checkmate setup 
        grid[9][4] = new General(9, 4, 0);
        grid[4][3] = new Soldier(4, 3, 0);
        grid[8][4] = new Cannon(8, 4, 0);
        grid[3][5] = new Chariot(3, 5, 0);
        grid[3][3] = new Chariot(3, 3, 0);

        grid[0][4] = new General(0, 4, 1);
        grid[0][0] = new Chariot(0, 0, 1);
        */
        /*
        // Easy "stalemate" setup (checkmate in Xiangqi rules) 
        grid[9][4] = new General(9, 4, 0);
        grid[4][3] = new Soldier(4, 3, 0);
        grid[8][4] = new Cannon(8, 4, 0);
        grid[3][3] = new Chariot(3, 3, 0);
        grid[1][0] = new Chariot(1, 0, 0);
        
        grid[0][5] = new General(0, 5, 1);
        //grid[0][1] = new Horse(0, 1, 1);
        */
    }
    
    
    // this allows line drawing by overriding the jpanel's paintComponent method
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // drawing board visuals
        drawBoard(g);
        drawPieces(g);
        
        highlightLegalMoves(g);
        highlightMove(g);
    }
    
    // Drawing the board lines
    public void drawBoard(Graphics g) {
        
        // grid background (rectangle) + colour
        g.setColor(new Color(240, 170, 40));
        g.fillRect(TILE_SIZE, TILE_SIZE, 320, 360);
        
        // line colour
        g.setColor(Color.black);
        
        // horizontal lines
        for (int i = 1; i <= 10; i++) {
            g.drawLine(TILE_SIZE, TILE_SIZE * i, 360, TILE_SIZE * i);
        }
        
        // vertical lines
        for (int i = 1; i <= 9; i++) {
            g.drawLine(TILE_SIZE * i, 40, TILE_SIZE * i, 200);
            // gap here for the "river"
            g.drawLine(TILE_SIZE * i, 240, TILE_SIZE * i, 400);
        }
        
        // vertical edge lines
        g.drawLine(40, 40, 40, 400);
        g.drawLine(360, 40, 360, 400);
        
        // palaces
        g.drawLine(160, 40, 240, 120); // p2
        g.drawLine(160, 120, 240, 40);
        
        g.drawLine(160, 320, 240, 400); // p1
        g.drawLine(160, 400, 240, 320);
        
        // current player text + check info
        if (player == 0) {
            turnText.setForeground(new Color(220, 0, 0));
            
            if (checkmate(player)) {
                turnText.setForeground(Color.black);
                turnText.setText("CHECKMATE! BLACK wins!");
                gameOver = true;

            } else if (inCheck(player)) {
                turnText.setText("Playing: RED [IN CHECK]");
                
            } else {
                turnText.setText("Playing: RED");
            }
            
        } else {
            turnText.setForeground(Color.black);
            
            if (checkmate(player)) {
                turnText.setForeground(new Color(220, 0, 0));
                turnText.setText("CHECKMATE! RED wins!");
                gameOver = true;
                
            } else if (inCheck(player)) {
                turnText.setText("Playing: BLACK [IN CHECK]");
                
            } else {
                turnText.setText("Playing: BLACK");
            }
        }
        
        // makes reset button visible/invisible if the game is over or not
        if (gameOver) {
            rematchButton.setVisible(true);
        } else {
            rematchButton.setVisible(false);
        }
        revalidate();
        repaint();
        
    }
    
    // drawing the pieces onto the board
    public void drawPieces(Graphics g) {
        final int PIECE_SIZE = 32;
        
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 9; col++) {
                Piece piece = grid[row][col];
                
                if (piece != null) {
                    int drawRow = piece.row;
                    int drawCol = piece.col;
                    
                    // flip check!
                    if (flipped) {
                        drawRow = 9 - drawRow;
                        drawCol = 8 - drawCol;
                    }
                    
                    // circle location calculation
                    int x = TILE_SIZE * drawCol + TILE_SIZE - PIECE_SIZE/2;
                    int y = TILE_SIZE * drawRow + TILE_SIZE - PIECE_SIZE/2;
                    
                    // default piece colour
                    g.setColor(new Color(255, 220, 150));
                    
                    // grays out General if it is checkmated 
                    if (piece instanceof General && checkmate(piece.player) && player == piece.player) {
                        g.setColor(new Color(180, 180, 140));
                    }
                    
                    // select piece colour
                    if (piece == selectedPiece && !checkmate(piece.player)) {
                        g.setColor(new Color(255, 240, 50));
                    }
                    
                    g.fillOval(x, y, PIECE_SIZE, PIECE_SIZE);
                    g.setColor(Color.black);
                    g.drawOval(x, y, PIECE_SIZE, PIECE_SIZE);
                    
                    if (piece.player == 0) {
                        g.setColor(Color.red);
                    } else if (piece.player == 1) {
                        g.setColor(Color.black);
                    }
                    
                    g.drawOval(x + 3, y + 3, PIECE_SIZE - 6, PIECE_SIZE - 6);
                    
                    g.setFont(new Font(g.getFont().getName(), Font.BOLD, 15));
                    g.drawString(piece.getSymbol(), x + 12, y + 22);
                }
                
            }
        }
        
    }
    
    // moving pieces on the grid
    public void movePiece(Piece piece, int row, int col) {
        
        // save old pos (for move highlight)
        initialRow = piece.row;
        initialCol = piece.col;
        
        grid[piece.row][piece.col] = null;
        piece.row = row;
        piece.col = col;
        
        grid[row][col] = piece;
        
        // save new pos
        finalRow = row;
        finalCol = col;
        
        // switch turn
        if (player == 0) {
            player = 1;
        } else {
            player = 0;
        }
        
        repaint();
        
    }
    
    // marks all the legal moves for a piece when it is selected
    public void highlightLegalMoves(Graphics g) {
        
        final int INDICATOR_SIZE = 10;
        final int CAPTURE_INDICATOR_SIZE = 42;
        
        if (selectedPiece == null) {
            return;
        }
        
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 9; col++) {
                
                // if move is legal and keeps general safe
                if (selectedPiece.isLegalMove(grid, row, col) && isSafeMove(selectedPiece, row, col)) {
                    
                    // indicator colour
                    g.setColor(Color.black);
                    
                    int drawRow = row;
                    int drawCol = col;
                    
                    // flip check!
                    if (flipped) {
                        drawRow = 9 - drawRow;
                        drawCol = 8 - drawCol;
                    }
                    
                    // small dot if space is empty
                    if (grid[row][col] == null) {
                        int x = TILE_SIZE * drawCol + TILE_SIZE - INDICATOR_SIZE/2;
                        int y = TILE_SIZE * drawRow + TILE_SIZE - INDICATOR_SIZE/2;
                        g.drawOval(x, y, INDICATOR_SIZE, INDICATOR_SIZE);
                    
                    // large circle if can capture piece
                    } else if (grid[row][col].player != selectedPiece.player) {
                        //g.setColor(Color.red);
                        int x = TILE_SIZE * drawCol + TILE_SIZE - CAPTURE_INDICATOR_SIZE/2;
                        int y = TILE_SIZE * drawRow + TILE_SIZE - CAPTURE_INDICATOR_SIZE/2;
                        g.drawOval(x, y, CAPTURE_INDICATOR_SIZE, CAPTURE_INDICATOR_SIZE);
                    
                    }
                    
                }
            }
        }
        
    }
    
    // draws a circle of the moved piece's initial and current position
    public void highlightMove(Graphics g) {
        
        final int HIGHLIGHT_SIZE_INITIALPOS = 8;
        final int HIGHLIGHT_SIZE_FINALPOS = 38;
        
        if (initialRow == -67 || initialCol == -67 || finalRow == -67 || finalCol == -67) {
            return;
        }
        
    // initial pos highlight
        
        // store pos in they own values
        int drawInitialCol = initialCol;
        int drawInitialRow = initialRow;
        
        // flip check!
        if (flipped) {
            drawInitialCol = 8 - drawInitialCol;
            drawInitialRow = 9 - drawInitialRow;
        }
        
        // dot
        int xInit = TILE_SIZE * drawInitialCol + TILE_SIZE - HIGHLIGHT_SIZE_INITIALPOS/2;
        int yInit = TILE_SIZE * drawInitialRow + TILE_SIZE - HIGHLIGHT_SIZE_INITIALPOS/2;
        
        g.setColor(new Color(255, 255, 0));
        g.fillOval(xInit, yInit, HIGHLIGHT_SIZE_INITIALPOS, HIGHLIGHT_SIZE_INITIALPOS);
        
    // final pos highlight
        int drawFinalCol = finalCol;
        int drawFinalRow = finalRow;
        
        if (flipped) {
            drawFinalCol = 8 - drawFinalCol;
            drawFinalRow = 9 - drawFinalRow;
        }
        
        // circle
        int xFinal = TILE_SIZE * drawFinalCol + TILE_SIZE - HIGHLIGHT_SIZE_FINALPOS/2;
        int yFinal = TILE_SIZE * drawFinalRow + TILE_SIZE - HIGHLIGHT_SIZE_FINALPOS/2;
        
        //g.setColor(Color.green);
        g.drawOval(xFinal, yFinal, HIGHLIGHT_SIZE_FINALPOS, HIGHLIGHT_SIZE_FINALPOS);
        
    }
    
    // flips the board after a turn. can be disabled in settings (NVM!!!)
    public void rotateBoard() {
        
        if (!checkmate(player)) { // doesnt flip if winning move is made
            if (flipped) {
                flipped = false;
            } else {
                flipped = true;
            }
            repaint();
        }
        
    }
    
    // additional level of legal move checking
    // checks if the move leaves the king in check
    public boolean isSafeMove(Piece piece, int tempRow, int tempCol) {
        int row = piece.row;
        int col = piece.col;
        
        // temporarily does the move to see if it leaves your general in check
        grid[row][col] = null;
        
        piece.row = tempRow;
        piece.col = tempCol;
        
        // in case a piece was captured in the temporary check
        Piece killedPiece = grid[tempRow][tempCol];
        
        grid[tempRow][tempCol] = piece;
        
        boolean safeMove = !inCheck(piece.player);
        
        // undo temporary move 
        piece.row = row;
        piece.col = col;
        grid[row][col] = piece;
        grid[tempRow][tempCol] = killedPiece;
        
        return safeMove;
        
    }
    
    // checks if the General is currently in check
    public boolean inCheck(int player) {
        Piece general = null;
        
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 9; x++) {
                Piece piece = grid[y][x];
                if (piece instanceof General && piece.player == player) {
                    general = piece;
                }
            }
        }
        
        if (general == null) {
            return false;
        }
        
        // find if any piece is attacking general
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 9; x++) {
                Piece piece = grid[y][x];
                
                if (piece != null && piece.player != player) {
                    if (piece.isLegalMove(grid, general.row, general.col)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
        
    }
    
    // checks whether General is checkmated
    public boolean checkmate(int player) {
        
        // must be in check to be checkmated (NVM!!! Weird rules man)
        /*
        if (!inCheck(player)) {
            return false;
        }*/
        
        // checks if there are any safe and legal moves (if there are none, it's checkmate)
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 9; x++) {
            
                Piece piece = grid[y][x];
                if (piece != null && piece.player == player) {
                    for (int row = 0; row < 10; row++) {
                        for (int col = 0; col < 9; col++) {
                            if (piece.isLegalMove(grid, row, col) && isSafeMove(piece, row, col)) {
                                return false;
                            }
                            
                        }
                    }
                }
                
            }
        }
        
        return true;
    }
    
}





// 🐟