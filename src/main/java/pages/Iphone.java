package pages;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import utility.AbstractPage;
import utility.LocatorReader;
import utility.excelSheetUtility;

public class Iphone {

	static WebDriver driver;

	static LinkedHashMap<String, Double> hm = new LinkedHashMap<String, Double>();

	public Iphone(WebDriver driver) throws IOException {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		excelSheetUtility.headerValues();

	}

	public static void getPhones() throws InterruptedException, IOException {

		AbstractPage.setImplicitWait(driver);

		try {

			WebElement login = driver.findElement(By.xpath(LocatorReader.getLocator("loginButton")));
			if (login.isDisplayed()) {
				login.click();
			}
		} catch (Exception ep) {

		}

		WebElement searchField = driver.findElement(By.xpath(LocatorReader.getLocator("searchField")));
		searchField.sendKeys(LocatorReader.getLocator("searchValue"));

		driver.findElement(By.xpath(LocatorReader.getLocator("searchButton"))).click();

		AbstractPage.setImplicitWait(driver);
		Thread.sleep(8000);

//		AbstractPage.waitForElementVisible(driver, driver.findElement(By.xpath(LocatorReader.getLocator("nextButton"))));
//		AbstractPage.scrollToElement(driver, driver.findElement(By.xpath(LocatorReader.getLocator("nextButton"))));

		List<WebElement> phoneList = driver.findElements(By.xpath(LocatorReader.getLocator("phoneList")));
		List<WebElement> phonePriceList = driver.findElements(By.xpath(LocatorReader.getLocator("phonePrice")));

		System.out.println(phoneList.size());
		System.out.println(phonePriceList.size());

		if (phoneList.size() == phonePriceList.size()) {

			int n = 1;
			for (int i = 0; i < phoneList.size(); i++) {

				String phoneName = phoneList.get(i).getText().toString();
				String phonePrices = phonePriceList.get(i).getText().toString();
				String[] splittedString = phonePrices.split("M.R.P:");
				String priceText = splittedString[0].replaceAll("[^\\d.]", "");
				;
				if (priceText.isEmpty()) {
					priceText = "0";
				}
				double phonePrice = Double.parseDouble(priceText);
				excelSheetUtility.Passcode(n, AbstractPage.getCurrentDate(), "Apple", phoneName, phonePrice);
				n++;
			}

		}

	}

}
