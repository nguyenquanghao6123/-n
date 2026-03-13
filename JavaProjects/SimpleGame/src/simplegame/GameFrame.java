package simplegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class GameFrame extends JFrame {

    private int score = 0;
    private int timeLeft = 30;

    private JLabel lblScore;
    private JLabel lblTime;

    private MouseLabel lblMouse;

    private Timer countdownTimer;

    private Random random = new Random();

    public GameFrame() {

        setTitle("Đập Chuột");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        // ===== BACKGROUND =====
        JLabel background = new JLabel(
                new ImageIcon(getClass().getResource("/anh/Backdrop.jpg")));
        background.setBounds(0, 0, 650, 400);
        background.setLayout(null);
        setContentPane(background);

        // ===== SCORE =====
        lblScore = new JLabel("Score: 0");
        lblScore.setFont(new Font("Arial", Font.BOLD, 18));
        lblScore.setForeground(Color.WHITE);
        lblScore.setBounds(10, 10, 150, 30);
        background.add(lblScore);

        // ===== TIME =====
        lblTime = new JLabel("Time: 30");
        lblTime.setFont(new Font("Arial", Font.BOLD, 18));
        lblTime.setForeground(Color.WHITE);
        lblTime.setBounds(540, 10, 100, 30);
        background.add(lblTime);

        // ===== CHUỘT HÌNH TRÒN =====
        lblMouse = new MouseLabel("/anh/dap-chuot-chui-200.jpg");
        lblMouse.setBounds(250, 150, 120, 120);
        background.add(lblMouse);

        // Click chuột
        lblMouse.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                score++;
                lblScore.setText("Score: " + score);

                moveMouse(); // 👉 chỉ nhảy khi click
            }
        });

        // ===== TIMER ĐẾM NGƯỢC 30s =====
        countdownTimer = new Timer(1000, e -> {
            timeLeft--;
            lblTime.setText("Time: " + timeLeft);

            if (timeLeft <= 0) {
                countdownTimer.stop();
                saveScore();

                JOptionPane.showMessageDialog(null,
                        "Hết giờ!\nĐiểm của bạn: " + score);

                dispose();
                new MenuFrame().setVisible(true);
            }
        });

        countdownTimer.start();
    }

    // ===== Di chuyển chuột =====
    private void moveMouse() {
        int x = random.nextInt(500);
        int y = random.nextInt(230);
        lblMouse.setLocation(x, y);
    }

    // ===== Lưu điểm =====
    private void saveScore() {
        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "INSERT INTO KetQua(diem, thoi_gian_choi) VALUES(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, score);
            ps.setInt(2, 30);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== CLASS VẼ ẢNH HÌNH TRÒN =====
    class MouseLabel extends JLabel {

        private Image image;

        public MouseLabel(String path) {
            image = new ImageIcon(getClass().getResource(path)).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setClip(new Ellipse2D.Float(0, 0, getWidth(), getHeight()));
            g2.drawImage(image, 0, 0, getWidth(), getHeight(), this);

            g2.dispose();
        }
    }
}