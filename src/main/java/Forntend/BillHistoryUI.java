package Forntend;

import Backend.dao.BillDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class BillHistoryUI extends JFrame {

    public BillHistoryUI() {

        setTitle("Bill History");
        setSize(400,300);
        setLocationRelativeTo(null);

        String[] columns = {"Month", "Units", "Total"};
        DefaultTableModel model = new DefaultTableModel(columns,0);

        try {
            ResultSet rs = new BillDAO().getAllBills();
            while(rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("month"),
                        rs.getInt("units"),
                        rs.getDouble("total")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table));

        setVisible(true);
    }
}
