package Forntend;


import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    JButton newBillBtn, historyBtn;

    public DashboardUI() {

        setTitle("RoomRent Dashboard");
        setSize(300,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(2,1,10,10));

        newBillBtn = new JButton("Create New Bill");
        historyBtn = new JButton("View Bill History");

        add(newBillBtn);
        add(historyBtn);

        newBillBtn.addActionListener(e -> new BillFormUI());
        historyBtn.addActionListener(e -> new BillHistoryUI());

        setVisible(true);
    }
}
