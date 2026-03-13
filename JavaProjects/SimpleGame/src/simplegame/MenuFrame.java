package simplegame;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    public MenuFrame() {

        setTitle("MENU GAME");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        JLabel title = new JLabel("ĐẬP CHUỘT GAME", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(50, 30, 300, 40);
        add(title);

        JButton playButton = new JButton("Chơi Game");
        playButton.setBounds(120, 100, 150, 40);
        add(playButton);

        JButton historyButton = new JButton("Xem Lịch Sử");
        historyButton.setBounds(120, 160, 150, 40);
        add(historyButton);

        // 👉 Chơi game
        playButton.addActionListener(e -> {
            dispose(); // đóng menu
            GameFrame game = new GameFrame();
            game.setVisible(true);
        });

        // 👉 Xem lịch sử
        historyButton.addActionListener(e -> {
            HistoryFrame history = new HistoryFrame();
            history.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MenuFrame().setVisible(true);
        });
    }
}