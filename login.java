package Inhouse;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class login {

    public static class Frame1 extends JFrame {
        JLabel idLabel;
        JLabel passLabel;
        JLabel background;
        JLabel headerLabel;
        JLabel devInfo;
        JTextField id;
        JPasswordField pass;
        JButton submit;

        public Frame1() {
            setTitle("Inhouse Management System");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setVisible(true);

            this.background = new JLabel(new ImageIcon("/proj1.jpeg"));
            this.init();

            add(background);
            background.setVisible(true);
            this.pack();
            this.setSize(700, 400);
            this.setLocationRelativeTo(null);
        }

        public void init() {
            headerLabel = new JLabel();
            this.headerLabel.setText("Inhouse Management System");
            this.headerLabel.setBounds(270, 1, 200, 100);
            this.headerLabel.setFont(new Font("Geomanist", Font.BOLD, 25));
            headerLabel.setForeground(Color.black);
            add(headerLabel);
            idLabel = new JLabel();

            this.idLabel.setText("Username");
            this.idLabel.setBounds(190, 110, 100, 50);
            this.idLabel.setFont(new Font(null, Font.BOLD, 20));
            idLabel.setForeground(Color.black);
            add(idLabel);

            passLabel = new JLabel("Password");
            this.passLabel.setBounds(190, 165, 100, 50);
            this.passLabel.setFont(new Font(null, Font.BOLD, 20));
            passLabel.setForeground(Color.black);
            add(passLabel);

            devInfo = new JLabel();
            this.devInfo.setBounds(130, 300, 1000, 30);
            this.devInfo.setFont(new Font("Geomanist", Font.PLAIN, 15));
            devInfo.setForeground(Color.black);
            add(devInfo);
            id = new JTextField();
            this.id.setBounds(300, 125, 200, 30);
            add(id);

            pass = new JPasswordField();
            this.add(pass);
            this.pass.setBounds(300, 175, 200, 30);
            this.id.setVisible(true);

            this.submit = new JButton("Login");
            this.submit.setBounds(400, 230, 100, 25);
            add(submit);
            submit.addActionListener(this::submitActionPerformed);
        }

        public void submitActionPerformed(ActionEvent evt) {
            String username = id.getText();
            String password = new String(pass.getPassword());

            DBConnection dbConnection = new DBConnection();

            if (dbConnection.authenticateUser(username, password)) {
                this.setVisible(false);

                // Open the Home page
                SwingUtilities.invokeLater(() -> {
                    Home home = new Home();
                    home.showButtonDemo();
                });
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password!");
            }
        }
    }

    public static class MyGui {
        public static void main(String[] a) {
            Frame1 f = new Frame1();
            f.setVisible(true);
        }
    }
}