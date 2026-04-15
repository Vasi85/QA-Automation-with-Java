package D160921_work;

import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import org.testng.annotations.BeforeClass;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import pom.Form10minutesMail1;
import Configuration.OtherMethod;
import Configuration.MainMethod;


public class FilingTheForm10minutesMail1 {
	private WebDriver driver;
	private Form10minutesMail1 page; //page=element
	private OtherMethod om;
	private MainMethod mm;
	private String baseURL;
	private Faker faker;
	private String url;
	private String tenMinutesMail;
	private String clickboardData;

	

	@Test
	public void CheckForBrokenHyperlink() throws UnsupportedFlavorException, IOException {
		
		mm.navigateUrl(tenMinutesMail, page.copyEmailAddress);
		
		page.copyEmailAddress.click();
		
		
		clickboardData = om.clickboardData();
		mm.openNewBrowserTab(1, url, page.firstName);
		
		mm.fillWithText(faker.name().firstName(), page.firstName);
		mm.fillWithText(faker.name().lastName(), page.lastName);
		mm.fillWithText(clickboardData, page.userEmail);
		mm.clickCheckRadioButton(page.gender);
		mm.fillWithText(faker.name().lastName(), page.lastName);
		mm.fillWithText(faker.phoneNumber().cellPhone().replace(".", "").replace(")", "").replace("-", "").replace("(", "").replace(" ", ""), page.phone);
		page.dateOfBirthInput.sendKeys(Keys.CONTROL, "a");
		mm.fillWithText("09 Oct 2021", page.dateOfBirthInput);
		page.dateOfBirthInput.sendKeys("09 Oct 2021");
		page.dateOfBirthInput.sendKeys(Keys.ESCAPE);
		mm.clickCheckRadioButton(page.hobbie);
		mm.fillWithText("C://Users//User//Desktop//test.jpg", page.uploadPicture);
		mm.fillWithText(faker.lorem().sentence(12, 2) + Keys.ENTER + faker.lorem().sentence(24, 2), page.currentAddress);
		page.submit.sendKeys(Keys.ENTER);
 
	}


	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		page = new Form10minutesMail1(driver);
		om = new OtherMethod();
		mm = new MainMethod(driver);
		faker = new Faker();
		baseURL = "https://www.demoqa.com/";
		url = baseURL + "automation-practice-form";
		tenMinutesMail = "https://10minemail.com/";
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
