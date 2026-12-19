package Inhouse;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Inhouse.Transaction.productCart;
public class Transaction6 extends JFrame 
{
	JTextField quantity, product;
    String[] columnNames = {"Product Name", "Quantity", "Price"};
    JTable cart;
    JLabel totalP = new JLabel();
    Object data[][] = new Object[100][3];
    int i = 0;
    double totalprice = 0;
    ArrayList<productCart> productList = new ArrayList<>();

    Transaction6() {
        JPanel jp1 = new JPanel();
        jp1.setBackground(Color.white);
        this.setLayout(new GridLayout(2,2));
        
        JLabel a = new JLabel("Product Name : ");
        jp1.add(a);
        product = new JTextField(50);
        jp1.add(product);

        JLabel b = new JLabel("Quantity : ");
        jp1.add(b);
        quantity = new JTextField(50);
        jp1.add(quantity);

        JButton ok = new JButton("OK");
        ok.addActionListener(new ActionListener()
        {
        	public void actionPerformed(ActionEvent e)
        	{
        		try
        		{
        		    String productName = product.getText();
                    int productQuantity = Integer.parseInt(quantity.getText());

                    double productPrice = getProductPrice(productName);

                    if (productPrice > 0) {
                        productCart cartItem = new productCart(productName, productQuantity, productQuantity * productPrice);
                        totalprice += cartItem.totalPer;

                        productList.add(cartItem);
                        updateTable();
                        clearInputs();
                    } else {
                        JOptionPane.showMessageDialog(null, "Product not found!");
                    }
                } catch (NumberFormatException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error adding product to cart");
                }
            }
        });
        JPanel jp2=new JPanel();
        jp2.setSize(700,400);
        jp1.add(ok);
        cart = new JTable(data, columnNames);
        cart.setSize(300, 450);
        jp2.setLayout(new FlowLayout());
        jp2.add(totalP);
        jp2.add(new JScrollPane(cart, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER));

        JButton checkOut = new JButton("CheckOut");
        checkOut.setSize(40, 50);
        jp2.add(checkOut);

        checkOut.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayCartDetails();
                double vat = 15;
                double totalWithVat = totalprice + (totalprice * vat / 100);
                JOptionPane.showMessageDialog(null, "Total Cost : " + totalWithVat + "tk with vat " + vat + "%");
                setVisible(false);
            }
        });

        this.add(jp1);
        this.add(jp2);
        this.setSize(600, 550);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private double getProductPrice(String productName) {
        try(Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/Inhouse","root","@456");
        		PreparedStatement pst=connection.prepareStatement("SELECT price FROM products WHERE pname = ?"))
                {
                      pst.setString(1, productName);
                      ResultSet rs = pst.executeQuery();
                       if (rs.next()) 
                    	  {
                            return rs.getDouble("price");
                    	  } 
                     
        			} catch (Exception ex) {
            ex.printStackTrace();
        }
        return -1; 
    }

    private void updateTable() {
        data[i][0] = productList.get(i).name;
        data[i][1] = productList.get(i).quantity;
        data[i][2] = productList.get(i).totalPer;
        i++;

        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        cart.setModel(model);

        totalP.setText("TOTAL Price : " + Double.toString(totalprice) + "tk");
        revalidate();
        repaint();
    }

    private void clearInputs() {
        product.setText("");
        quantity.setText("");
    }

    private void displayCartDetails() {
        int count = 1;
        for (productCart fc : productList) {
            System.out.println(count + ": Product Name : " + fc.name + " Quantity : " + fc.quantity + " Price : " + fc.totalPer + "tk");
            count++;
        }
    }

    class productCart {
        String name;
        double totalPer;
        int quantity;

        productCart(String name, int quantity, double totalPer) {
            this.name = name;
            this.quantity = quantity;
            this.totalPer = totalPer;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Transaction6 tr = new Transaction6();
        });
    }
}

