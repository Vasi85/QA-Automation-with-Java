package D160921_work;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import org.testng.annotations.BeforeClass;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.openqa.selenium.JavascriptExecutor;
import pom.Form10minutesMail;


public class FilingTheForm10minutesMail {
	private WebDriver driver;
	private Form10minutesMail locator;
	private String baseURL;
	private Faker faker;
	private String url;
	private String tenMinutesMail;
	private String clickboardData;

	

	@Test
	public void CheckForBrokenHyperlink() throws UnsupportedFlavorException, IOException {
		driver.get("https://10minemail.com/");
		WebElement copyEmailaAddress = driver.findElement(locator.copyEmailAddress);
		copyEmailaAddress.click();
		
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		Clipboard clipboard = toolkit.getSystemClipboard();
		clickboardData = (String) clipboard.getData(DataFlavor.stringFlavor);
		if(clickboardData != null)
		{
			System.out.println("The copied email address is:" + clickboardData);
		}
		else {
			System.out.println("It seems that the clickboardData is empty");
		}
		((JavascriptExecutor) driver).executeScript("window.open();");
		ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		driver.get(url);

		
		
		WebElement firstName = driver.findElement(locator.firstName);
		firstName.sendKeys(faker.name().firstName());
		WebElement lastName = driver.findElement(locator.lastName);
		lastName.sendKeys(faker.name().lastName());
		WebElement userEmail = driver.findElement(locator.userEmail);
		userEmail.sendKeys(clickboardData);
		WebElement gender = driver.findElement(locator.gender);
		gender.click();
		WebElement phone = driver.findElement(locator.phone);
		phone.sendKeys(faker.phoneNumber().cellPhone().replace(".", "").replace(")", "").replace("-", "").replace("(", "").replace(" ", ""));
		WebElement dateOfBirthInput = driver.findElement(locator.dateOfBirthInput);
		dateOfBirthInput.sendKeys(Keys.CONTROL, "a");
		WebElement hobbie = driver.findElement(locator.hobbie);
		hobbie.click();
		WebElement uploadPicture = driver.findElement(locator.uploadPicture);
		uploadPicture.sendKeys("C://Users//User//Desktop//test.jpg");
		WebElement currentAddress = driver.findElement(locator.currentAddress);
		currentAddress.sendKeys(faker.lorem().sentence(12, 2) + Keys.ENTER + faker.lorem().sentence(24, 2));
		WebElement submit = driver.findElement(locator.submit);
		submit.sendKeys(Keys.ENTER);
 
	}


	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		locator = new Form10minutesMail();
		faker = new Faker();
		baseURL = "https://www.demoqa.com/";
		url = baseURL + "automation-practice-form";
		tenMinutesMail = "https://10minemail.com/";
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(tenMinutesMail);
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
