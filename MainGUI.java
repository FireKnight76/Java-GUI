
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainGUI {
    
    static String title = "TestScreen";
    static int score = 0;

    static JFrame frame = new JFrame();
    static JPanel textPanel = new JPanel();
    static JPanel btnPanel = new JPanel();
    static JLabel turnLabel = new JLabel("X turn");
    static JButton clearTTTButton = new JButton("Clear tiles");
    static boolean xTurn = true;
    static boolean tttWinner = false;
    
    static JLabel txtScore = new JLabel("Score: " + score);
    static JPanel clickerPanel = new JPanel();
    static JButton clickerButton = new JButton("Click me");

    static ArrayList<JButton> ticTacToeButtons = new ArrayList<JButton>();

    public static void ClickerGUI(){
        clickerPanel.add(txtScore);
        clickerPanel.add(clickerButton);
        
        frame.setTitle(title);
        frame.add(clickerPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,500);
        
        frame.setVisible(true);
    }

    public static void TicTacToe() {
        textPanel.add(turnLabel);
        textPanel.add(clearTTTButton);
        btnPanel.setBackground(Color.BLACK);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(30 , 30, 10, 30));
        btnPanel.setLayout(new GridLayout(3, 3, 10, 10));
        for (int i = 0; i < 9; i++) {
                JButton button = new JButton( String.valueOf(i + 1));
                button.setFont(new Font("Arial", Font.PLAIN, 40));
                button.setBackground(Color.white);
                button.addActionListener(e -> TicTacToeButtons(button));
                btnPanel.add(button);
                ticTacToeButtons.add(button);
        }
        clearTTTButton.setVisible(false);
        
        frame.setTitle(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(btnPanel, BorderLayout.CENTER);
        frame.add(textPanel, BorderLayout.SOUTH);
        frame.setSize(500,500);
        
        frame.setVisible(true);
    }

    private static void TicTacToeButtons(JButton button){
        if(!tttWinner){
            if(!(button.getText().equals("X") || button.getText().equals("O")) && xTurn){
                button.setText("X");
                xTurn = false;
                turnLabel.setText("O turn");
            }
            else if (!(button.getText().equals("X") || button.getText().equals("O")) && !xTurn) {
                button.setText("O");
                xTurn = true;
                turnLabel.setText("X turn");
            }
        }

        for (JButton jb : ticTacToeButtons) {
                jb.getText();
            }

        if(CheckTTTGame()){
            turnLabel.setText("Winner");
            tttWinner = true;
            clearTTTButton.setVisible(true);
        }
    }

    private static boolean CheckTTTGame(){
        boolean row1 = 
        ticTacToeButtons.get(0).getText().equals(ticTacToeButtons.get(1).getText()) && 
        ticTacToeButtons.get(1).getText().equals(ticTacToeButtons.get(2).getText());
        boolean row2 = 
        ticTacToeButtons.get(3).getText().equals(ticTacToeButtons.get(4).getText()) && 
        ticTacToeButtons.get(4).getText().equals(ticTacToeButtons.get(5).getText());
        boolean row3 = 
        ticTacToeButtons.get(6).getText().equals(ticTacToeButtons.get(7).getText()) && 
        ticTacToeButtons.get(7).getText().equals(ticTacToeButtons.get(8).getText());

        boolean col1 = 
        ticTacToeButtons.get(0).getText().equals(ticTacToeButtons.get(3).getText()) && 
        ticTacToeButtons.get(3).getText().equals(ticTacToeButtons.get(6).getText());
        boolean col2 = 
        ticTacToeButtons.get(1).getText().equals(ticTacToeButtons.get(4).getText()) && 
        ticTacToeButtons.get(4).getText().equals(ticTacToeButtons.get(7).getText());
        boolean col3 = 
        ticTacToeButtons.get(2).getText().equals(ticTacToeButtons.get(5).getText()) && 
        ticTacToeButtons.get(5).getText().equals(ticTacToeButtons.get(8).getText());

        boolean cross1 = 
        ticTacToeButtons.get(0).getText().equals(ticTacToeButtons.get(4).getText()) && 
        ticTacToeButtons.get(4).getText().equals(ticTacToeButtons.get(8).getText());
        boolean cross2 = 
        ticTacToeButtons.get(2).getText().equals(ticTacToeButtons.get(4).getText()) && 
        ticTacToeButtons.get(4).getText().equals(ticTacToeButtons.get(6).getText());

        return row1 || row2 || row3 || col1 || col2 || col3 || cross1 || cross2;
    }
    
    public static void buttonListenerSetup(){
        ActionListener clickListener = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                score++;
                txtScore.setText("Score: " + score);
            }
        };
        ActionListener clearTTTBoard = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                for (int i = 0; i < 9; i++) {
                    ticTacToeButtons.get(i).setText(String.valueOf(i + 1));
                }
                clearTTTButton.setVisible(false);
                xTurn = true;
                turnLabel.setText("X turn");
                tttWinner = false;
            }
        };

        clickerButton.addActionListener(clickListener);
        clearTTTButton.addActionListener(clearTTTBoard);
    }
    
}
