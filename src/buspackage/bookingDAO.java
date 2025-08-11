package buspackage;
import java.util.Date;
import java.sql.*;
public class bookingDAO {

	Booking book=new Booking();
	public int getBookedCount(int busno,Date date) throws ClassNotFoundException, SQLException {

		String query ="select count(customername) from booking where busnum=? and BookDate=?";  
		Connection con = dbConnection.getconnection();
		PreparedStatement pst=con.prepareStatement(query);
		java.sql.Date sqldate=new java.sql.Date(date.getTime());
		pst.setInt(1, busno);
		pst.setDate(2, sqldate);
		ResultSet rs= pst.executeQuery();
		rs.next();

		return rs.getInt(1);

	}

	public void addbooking(Booking book) throws ClassNotFoundException, SQLException {
		String query="insert into booking values(?,?,?,?,?,?,?,?,?)";
		Connection con = dbConnection.getconnection();
		java.sql.Date sqldate=new java.sql.Date(book.date.getTime());
		PreparedStatement pst=con.prepareStatement(query);
		pst.setString(1,book.name);
		pst.setInt(2, book.age);
		pst.setString(3,book.mail_id);
		pst.setLong(4, book.phone_no);
		pst.setString(5, book.From);
		pst.setString(6, book.To);
		pst.setDate(7, sqldate);
		pst.setInt(8, book.busno);
		pst.setInt(9, book.OTP);


		pst.executeUpdate();

	}
	public void Cancelticket(int unique) throws ClassNotFoundException, SQLException {
		String query="delete from booking where OTP="+unique;
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		st.executeUpdate(query);
		System.out.println("Successfully Cancelling Your Ticket");
		System.out.println("");

	}

	public void BUSPassengersInFo(int busno) throws ClassNotFoundException, SQLException {
		String query="select * from booking where busnum="+busno;
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		System.out.println("");
		System.out.println("This is Current Customer Booking Details:");
		System.out.println("----------------------------------------------------------------------------------------------------------------------");
		System.out.printf("%-15s %-5s %-25s %-15s %-10s %-10s %-12s %-10s %-10s\n",
			    "Customer", "Age", "Mail-ID", "Phone No.", "From", "To", "Booked Date", "BusNo", "Cust_OTP");
			System.out.println("----------------------------------------------------------------------------------------------------------------------");

			while(rs.next()) {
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
			    System.out.println("----------------------------------------------------------------------------------------------------------------------");
			}

	}

	public void ChangeDate(int busn,int uniqu,Date date) throws ClassNotFoundException, SQLException {
		String query="UPDATE booking SET BookDate =?  WHERE OTP=?";
		Connection con = dbConnection.getconnection();

		java.sql.Date sqldate=new java.sql.Date(date.getTime());
		PreparedStatement pst=con.prepareStatement(query);
		pst.setDate(1, sqldate);
		pst.setInt(2, uniqu);
		pst.executeUpdate();
		System.out.println("Successfully date cahnged");
	}




	public void Cancelpersons(int otp , String reason) throws ClassNotFoundException, SQLException {

		String query  ="select * from booking where OTP="+otp;
		String query2= "insert into canceldetails values(?,?,?,?,?,?,?,?,?,?)";
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		if(rs.next()) {
			PreparedStatement pst=con.prepareStatement(query2);
			pst.setString(1,rs.getString("customername"));
			pst.setInt(2, rs.getInt("age"));
			pst.setString(3,rs.getString("mailId"));
			pst.setLong(4, rs.getLong("phoneNo"));
			pst.setString(5, rs.getString("From"));
			pst.setString(6, rs.getString("To"));
			pst.setDate(7,rs.getDate("BookDate"));
			pst.setInt(8, rs.getInt("busnum"));
			pst.setInt(9, rs.getInt("OTP"));
			pst.setString(10, reason);

			pst.executeUpdate();
			
			//canceling based on uniqu number
			book.Cancelling(otp);

		}
		else {
			System.out.println("somethink is wrong try again ");
		}
		
		
		

	}


}






