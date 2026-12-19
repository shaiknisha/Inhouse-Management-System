package Inhouse;
import java.sql.*;

public class Insertion {
	public static void main(String[] args) 
		{
			try
		  {

			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/Inhouse","root","@456");

		    System.out.println("connected to database");

		  /*PreparedStatement preparedStatement=conn.prepareStatement("insert into products values(?,?,?,?)");

			preparedStatement.setString(1,"1");

			preparedStatement.setString(2,"laptop");

		    preparedStatement.setString(3,"80000");

			preparedStatement.setString(4,"50");

			preparedStatement.addBatch();

		    preparedStatement.setString(1,"2");

		    preparedStatement.setString(2,"smartphone");

			preparedStatement.setString(3,"180000");

		    preparedStatement.setString(4,"20");

		    preparedStatement.addBatch();

		    preparedStatement.setString(1,"3");

		    preparedStatement.setString(2,"coffeemaker");

			preparedStatement.setString(3,"5969");

		    preparedStatement.setString(4,"25");

		    preparedStatement.addBatch();

			preparedStatement.setString(1,"4");

			preparedStatement.setString(2,"headphones");

		    preparedStatement.setString(3,"2000");

		    preparedStatement.setString(4,"40");
	        
		    preparedStatement.addBatch();
		    
		    preparedStatement.setString(1,"5");
		    
		    preparedStatement.setString(2,"ricecooker");

		             preparedStatement.setString(3,"3749");

			          preparedStatement.setString(4,"12");

		               preparedStatement.addBatch();

			           preparedStatement.setString(1,"6");

			           preparedStatement.setString(2,"tv");

		                preparedStatement.setString(3,"59999");

             		    preparedStatement.setString(4,"40");

			            preparedStatement.addBatch();

		                preparedStatement.setString(1,"7");

		                preparedStatement.setString(2,"smartwatch");

						preparedStatement.setString(3,"11999");

						preparedStatement.setString(4,"35");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"8");

						preparedStatement.setString(2,"microwave");

						preparedStatement.setString(3,"9499");

						preparedStatement.setString(4,"26");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"9");

						preparedStatement.setString(2,"airfryer");

						preparedStatement.setString(3,"5499");

						preparedStatement.setString(4,"36");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"10");

						preparedStatement.setString(2,"dishwasher");

						preparedStatement.setString(3,"10000");

						preparedStatement.setString(4,"36");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"11");

						preparedStatement.setString(2,"airpurifier");

						preparedStatement.setString(3,"1543");

						preparedStatement.setString(4,"38");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"12");

						preparedStatement.setString(2,"earbuds");

						preparedStatement.setString(3,"5499");

						preparedStatement.setString(4,"52");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"13");

						preparedStatement.setString(2,"vaccumcleaner");

						preparedStatement.setString(3,"6749");

						preparedStatement.setString(4,"46");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"14");

						preparedStatement.setString(2,"hairdryer");

						preparedStatement.setString(3,"1099");

						preparedStatement.setString(4,"32");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"15");

						preparedStatement.setString(2,"electrickettle");

						preparedStatement.setString(3,"1499");

						preparedStatement.setString(4,"26");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"16");

						preparedStatement.setString(2,"portablespeaker");

						preparedStatement.setString(3,"2499");

						preparedStatement.setString(4,"55");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"17");

						preparedStatement.setString(2,"camera");

						preparedStatement.setString(3,"15499");

						preparedStatement.setString(4,"40");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"18");

						preparedStatement.setString(2,"gamingconsole");

						preparedStatement.setString(3,"2549");

						preparedStatement.setString(4,"54");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"19");

						preparedStatement.setString(2,"printer");

						preparedStatement.setString(3,"11499");

						preparedStatement.setString(4,"32");

						preparedStatement.addBatch();

						preparedStatement.setString(1,"20");

						preparedStatement.setString(2,"tablet");

						preparedStatement.setString(3,"35499");

						preparedStatement.setString(4,"23");

						preparedStatement.addBatch();
						
						preparedStatement.setString(1,"21");
						
						preparedStatement.setString(2,"Blender");
						
						preparedStatement.setString(3,"3749.25");
						
						preparedStatement.setString(4,"24");
						
						preparedStatement.addBatch();
						
						preparedStatement.setString(1,"22");
						
	                    preparedStatement.setString(2,"Refrigerator");
						
						preparedStatement.setString(3,"97499.25");
						
						preparedStatement.setString(4,"10");
						
	                    preparedStatement.addBatch();
						
						preparedStatement.setString(1,"23");
						
	                    preparedStatement.setString(2,"Toaster");
						
						preparedStatement.setString(3,"2624.25");
						
						preparedStatement.setString(4,"22");
						
	                    preparedStatement.addBatch();
						
						preparedStatement.setString(1,"24");
						
	                    preparedStatement.setString(2,"Fitness Tracker");
						
						preparedStatement.setString(3,"5999.25");
						
						preparedStatement.setString(4,"32");

						
						preparedStatement.addBatch();
							
					    preparedStatement.setString(1,"25");
							
		                preparedStatement.setString(2,"Projector");
							
					    preparedStatement.setString(3,"37499.25");
							
						preparedStatement.setString(4,"9");
						
						preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"26");
							
		                preparedStatement.setString(2,"Coffee Grinder");
							
					    preparedStatement.setString(3,"2999.25");
							
						preparedStatement.setString(4,"15");
						
	                    preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"27");
							
		                preparedStatement.setString(2,"Robot Vacumm");
							
					    preparedStatement.setString(3,"14999.25");
							
						preparedStatement.setString(4,"17");
						
						preparedStatement.addBatch();
							
					    preparedStatement.setString(1,"28");
								
			            preparedStatement.setString(2,"Water Dispenser");
								
						preparedStatement.setString(3,"8999.25");
								
					    preparedStatement.setString(4,"21");
					    
					    
					    preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"29");
								
			            preparedStatement.setString(2,"Handheld Vacuum");
								
						preparedStatement.setString(3,"5249.25");
								
					    preparedStatement.setString(4,"25");
					    
	                    preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"30");
								
			            preparedStatement.setString(2,"Electric Fan");
								
						preparedStatement.setString(3,"22499.25");
								
					    preparedStatement.setString(4,"399");
					    
	                    preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"31");
								
			            preparedStatement.setString(2,"Gaming Chair");
								
						preparedStatement.setString(3,"5999.26");
								
					    preparedStatement.setString(4,"22");
					    
	                    preparedStatement.addBatch();
						
					    preparedStatement.setString(1,"32");
								
			            preparedStatement.setString(2,"Action Camera");
								
						preparedStatement.setString(3,"2249.25");
								
					    preparedStatement.setString(4,"34");
					    
					    preparedStatement.executeBatch();

					    System.out.println("products inserted");*/
					    
						PreparedStatement preparedStatement1=conn.prepareStatement("insert into customers values(?,?,?,?,?)");

						preparedStatement1.setString(1,"1");

						preparedStatement1.setString(2,"johndoe");

						preparedStatement1.setString(3,"5");

						preparedStatement1.setString(4,"123456789");

						preparedStatement1.setString(5,"john.doe@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"2");

						preparedStatement1.setString(2,"janesmith");

						preparedStatement1.setString(3,"15");

						preparedStatement1.setString(4,"234567893");

						preparedStatement1.setString(5,"janesmith@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"3");

						preparedStatement1.setString(2,"bob");

						preparedStatement1.setString(3,"10");

						preparedStatement1.setString(4,"9834892021");

						preparedStatement1.setString(5,"bob.doe@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"4");

						preparedStatement1.setString(2,"Robert Johnson");

						preparedStatement1.setString(3,"3");

						preparedStatement1.setString(4,"5551234567");

						preparedStatement1.setString(5,"robert.jonhson@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"5");

						preparedStatement1.setString(2,"ashley summers");

						preparedStatement1.setString(3,"13");

						preparedStatement1.setString(4,"5551245677");

						preparedStatement1.setString(5,"ashley.summers@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"6");

						preparedStatement1.setString(2,"emily davis");

						preparedStatement1.setString(3,"10");

						preparedStatement1.setString(4,"7778888999");

						preparedStatement1.setString(5,"emily.davis@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"7");

						preparedStatement1.setString(2,"micheal willaims");

						preparedStatement1.setString(3,"18");

						preparedStatement1.setString(4,"6666333222");

						preparedStatement1.setString(5,"micheal.davis@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"8");

						preparedStatement1.setString(2,"carol jones");

						preparedStatement1.setString(3,"10");

						preparedStatement1.setString(4,"7773332999");

						preparedStatement1.setString(5,"carol.jones@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"9");

						preparedStatement1.setString(2,"emma haris");

						preparedStatement1.setString(3,"15");

						preparedStatement1.setString(4,"5559290591");

						preparedStatement1.setString(5,"emma.haris@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.setString(1,"10");

						preparedStatement1.setString(2,"frank taylor");

						preparedStatement1.setString(3,"10");

						preparedStatement1.setString(4,"7778888654");

						preparedStatement1.setString(5,"frank.taylor@gmail.com");

						preparedStatement1.addBatch();

						preparedStatement1.executeBatch();

						System.out.println("data entered");

						PreparedStatement preparedStatement2=conn.prepareStatement("insert into orders values(?,?,?,?,?,?,?,?)");

						preparedStatement2.setString(1,"1");

						preparedStatement2.setString(2,"1");

						preparedStatement2.setString(3,"11");

						preparedStatement2.setString(4,"15-05-2023");

						preparedStatement2.setString(5,"37");
						
						preparedStatement2.setString(6,"CreditCard");
						
						preparedStatement2.setString(7,"1543");
						
						preparedStatement2.setString(8,"Yes");
						

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"2");

						preparedStatement2.setString(2,"2");

						preparedStatement2.setString(3,"20");

						preparedStatement2.setString(4,"20-08-2023");

						preparedStatement2.setString(5,"22");
						
						preparedStatement2.setString(6,"Cash");
						
						preparedStatement2.setString(7,"35499");
						
						preparedStatement2.setString(8,"No");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"3");

						preparedStatement2.setString(2,"3");

						preparedStatement2.setString(3,"2");

						preparedStatement2.setString(4,"02-10-2023");

						preparedStatement2.setString(5,"19");
						
						preparedStatement2.setString(6,"DebitCard");
						
						preparedStatement2.setString(7,"18000");
						
						preparedStatement2.setString(8,"Yes");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"4 ");

						preparedStatement2.setString(2,"4");

						preparedStatement2.setString(3,"18");

						preparedStatement2.setString(4,"11-30-2023");

						preparedStatement2.setString(5,"53");
						
						preparedStatement2.setString(6,"OnlineWallet");
						
						preparedStatement2.setString(7,"2549");
						
						preparedStatement2.setString(8,"No");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"5");

						preparedStatement2.setString(2,"5");

						preparedStatement2.setString(3,"5");

						preparedStatement2.setString(4,"12-05-2023");

						preparedStatement2.setString(5,"11");
						preparedStatement2.setString(6,"CreditCard");
						preparedStatement2.setString(7,"3749");
						preparedStatement2.setString(8,"Yes");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"6");

						preparedStatement2.setString(2,"6");

						preparedStatement2.setString(3,"6");

						preparedStatement2.setString(4,"14-03-2023");

						preparedStatement2.setString(5,"54");
						preparedStatement2.setString(6,"DebitCard");
						preparedStatement2.setString(7,"2499");
						preparedStatement2.setString(8,"No");
						
						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"7");

						preparedStatement2.setString(2,"7");

						preparedStatement2.setString(3,"10");

						preparedStatement2.setString(4,"28-06-2023");

						preparedStatement2.setString(5,"35");
						preparedStatement2.setString(6,"Cash");
						preparedStatement2.setString(7,"2499");
						preparedStatement2.setString(8,"No");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"8");

						preparedStatement2.setString(2,"8");

						preparedStatement2.setString(3,"3");

						preparedStatement2.setString(4,"14-03-2023");

						preparedStatement2.setString(5,"24");
						preparedStatement2.setString(6,"OnlineWallet");
						preparedStatement2.setString(7,"5969");
						preparedStatement2.setString(8,"No");

						preparedStatement2.addBatch();

						preparedStatement2.setString(1,"9");

						preparedStatement2.setString(2,"9");

						preparedStatement2.setString(3,"4");

						preparedStatement2.setString(4,"22-07-2023");

						preparedStatement2.setString(5,"39");
						
						preparedStatement2.setString(6,"CreditCard");
						
						preparedStatement2.setString(7,"2000");

						preparedStatement2.setString(8,"Yes");

						preparedStatement2.addBatch();

						preparedStatement2.executeBatch();

						System.out.println("Data inserted");

						}

						catch(Exception e)

						{

						System.out.println("error occured");

						}

						}

					}
