import javax.swing.*;
import java.awt.event.*;

public class PayrollSwingAdvanced extends JFrame implements ActionListener {

    JTextField txtId, txtName, txtBasic, txtHra, txtDa, txtDed;
    JTextArea area;
    JButton btnCalc, btnClear, btnExit;

    PayrollSwingAdvanced() {
        setTitle("Employee Payroll Management System");
        setSize(500, 500);
        setLayout(null);

        JLabel title = new JLabel("EMPLOYEE PAYROLL SYSTEM");
        title.setBounds(120, 10, 300, 30);
        add(title);

        JLabel l1 = new JLabel("Employee ID:");
        l1.setBounds(30, 60, 120, 25);
        add(l1);
        txtId = new JTextField();
        txtId.setBounds(160, 60, 150, 25);
        add(txtId);

        JLabel l2 = new JLabel("Name:");
        l2.setBounds(30, 100, 120, 25);
        add(l2);
        txtName = new JTextField();
        txtName.setBounds(160, 100, 150, 25);
        add(txtName);

        JLabel l3 = new JLabel("Basic Salary:");
        l3.setBounds(30, 140, 120, 25);
        add(l3);
        txtBasic = new JTextField();
        txtBasic.setBounds(160, 140, 150, 25);
        add(txtBasic);

        JLabel l4 = new JLabel("HRA:");
        l4.setBounds(30, 180, 120, 25);
        add(l4);
        txtHra = new JTextField();
        txtHra.setBounds(160, 180, 150, 25);
        add(txtHra);

        JLabel l5 = new JLabel("DA:");
        l5.setBounds(30, 220, 120, 25);
        add(l5);
        txtDa = new JTextField();
        txtDa.setBounds(160, 220, 150, 25);
        add(txtDa);

        JLabel l6 = new JLabel("Deductions:");
        l6.setBounds(30, 260, 120, 25);
        add(l6);
        txtDed = new JTextField();
        txtDed.setBounds(160, 260, 150, 25);
        add(txtDed);

        btnCalc = new JButton("Generate Payslip");
        btnCalc.setBounds(350, 100, 130, 30);
        add(btnCalc);

        btnClear = new JButton("Clear");
        btnClear.setBounds(350, 150, 130, 30);
        add(btnClear);

        btnExit = new JButton("Exit");
        btnExit.setBounds(350, 200, 130, 30);
        add(btnExit);

        area = new JTextArea();
        area.setBounds(30, 320, 440, 120);
        add(area);

        btnCalc.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalc) {
            try {
                int id = Integer.parseInt(txtId.getText());
                String name = txtName.getText();
                double basic = Double.parseDouble(txtBasic.getText());
                double hra = Double.parseDouble(txtHra.getText());
                double da = Double.parseDouble(txtDa.getText());
                double ded = Double.parseDouble(txtDed.getText());

                double net = basic + hra + da - ded;

                area.setText("------ PAYSLIP ------\n");
                area.append("Employee ID: " + id + "\n");
                area.append("Name: " + name + "\n");
                area.append("Basic Salary: " + basic + "\n");
                area.append("HRA: " + hra + "\n");
                area.append("DA: " + da + "\n");
                area.append("Deductions: " + ded + "\n");
                area.append("-------------------------\n");
                area.append("Net Salary: " + net);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid details!");
            }
        }

        if (e.getSource() == btnClear) {
            txtId.setText("");
            txtName.setText("");
            txtBasic.setText("");
            txtHra.setText("");
            txtDa.setText("");
            txtDed.setText("");
            area.setText("");
        }

        if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new PayrollSwingAdvanced();
    }
}