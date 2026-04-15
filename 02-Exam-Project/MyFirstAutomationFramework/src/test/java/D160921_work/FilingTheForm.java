package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;


public class FilingTheForm {
	private WebDriver driver;
	private String baseURL;

	

	@Test
	public void CheckForBrokenHyperlink() {
		WebElement firstName = driver.findElement(By.xpath("//*[@id='firstName']"));
		firstName.sendKeys("John");
		WebElement lastName = driver.findElement(By.xpath("//*[@id='lastName']"));
		lastName.sendKeys("Doe");
		WebElement userEmail = driver.findElement(By.xpath("//*[@id='userEmail']"));
		userEmail.sendKeys("testerTesterov@test.com");
		WebElement gender = driver.findElement(By.xpath("//*[@id='gender-radio-1']/following-sibling::label"));
		gender.click();
		WebElement phone = driver.findElement(By.xpath("//*[@id='userNumber']"));
		phone.sendKeys("4156746531");
		WebElement dateOfBirthInput = driver.findElement(By.xpath("//*[@id='dateOfBirthInput']"));
		dateOfBirthInput.sendKeys("08 Oct 2021");
		WebElement hobbie = driver.findElement(By.xpath("//*[@id='hobbies-checkbox-1']/following-sibling::label"));
		hobbie.click();
		WebElement uploadPicture = driver.findElement(By.xpath("//*[@id='uploadPicture']"));
		uploadPicture.sendKeys("C://Users//User//Desktop//test.jpg");
		WebElement currentAddress = driver.findElement(By.xpath("//*[@id='currentAddress']"));
		currentAddress.sendKeys("test" + Keys.ENTER + "test");
		WebElement submit = driver.findElement(By.xpath("//*[@id='submit']"));
		submit.sendKeys(Keys.ENTER);
 
	}


	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "automation-practice-form");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
