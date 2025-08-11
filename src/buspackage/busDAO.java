package buspackage;

import java.sql.*;

public class busDAO {

	public void displaybusInfo() throws ClassNotFoundException, SQLException {
		String query = "select * from bus";
		Connection con = dbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs= st.executeQuery(query);
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf("%-15s %-15s %-10s %-15s %-15s %-10s %-20s %-20s %-10s\n",
				"TravelsName", "BusName", "BusNo", "DriverName", "Mobile", "Type", "From", "To", "Capacity");
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");

		while (rs.next()) {
			String type = (rs.getInt(6) == 0) ? "Non-AC" : "AC";

			System.out.printf("%-15s %-15s %-10d %-15s %-15d %-10s %-20s %-20s %-10d\n",
					rs.getString(1),  
					rs.getString(2),  
					rs.getInt(3),  
					rs.getString(4),  
					rs.getLong(5),    
					type,             
					rs.getString(7),  
					rs.getString(8),  
					rs.getInt(9));    
		}
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");


		System.out.println("");
	}

	public int busCapacity(int id) throws ClassNotFoundException, SQLException {
		String query="select busseats from bus where busno="+id;
		Connection con = dbConnection.getconnection();
		Statement st= con.createStatement();
		ResultSet rs= st.executeQuery(query);
		rs.next();
		return rs.getInt(1);

	}



	public void AddBuses(Bus bus) throws ClassNotFoundException, SQLException {

		String query="insert into bus values(?,?,?,?,?,?,?,?,?)";
		Connection con = dbConnection.getconnection();
		PreparedStatement pst=con.prepareStatement(query);
		pst.setString(1,bus.TravelsName );
		pst.setString(2, bus.Busname);
		pst.setInt(3,bus.busno);
		pst.setString(4, bus.busdriver);
		pst.setLong(5, bus.phoneno);
		pst.setBoolean(6, bus.ac);
		pst.setString(7, bus.from);
		pst.setString(8,bus.To);
		pst.setInt(9, bus.busseats);

		pst.executeUpdate();
		System.out.println("");
		System.out.println("Successfully New Bus Add");
	}




	public void Usersearch(String usersearch) throws ClassNotFoundException, SQLException {
		String query = "select * from bus where `To`=?";
		Connection con = dbConnection.getconnection();
		PreparedStatement pst = con.prepareStatement(query);
		pst.setString(1, usersearch);
		ResultSet rs = pst.executeQuery();
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");
		System.out.printf("%-15s %-15s %-10s %-15s %-15s %-10s %-20s %-20s %-10s\n",
				"TravelsName", "BusName", "BusNo", "DriverName", "Mobile", "Type", "From", "To", "Capacity");
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");

		while (rs.next()) {
			String type = (rs.getInt(6) == 0) ? "Non-AC" : "AC";

			System.out.printf("%-15s %-15s %-10d %-15s %-15d %-10s %-20s %-20s %-10d\n",
					rs.getString(1),  
					rs.getString(2),  
					rs.getInt(3),  
					rs.getString(4),  
					rs.getLong(5),    
					type,             
					rs.getString(7),  
					rs.getString(8),  
					rs.getInt(9));    
		}
		System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------");


		System.out.println("");
	}




}
