package genericUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class DataBaseUtility {

	
	
	public ResultSet getDataFromDB() throws SQLException {
		

	Connection con = DriverManager.getConnection("jdbc:mysql://49.249.29.4:8888/ninza_hrm", "root@%", "root");

	Statement statement = con.createStatement();
	String q = "select * from project;";
	ResultSet data = statement.executeQuery(q);

	return data;
	}
	public void closeDatabase() throws SQLException {
		Connection con = DriverManager.getConnection("jdbc:mysql://49.249.29.4:8888/ninza_hrm", "root@%", "root");
con.close(); 
	}
}
