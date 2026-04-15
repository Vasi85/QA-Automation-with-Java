package D160921_work;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;


public class FilingTheFormFaker {
	private WebDriver driver;
	private String baseURL;
	private Faker faker;

	

	@Test
	public void CheckForBrokenHyperlink() {
		WebElement firstName = driver.findElement(By.xpath("//*[@id='firstName']"));
		firstName.sendKeys(faker.name().firstName());
		WebElement lastName = driver.findElement(By.xpath("//*[@id='lastName']"));
		lastName.sendKeys(faker.name().lastName());
		WebElement userEmail = driver.findElement(By.xpath("//*[@id='userEmail']"));
		userEmail.sendKeys(faker.internet().emailAddress());
		WebElement gender = driver.findElement(By.xpath("//*[@id='gender-radio-1']/following-sibling::label"));
		gender.click();
		WebElement phone = driver.findElement(By.xpath("//*[@id='userNumber']"));
		phone.sendKeys(faker.phoneNumber().cellPhone().replace(".", "").replace(")", "").replace("-", "").replace("(", "").replace(" ", ""));
		WebElement dateOfBirthInput = driver.findElement(By.xpath("//*[@id='dateOfBirthInput']"));
		dateOfBirthInput.sendKeys(Keys.CONTROL, "a");
		WebElement hobbie = driver.findElement(By.xpath("//*[@id='hobbies-checkbox-1']/following-sibling::label"));
		hobbie.click();
		WebElement uploadPicture = driver.findElement(By.xpath("//*[@id='uploadPicture']"));
		uploadPicture.sendKeys("C://Users//User//Desktop//test.jpg");
		WebElement currentAddress = driver.findElement(By.xpath("//*[@id='currentAddress']"));
		currentAddress.sendKeys(faker.lorem().sentence(12, 2) + Keys.ENTER + faker.lorem().sentence(24, 2));
		WebElement submit = driver.findElement(By.xpath("//*[@id='submit']"));
		submit.sendKeys(Keys.ENTER);
 
	}


	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		faker = new Faker();
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "automation-practice-form");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
