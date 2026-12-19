package Inhouse;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Home {
		private JFrame mainFrame;
	    private JLabel headerLabel;
	    private JLabel statusLabel;
	    private JPanel controlPanel;

	    public Home() {
	        prepareGUI();
	    }

	    public static void main(String[] args) {
	        Home home = new Home();
	        home.showButtonDemo();
	    }

	    private void prepareGUI() {
	        mainFrame = new JFrame("Inhouse Management System");
	        mainFrame.setBounds(100, 100, 700, 400);
	        mainFrame.setLayout(new GridLayout(3, 1));
	        mainFrame.getContentPane().setBackground(Color.black);

	        mainFrame.addWindowListener(new java.awt.event.WindowAdapter() {
	            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
	                System.exit(0);
	            }
	        });

	        headerLabel = new JLabel("", JLabel.CENTER);
	        statusLabel = new JLabel("", JLabel.CENTER);
	        statusLabel.setSize(350, 300);
	        controlPanel = new JPanel();
	        controlPanel.setLayout(new GridLayout(1, 5));

	        mainFrame.add(headerLabel);
	        mainFrame.add(controlPanel);
	        mainFrame.add(statusLabel);
	        mainFrame.setVisible(true);
	    }

	    public void showButtonDemo() {
	        headerLabel.setText("Inhouse Management System");
	        this.headerLabel.setFont(new Font(null, Font.BOLD, 28));
	        headerLabel.setForeground(Color.gray);
	        JButton fkButton = new JButton("Product Info");
	        //JButton billButton = new JButton("Transaction Info");
	        JButton afButton = new JButton("Insert Product");
	        JButton ufButton = new JButton("Update Product");
	        JButton dlButton = new JButton("Delete Product");
	        JButton tfButton = new JButton("Transaction Info");

	        
	        fkButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	               ProductInfo ii = new ProductInfo();
	                try {
	                    ii.showButtonDemo();
	                } catch (Exception ex) {
	                    ex.printStackTrace();
	                }
	            }
	        });
	       
	        /*tfButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	Transaction1 oi = new Transaction1();
	                try {
	                    oi.showButtonDemo();
	                } catch (Exception ex) {
	                    ex.printStackTrace();
	                } }
	        });*/

	        tfButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	Transaction6 tb = new Transaction6();
	            }
	        });
	        afButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                Insert ef = new Insert();
	                ef.showButtonDemo();
	            }
	        });
	        ufButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                Update uf = new Update();
	                uf.showButtonDemo();
	            }
	        });
	        
	        dlButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                DeleteProduct dl = new DeleteProduct();
	                dl.showButtonDemo();
	            }
	        });
	        controlPanel.add(ufButton);
	        controlPanel.add(afButton);
	        //controlPanel.add(billButton);
	        controlPanel.add(fkButton);
	        controlPanel.add(dlButton);
	        controlPanel.add(tfButton);

	        mainFrame.setVisible(true);
	        mainFrame.setLocationRelativeTo(null);
	    }

	}

