package fullstack;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class gdk {

	public static void main(String[] args) throws SQLException
	{
	create();
	}
	public static void create() throws SQLException{
		String url="jdbc:mysql//localhost:3306/projects";
		String username ="root";
		String password="harsha@123";
		String z="create table cse(RNO,NAME,MARKS);";
		Connection c=DriverManager.getConnection(url,username,password);
		Statement s=c.createStatement();
		s.executeUpdate(z);
		
	

	}
}

