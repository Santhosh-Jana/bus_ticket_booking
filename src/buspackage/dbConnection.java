package buspackage;

import java.sql.*;
import java.sql.SQLException;

public class dbConnection {
	private static final String  url="jdbc:mysql://localhost:3306/busticket";
	private static final String username="root";
	private static final String password="Jana@2003";
	
	public static Connection getconnection() throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(url,username,password);
	}
}
