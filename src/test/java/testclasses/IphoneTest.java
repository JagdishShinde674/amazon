package testclasses;


import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import extentlisteners.ListenerClass;

public class IphoneTest extends ListenerClass {
	
    @Test()
    public void getUrlsTest() throws InterruptedException, ClassNotFoundException, IOException, SQLException {
    	
    	ps.getPhones();
    }

}
