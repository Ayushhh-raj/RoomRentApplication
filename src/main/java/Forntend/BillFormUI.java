package Forntend;


import Backend.service.BillService;
import Backend.dao.BillDAO;
import Backend.util.PdfGenerator;

import javax.swing.*;
import java.awt.*;

public class BillFormUI extends JFrame {

    JTextField month, current, previous, rate, rent;
    JButton calculateBtn;

    public BillFormUI() {

        setTitle("New Bill");
        setSize(350,350);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6,2,10,10));

        month = new JTextField();
        current = new JTextField();
        previous = new JTextField();
        rate = new JTextField();
        rent = new JTextField();

        calculateBtn = new JButton("Calculate & Save");

        add(new JLabel("Month"));
        add(month);

        add(new JLabel("Current Reading"));
        add(current);

        add(new JLabel("Previous Reading"));
        add(previous);

        add(new JLabel("Rate per Unit"));
        add(rate);

        add(new JLabel("Room Rent"));
        add(rent);

        add(new JLabel(""));
        add(calculateBtn);

        calculateBtn.addActionListener(e -> {
            try {
                BillService service = new BillService();

                int units = service.calculateUnits(
                        Integer.parseInt(current.getText()),
                        Integer.parseInt(previous.getText())
                );

                double total = service.calculateTotal(
                        units,
                        Double.parseDouble(rate.getText()),
                        Double.parseDouble(rent.getText())
                );

                new BillDAO().saveBill(month.getText(), units, total);
                PdfGenerator.generate(total);

                JOptionPane.showMessageDialog(this,
                        "Units Used: " + units +
                        "\nTotal Amount: ₹ " + total +
                        "\nPDF Generated Successfully");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Error: Check Inputs");
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}

