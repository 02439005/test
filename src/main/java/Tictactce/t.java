package Tictactce;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class t {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TicTacToeFrame();
        });
    }
}

/**
 * 井字棋窗口
 */
class TicTacToeFrame extends JFrame {

    private JButton[][] buttons = new JButton[3][3]; // 9 个格子
    private char currentPlayer = 'X';                // 当前玩家：X 或 O

    public TicTacToeFrame() {
        super("Tic Tac Toe 井字棋");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 用 3x3 的 GridLayout 放按钮
        setLayout(new GridLayout(3, 3));

        // 创建 9 个按钮并添加监听器
        ButtonListener listener = new ButtonListener();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton btn = new JButton("");
                btn.setFont(new Font("SansSerif", Font.BOLD, 60));
                btn.addActionListener(listener);
                buttons[row][col] = btn;
                add(btn);
            }
        }

        setSize(400, 400);
        setLocationRelativeTo(null); // 居中
        setVisible(true);
    }

    /**
     * 每个按钮共用一个监听器
     */
    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton btn = (JButton) e.getSource();

            // 如果这个格子已经下过棋，就什么也不做
            if (!btn.getText().isEmpty()) {
                return;
            }

            // 落子
            btn.setText(String.valueOf(currentPlayer));

            // 检查当前玩家是否获胜
            if (checkWin(currentPlayer)) {
                JOptionPane.showMessageDialog(
                        TicTacToeFrame.this,
                        "玩家 " + currentPlayer + " 获胜！",
                        "游戏结束",
                        JOptionPane.INFORMATION_MESSAGE
                );
                resetBoard();
                return;
            }

            // 检查是否平局
            if (isBoardFull()) {
                JOptionPane.showMessageDialog(
                        TicTacToeFrame.this,
                        "平局！",
                        "游戏结束",
                        JOptionPane.INFORMATION_MESSAGE
                );
                resetBoard();
                return;
            }

            // 切换玩家
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    /**
     * 判断某个玩家是否已经连成 3 个
     */
    private boolean checkWin(char player) {
        String target = String.valueOf(player);

        // 检查三行
        for (int row = 0; row < 3; row++) {
            if (buttons[row][0].getText().equals(target) &&
                    buttons[row][1].getText().equals(target) &&
                    buttons[row][2].getText().equals(target)) {
                return true;
            }
        }

        // 检查三列
        for (int col = 0; col < 3; col++) {
            if (buttons[0][col].getText().equals(target) &&
                    buttons[1][col].getText().equals(target) &&
                    buttons[2][col].getText().equals(target)) {
                return true;
            }
        }

        // 检查两条对角线
        if (buttons[0][0].getText().equals(target) &&
                buttons[1][1].getText().equals(target) &&
                buttons[2][2].getText().equals(target)) {
            return true;
        }

        if (buttons[0][2].getText().equals(target) &&
                buttons[1][1].getText().equals(target) &&
                buttons[2][0].getText().equals(target)) {
            return true;
        }

        return false;
    }

    /**
     * 检查棋盘是否已经下满
     */
    private boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (buttons[row][col].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 重置棋盘，开始新一局
     */
    private void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
            }
        }
        currentPlayer = 'X'; // 每局重新从 X 开始
    }
}
