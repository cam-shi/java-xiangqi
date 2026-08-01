/**
 * @author CamS
 */
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Menu extends JPanel{
    
    // menu elements
    public JLabel xiangqiLabel = new JLabel("Xiangqi");
    public JLabel helloLabel = new JLabel("(Chinese Chess)");
    public JButton instructionButton = new JButton("How To Play");
    public JButton settingButton = new JButton("Settings");
    public JButton collapseButton = new JButton(">");
    public ImageIcon ploobie = new ImageIcon("Images/im_all_ears.png");
    
    public boolean collapsed = false;
    public boolean showInstructions = false;
    public boolean showSettings = false;
    
    // instruction panel elements
    public JPanel instructionPanel = new JPanel();
    public JLabel instructionPanelTitle = new JLabel("Game Info & Rules");
    public JTextArea instructionText = new JTextArea("");
    public JButton closeInstructions = new JButton("X");
    
    // settings panel elements
    public JPanel settingPanel = new JPanel();
    public JButton closeSettings = new JButton("X");
    public JLabel settingPanelTitle = new JLabel("Setting ⚙");
    public JLabel toggleFlipText = new JLabel("Flip board after turn: ");
    public JLabel toggleHighlightLegalText = new JLabel("Highlight legal moves: ");
    public JLabel toggleHighlightMoveText = new JLabel("Highlight last move: ");
    
    
    // The Class...
    public Menu() {
        
    // MAIN PANEL
        setBackground(new Color(255, 185, 55));
        setLayout(null);
        
        xiangqiLabel.setBounds(35, 15, 180, 35);
        xiangqiLabel.setFont(new Font("Serif", Font.BOLD, 30));
        xiangqiLabel.setForeground(Color.black);
        
        helloLabel.setBounds(40, 40, 180, 40);
        helloLabel.setFont(new Font("Serif", Font.BOLD, 12));

        instructionButton.setBounds(20, 100, 160, 40);
        instructionButton.setBackground(new Color(255, 240, 125));
        
        settingButton.setBounds(20, 150, 160, 40);
        settingButton.setBackground(new Color(255, 240, 125));
        
        collapseButton.setBounds(10, 405, 75, 25);
        //collapseButton.setBackground(new Color(255, 185, 55));
        collapseButton.setForeground(Color.black); //new Color(150, 125, 20)
        collapseButton.setContentAreaFilled(false); // makes it transparent
        //collapseButton.setFont(new Font(xiangqiLabel.getFont().getName(), Font.PLAIN, 10));
        
        add(xiangqiLabel);
        add(helloLabel);
        add(instructionButton);
        //add(settingButton);
        add(collapseButton);
        
    // INSTRUCTIONS PANEL
        instructionPanel.setBounds(0, 0, 400, 440);
        instructionPanel.setBackground(new Color(210, 100, 0));
        instructionPanel.setLayout(null);
        Main.frame.add(instructionPanel);
        instructionPanel.setVisible(false);
        
        closeInstructions.setBounds(10, 10, 50, 40);
        closeInstructions.setBackground(new Color(255, 185, 55));
        //closeInstructions.setFont(new Font("Serif", Font.BOLD, 10));
        //closeInstructions.setIcon(ploobie);
        
        instructionPanelTitle.setBounds(70, 10, 300, 40);
        instructionPanelTitle.setFont(new Font("Serif", Font.BOLD, 20));
        instructionPanelTitle.setForeground(Color.black);
        
        instructionText.setBounds(10, 60, 380, 370);
        instructionText.setBackground(new Color(255, 185, 55));
        instructionText.setForeground(Color.black);
        instructionText.setFont(new Font("Serif", Font.PLAIN, 12));
        instructionText.setEditable(false);
        //instructionText.setLineWrap(true); //This sucks dude!
        writeInstructions();
        JScrollPane instructionScrollar = new JScrollPane(
            instructionText,
            JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        instructionScrollar.setBounds(10, 60, 380, 370); // Scrollar!

        instructionPanel.add(closeInstructions);
        instructionPanel.add(instructionPanelTitle);
        //instructionPanel.add(instructionText);
        instructionPanel.add(instructionScrollar);
        
    // SETTING PANEL
        JPanel settingPanel = new JPanel();
        settingPanel.setBounds(0, 0, 400, 440);
        settingPanel.setBackground(new Color(210, 100, 0));
        settingPanel.setLayout(null);
        Main.frame.add(settingPanel);
        settingPanel.setVisible(false);
        
        closeSettings.setBounds(10, 10, 50, 40);
        Image asdasda = ploobie.getImage();
        Image ploobieScale = asdasda.getScaledInstance(70, 40, java.awt.Image.SCALE_SMOOTH);
        closeSettings.setIcon(new ImageIcon(ploobieScale));
        
        settingPanelTitle.setBounds(70, 10, 300, 40);
        settingPanelTitle.setFont(new Font("Serif", Font.BOLD, 20));
        settingPanelTitle.setForeground(Color.black);
        
        toggleFlipText.setBounds(10, 80, 300, 20);
        toggleFlipText.setForeground(Color.black);
        toggleHighlightLegalText.setBounds(10, 120, 300, 20);
        toggleHighlightLegalText.setForeground(Color.black);
        toggleHighlightMoveText.setBounds(10, 160, 300, 20);
        toggleHighlightMoveText.setForeground(Color.black);
        
        settingPanel.add(closeSettings);
        settingPanel.add(settingPanelTitle);
        settingPanel.add(toggleFlipText);
        settingPanel.add(toggleHighlightLegalText);
        settingPanel.add(toggleHighlightMoveText);
        
    // MENU Button functions
        // show instructions
        settingButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                if (!showSettings) {
                    Main.board.setVisible(false);
                    instructionPanel.setVisible(false);
                    settingPanel.setVisible(true);
                    Main.frame.repaint();
                }
            }
            
        }); 
        
        // show settings
        instructionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                if (!showInstructions) {
                    Main.board.setVisible(false);
                    settingPanel.setVisible(false);
                    instructionPanel.setVisible(true);
                    Main.frame.repaint();
                }
            }
            
        }); 
        
        // collapse/expand side menu
        collapseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (!collapsed) {
                    setBackground(new Color(150, 50, 0));
                    setBounds(500, 0, 200, 440);
                    Main.board.setBounds(100, 0, 400, 440);
                    
                    xiangqiLabel.setVisible(false);
                    helloLabel.setVisible(false);
                    instructionButton.setVisible(false);
                    settingButton.setVisible(false);
                    
                    collapseButton.setText("<");
                    collapsed = true;
                    
                } else {
                    setBackground(new Color(255, 185, 55));
                    
                    setBounds(400, 0, 200, 440);
                    Main.board.setBounds(0, 0, 400, 440);
                    
                    xiangqiLabel.setVisible(true);
                    helloLabel.setVisible(true);
                    instructionButton.setVisible(true);
                    settingButton.setVisible(true);
                    
                    collapseButton.setText(">");
                    collapsed = false;
                }
                
            }
            
        }); 
        
    // INSTRUCTIONS button function
        // close dat panel
        closeInstructions.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                instructionPanel.setVisible(false);
                Main.board.setVisible(true);
            }
            
        });
        
    // SETTINGS buttons function
        // close dat panel
        closeSettings.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                settingPanel.setVisible(false);
                Main.board.setVisible(true);
            }
            
        });
        
    }
    
    // writes instructions onto text area from text file
    public void writeInstructions() {
        try {
            File instructionFile = new File("instructions.txt");
            Scanner scanner = new Scanner(instructionFile);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine() + "\n";
                instructionText.setText(instructionText.getText() + line);
            }
            
            scanner.close();
            
        } catch (IOException exception) {
            System.err.println(exception.getMessage());
        }
    }
    
}