package pom;

import org.openqa.selenium.By;

public class Form10minutesMail {
	
	
	public By copyEmailAddress = By.xpath("(//button[@data-clipboard-action='copy'])[2]");
	public By firstName = By.xpath("//*[@id='firstName']");
	public By lastName = By.xpath("//*[@id='lastName']");
	public By userEmail = By.xpath("//*[@id='userEmail']");
	public By gender = By.xpath("//*[@id='gender-radio-1']/following-sibling::label");
	public By phone = By.xpath("//*[@id='userNumber']");
	public By dateOfBirthInput = By.xpath("//*[@id='dateOfBirthInput']");
	public By hobbie = By.xpath("//*[@id='hobbies-checkbox-1']/following-sibling::label");
	public By uploadPicture = By.xpath("//*[@id='uploadPicture']");
	public By currentAddress = By.xpath("//*[@id='currentAddress']");
	public By submit = By.xpath("//*[@id='submit']");
	
}
