package utility;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class dbConnection {

	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver"; 
	static final String DB_URL = "jdbc:mysql://localhost:3306/sys"+"?autoReconnect=true&useSSL=false&allowPublicKeyRetrieval=true";


	// Database credentials
	static final String USER = "root";
	static final String PASS = "MysqlSiAdmin";
    static Connection conn = null;
    static Statement stmt = null;

    public void database(int sr_num,String date, String clientName, String businessName, String storeUrl, String homeUrl, String timelineUrl, String offerUrl,String galleryUrl, String mapUrl, String contactUsUrl, String faqUrl, String blogUrl, String additionalUrl) throws ClassNotFoundException {

	  try {
		  Class.forName(JDBC_DRIVER);

		  try {
			  conn = DriverManager.getConnection(DB_URL, USER, PASS);
			  stmt = conn.createStatement();

			  String sql = "Insert into sys.si_write_urls(Sr_No, Date, Client_Name, Business_Name,Storelocator_Url, Home_Url, Timeline_Url, Offer_Url, Gallery_Url, Map_Url, ContactUs_Url, Faq_Url, Blog_Url, Additional_Urls) values ('"
			  + sr_num  + "', '"+date+ "', '" + clientName + "', '" + businessName + "', '" + storeUrl + "', '" + homeUrl + "', '"  + timelineUrl + "', '" +offerUrl+ "', '"+ galleryUrl + "', '" + mapUrl + "', '" +contactUsUrl + "', '"  +faqUrl  + "', '" + blogUrl + "', '" + additionalUrl + "')";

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