import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true;   // X starts first

    public TicTacToe() {
        // Window Title
        super("Tic-Tac-Toe Game");

        // Layout 3x3 Grid
        setLayout(new GridLayout(3, 3));

        // Create 9 Buttons
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 60));
            buttons[i].setFocusable(false);
            buttons[i].addActionListener(this);
            add(buttons[i]);
        }

        // Window Settings
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton clicked = (JButton) e.getSource();

        // If button already clicked → do nothing
        if (!clicked.getText().equals("")) {
            return;
        }

        // Set X or O
        if (playerX) {
            clicked.setForeground(Color.RED);
            clicked.setText("X");
        } else {
            clicked.setForeground(Color.BLUE);
            clicked.setText("O");
        }

        // Check for win
        if (checkWin()) {
            String winner = playerX ? "X" : "O";
            JOptionPane.showMessageDialog(this, "Player " + winner + " Wins!");
            resetGame();
            return;
        }

        // Check for Draw
        if (isDraw()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
            return;
        }

        // Switch Player
        playerX = !playerX;
    }

    // Win Combinations
    int[][] winPatterns = {
            {0,1,2}, {3,4,5}, {6,7,8}, // rows
            {0,3,6}, {1,4,7}, {2,5,8}, // cols
            {0,4,8}, {2,4,6}           // diagonals
    };

    // Check Winner
    boolean checkWin() {
        for (int[] pattern : winPatterns) {
            String b1 = buttons[pattern[0]].getText();
            String b2 = buttons[pattern[1]].getText();
            String b3 = buttons[pattern[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                return true;
            }
        }
        return false;
    }

    // Check Draw
    boolean isDraw() {
        for (JButton btn : buttons) {
            if (btn.getText().equals("")) {
                return false;
            }
        }
        return true;
    }

    // Reset Game
    void resetGame() {
        for (JButton btn : buttons) {
            btn.setText("");
        }
        playerX = true;
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
