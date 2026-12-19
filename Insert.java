package Inhouse;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Insert {
    private JFrame mainFrame;
    private JLabel headerLabel;
    private JPanel controlPanel;
    private JLabel pid,pname, price, quantity;

    Insert() {
        prepareGUI();
    }

    public static void main(String[] args) {
    	Insert swingControlDemo = new Insert();
        swingControlDemo.showButtonDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Insert a new Product!");
        mainFrame.setSize(700,300);
        mainFrame.setLayout(new GridLayout(3,1));
        mainFrame.getContentPane().setBackground(Color.black);
        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                mainFrame.setVisible(false);
            }
        });
        headerLabel = new JLabel("", JLabel.CENTER);
        controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());
        mainFrame.add(headerLabel);
        mainFrame.add(controlPanel);
        mainFrame.setVisible(true);
    }

    public void showButtonDemo() {
        headerLabel.setText("In-house Management System");
        headerLabel.setFont(new Font(null, Font.BOLD, 27));
       
        pid = new JLabel("Enter Id");
        JTextField tf1 = new JTextField();
        tf1.setSize(100, 40);
        
        pname = new JLabel("Enter Name");
        JTextField tf2 = new JTextField();
        tf2.setSize(100, 40);

        price = new JLabel("Enter Price");
        JTextField tf3 = new JTextField();
        tf3.setSize(100, 40);

        quantity = new JLabel("Enter Quantity");
        JTextField tf4 = new JTextField();
        tf4.setSize(100, 40);

        JButton okButton = new JButton("Insert");

        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DBConnection con = new DBConnection();
                try {
                    // Use try-with-resources to automatically close resources
                    try (PreparedStatement pst = con.mkDataBase().prepareStatement(
                            "INSERT INTO Inhouse.products(pid,pname, price, quantity) VALUES (?, ?, ?,?)")) {
                    	pst.setString(1, tf1.getText());
                    	pst.setString(2, tf2.getText());
                        pst.setDouble(3, Double.parseDouble(tf3.getText()));
                        pst.setInt(4, Integer.parseInt(tf4.getText()));
                        pst.executeUpdate();
                    }

                    JOptionPane.showMessageDialog(null, "Done Inserting " + tf1.getText());
                    mainFrame.setVisible(false);
                } catch (SQLException ex) {
                    System.out.println(ex);
                    JOptionPane.showMessageDialog(null, "Inserting Error : " + tf1.getText());
                }
            }
        });

        JPanel jp = new JPanel(new GridLayout(4,2));
        jp.add(pid);
        jp.add(tf1);
        jp.add(pname);
        jp.add(tf2);
        jp.add(price);
        jp.add(tf3);
        jp.add(quantity);
        jp.add(tf4);
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        jp.setSize(500, 500);
        jp.setLayout(new GridLayout(4, 2));
        controlPanel.add(jp);
        controlPanel.add(buttonPanel);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

}                