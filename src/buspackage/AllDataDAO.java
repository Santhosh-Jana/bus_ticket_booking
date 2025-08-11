package buspackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class AllDataDAO {

	public void AddDatas(int busno,Date predate) throws ClassNotFoundException, SQLException {

		String query="INSERT INTO allbookings SELECT * FROM booking WHERE busnum = ? AND BookDate = ?";
		String query2="DELETE FROM booking WHERE busnum = ? AND BookDate = ?";
		java.sql.Date sqldate=new java.sql.Date(predate.getTime());
		Connection con = dbConnection.getconnection();
		PreparedStatement  pst=con.prepareStatement(query);
		pst.setInt(1, busno);
		pst.setDate(2, sqldate);
		pst.executeUpdate();
		PreparedStatement pst1=con.prepareStatement(query2);
		pst1.setInt(1, busno);
		pst1.setDate(2, sqldate);
		pst1.executeUpdate();


		System.out.println("");
		System.out.println("Success Fully Delete Yesterday Data ");



	}

	public void AllBooking(int busnum) throws ClassNotFoundException, SQLException {
		String query="select * from allbookings where busnum="+busnum;
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		System.out.println("");
		System.out.println("This is Full Booking Details:");
	    System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
	    System.out.printf("%-15s %-5s %-25s %-15s %-10s %-10s %-12s %-10s %-10s\n",
	        "Customer", "Age", "Mail-ID", "Phone No.", "From", "To", "Booked Date", "BusNo", "Cust_OTP");
	    System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

	    
	    while (rs.next()) {
	        System.out.printf("%-15s %-5d %-25s %-15s %-10s %-10s %-12s %-10s %-10s\n",
	            rs.getString(1),   
	            rs.getInt(2),     
	            rs.getString(3),   
	            rs.getString(4),   
	            rs.getString(5),   
	            rs.getString(6),   
	            rs.getString(7),  
	            rs.getInt(8),   
	            rs.getInt(9));     
		    System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

	    }

	}


	public void Canceldata() throws ClassNotFoundException, SQLException {

		String query="select * from cancelDetails";
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		System.out.println("");
		System.out.println("Full Cancel Details:");
		System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
	    System.out.printf("%-15s %-5s %-25s %-15s %-10s %-10s %-12s %-10s %-10s\n",
	        "Customer", "Age", "Mail-ID", "Phone No.", "From", "To", "Booked Date", "BusNo", "Cust_OTP");
	    System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

	    
	    while (rs.next()) {
	        System.out.printf("%-15s %-5d %-25s %-15s %-10s %-10s %-12s %-10s %-10s\n",
	            rs.getString(1),   
	            rs.getInt(2),     
	            rs.getString(3),   
	            rs.getString(4),   
	            rs.getString(5),   
	            rs.getString(6),   
	            rs.getString(7),  
	            rs.getInt(8),   
	            rs.getInt(9));     
		    System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

	    }




	}


}
