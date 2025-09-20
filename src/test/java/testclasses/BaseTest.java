package testclasses;

import java.io.IOException;
import java.sql.DriverManager;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Optional;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
//import org.openqa.selenium.devtools.v99.network.model.Response;
//import org.openqa.selenium.devtools.v99.network.model.Request;
//import org.openqa.selenium.devtools.v99.log.*;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.BeforeClass;
//import org.openqa.selenium.devtools.idealized.*;
import org.testng.annotations.BeforeSuite;

import utility.AbstractPage;
import utility.GmailOAuthMailer;
import utility.SentMail;
import utility.dbConnection;
//import Utility.ReadMail;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.Iphone;

public class BaseTest {

	public static WebDriver driver;
	public Iphone ps;
	public AbstractPage ap;

	@BeforeSuite
	public void initBrowser() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","D:\\ChromeDrivers\\chromedriver-win64\\chromedriver.exe");

		//WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		//options.addArguments("--incognito");
		options.addArguments("--start-maximized");
		options.addArguments("--remote-allow-origins=*");
		// options.addArguments("download.default_directory=" + downloadPath);
		options.addArguments("enable-automation");
		// options.addArguments("--headless");
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-infobars");
		options.addArguments("--disable-dev-shm-usage");
		options.addArguments("--disable-browser-side-navigation");
		options.addArguments("--disable-gpu");
		options.addArguments("enable-features=NetworkServiceInProcess");
		options.addArguments("disable-features=NetworkService");
		options.addArguments("--force-device-scale-factor=1");
		options.addArguments("--disable-geolocation");

		driver = new ChromeDriver(options);
		driver.get("https://www.amazon.in");
		
		

	}

	@AfterSuite
	public void quitBrowser() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		SentMail mailobj = new SentMail();
//		mailobj.mail("Automation : iPhone 16 pro max list");
//		GmailOAuthMailer.sendMail("shindejagdish674@gmail.com", "Test Mail", "This is a test mail via Gmail OAuth2 + JavaMail!");

		driver.quit();
	}

	@BeforeClass
	public void ObjectCreation() throws IOException, ClassNotFoundException {

		ps = new Iphone(driver);
	    ap = new AbstractPage(driver);

	}

}
