package simplegame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class HistoryFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public HistoryFrame() {

        setTitle("Lịch Sử Đấu");
        setSize(600,300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // tạo 4 cột
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Điểm");
        model.addColumn("Thời Gian Chơi");
        model.addColumn("Thời Điểm");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadData();

        setVisible(true);
    }

    private void loadData(){

        try(Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM KetQua")){

            while(rs.next()){

                int id = rs.getInt("ma");
                int diem = rs.getInt("diem");
                int time = rs.getInt("thoi_gian_choi");
                String ngay = rs.getString("thoi_diem_choi");

                model.addRow(new Object[]{id, diem, time, ngay});
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }
}