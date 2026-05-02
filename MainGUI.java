
import java.awt.BorderLayout;
import java.awt.Color;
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
    static JLabel label = new JLabel("Blanks turn");
    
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

    public static void TicTacToe(){
        textPanel.add(label);
        btnPanel.setBackground(Color.BLACK);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(30 , 30, 10, 30));
        btnPanel.setLayout(new GridLayout(3, 3, 10, 10));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton button = new JButton( (i + 1) +", " + (j + 1));
                button.setBackground(Color.white);
                button.addActionListener(e -> TicTacToeButtons(button));
                btnPanel.add(button);
                ticTacToeButtons.add(button);
            }
        }
        
        frame.setTitle(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(btnPanel, BorderLayout.CENTER);
        frame.add(textPanel, BorderLayout.SOUTH);
        frame.setSize(500,500);
        
        frame.setVisible(true);
    }

    public static void TicTacToeButtons(JButton button){
        if(button.getBackground() == Color.white){
            button.setBackground(Color.green);
        }
        else if (button.getBackground() == Color.green) {
            button.setBackground(Color.white);
        }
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
        clickerButton.addActionListener(clickListener);
    }
    
}
