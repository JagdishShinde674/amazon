package utility;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractPage {

    static WebDriver driver;
  
	public AbstractPage(WebDriver driver) {
		this.driver=driver;
	}

    public static int getImplicitWait() {
        String wait=ConfigReader.getConfig("IMPLICIT_WAIT");
        return (wait!=null) ? Integer.parseInt(wait):20;
    }

    public static void setImplicitWait(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(getImplicitWait()));
    }

    public static int getExplicitWait() {
        String wait = ConfigReader.getConfig("EXPLICIT_WAIT");
        return (wait != null) ? Integer.parseInt(wait) : 20;
    }
    
    public static WebElement waitForElementVisible(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getExplicitWait()));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForElementClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getExplicitWait()));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public static void scrollToElement(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", element);
    }
    
    public static String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return currentDate.format(formatter);
    }
}
