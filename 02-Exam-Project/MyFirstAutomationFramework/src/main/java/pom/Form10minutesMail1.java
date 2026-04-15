package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Form10minutesMail1 {
	
	WebDriver driver;
	
	public Form10minutesMail1(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver, this);
	}

	
	@FindBy(xpath = "(//button[@data-clipboard-action='copy'])[2]")
	public WebElement copyEmailAddress;
	
	@FindBy(id = "firstName")
	public WebElement firstName;
	
	@FindBy(id = "lastName")
	public WebElement lastName;
	
	@FindBy(id = "userEmail")
	public WebElement userEmail;
	
	@FindBy(xpath = "//*[@id='gender-radio-1']/following-sibling::label")
	public WebElement gender;
	
	@FindBy(id = "userNumber")
	public WebElement phone;
	
	@FindBy(id = "dateOfBirthInput")
	public WebElement dateOfBirthInput;
	
	@FindBy(xpath = "//*[@id='hobbies-checkbox-1']/following-sibling::label")
	public WebElement hobbie;
	
	@FindBy(id = "uploadPicture")
	public WebElement uploadPicture;
	
	@FindBy(id = "currentAddress")
	public WebElement currentAddress;
	
	@FindBy(id = "submit")
	public WebElement submit;
	
	@FindBy(xpath = "//*[@class='practice-form-wrapper']/h5")
	public WebElement very;
	
	//*[@class='practice-form-wrapper']/h5
}
