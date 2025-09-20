package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class dbConnectionTwo {


	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver"; 
	static final String DB_URL = "jdbc:mysql://localhost:3306/sys"+"?autoReconnect=true&useSSL=false&allowPublicKeyRetrieval=true";


	// Database credentials
	static final String USER = "root";
	static final String PASS = "MysqlSiAdmin";
    static Connection conn = null;
    static Statement stmt = null;

    public void database(String date, String clientName, String description) throws ClassNotFoundException {

	  try {
		  Class.forName(JDBC_DRIVER);

		  try {
			  conn = DriverManager.getConnection(DB_URL, USER, PASS);
			  stmt = conn.createStatement();

			  String sql = "Insert into sys.fail_clients(Date, Fail_Client_Name, Description) values ('"
			  +date+ "', '" + clientName + "', '" + description + "')";

			  stmt.executeUpdate(sql);
			  conn.close();
			  stmt.close();
		  } catch (SQLException ex) {
			  stmt.close();
			  conn.close();
		  }
	  } catch (SQLException e) {
		  e.printStackTrace();

	  }
  }



}
