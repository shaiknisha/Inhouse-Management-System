package Inhouse;
import java.awt.*; 
import java.awt.event.*; 
import java.sql.PreparedStatement; 
import java.sql.ResultSet; 
import java.sql.SQLException; 
import javax.swing.*; 
public class ProductInfo { 

		private JFrame mainFrame; 

		 private JLabel headerLabel; 

		 private JPanel controlPanel; 

		 ProductInfo (){ 

		  prepareGUI(); 

		   } 

		public static void main(String[] args) throws SQLException{ 

		      ProductInfo  swingControlDemo = new ProductInfo(); 

		      swingControlDemo.showButtonDemo(); 

		   } 

		 

		   private void prepareGUI(){ 

		      mainFrame = new JFrame("Showing all products"); 

		      mainFrame.setSize(700,400); 

		  mainFrame.getContentPane().setBackground(Color.black); 


		      mainFrame.setLayout(new FlowLayout()); 

		      mainFrame.addWindowListener(new WindowAdapter() { 

		         public void windowClosing(WindowEvent windowEvent){ 

		          
		         } 

		      }); 

		      headerLabel = new JLabel("", JLabel.CENTER); 

		    
		      controlPanel = new JPanel(); 

		      controlPanel.setSize(700,400); 

		      controlPanel.setLayout(new FlowLayout()); 

		      mainFrame.add(headerLabel); 

		      mainFrame.add(controlPanel); 

		      //mainFrame.add(statusLabel); 

		      mainFrame.setVisible(true); 

		   } 

		 

		   public void showButtonDemo() throws SQLException{ 

		      headerLabel.setText("Inhouse Management System"); 

		  headerLabel.setFont(new Font(null, Font.BOLD, 25)); 

		      String[] columnNames = {"PID","Product Name", 

		                        "Price", 

		                        "Quantity" 

		                        }; 

		      Object[][] data = new Object[100][4]; 

		     PreparedStatement pst; 

		       ResultSet rs; 

		            DBConnection con = new DBConnection(); 

		            try{ 

		                pst = con.mkDataBase().prepareStatement("select * from project.products"); 

		                rs = pst.executeQuery(); 

		                int i=0; 

		                while(rs.next()){ 

		                    data[i][0] = rs.getInt("pid"); 

		                    data[i][1] = rs.getString("pname"); 

		                    data[i][2] = rs.getDouble("price"); 

		                    data[i][3] =  rs.getInt("quantity"); 

		                    i++; 

		                } 

		                mainFrame.setVisible(false); 

		            }catch(Exception ex){ 

		                System.out.println(ex); 

		                System.out.println("Error"); 

		                JOptionPane.showMessageDialog(null, "Error !"); 

		            } 

		 

		        JTable table = new JTable(data, columnNames); 

		        table.setSize(400, 400); 

		table.setVisible(true); 

		  //  table.setEnabled(false); 

		      controlPanel.add(new JScrollPane(table, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER)); 

		      //controlPanel.add(table); 

		      mainFrame.setVisible(true); 

		  mainFrame.setLocationRelativeTo(null); 

		   } 

		} 

