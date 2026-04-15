package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;


import java.util.concurrent.TimeUnit;

//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
//import Configuration.WaitTypes;

public class  DownLoadFileWithDifferentBrowsers {
	WebDriver driver;
	//WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void DownloadFileOperation() {
	WebElement uploadFileButton = driver.findElement(By.xpath("//*[@id='downloadButton']"));
	uploadFileButton.click();

  }
  @BeforeClass
  public void setUp() {
	  //using Chrome
	 /* driver = new ChromeDriver();
	  ChromeOptions option = new ChromeOptions();
	  Map<String, Object> prefs = new HashMap<String, Object>();
	  prefs.put("dowload.prompt_for_download", false);
	  option.setExperimentalOption("prefs", prefs);
	  */
	  
	  
	  //using FireFox
	  FirefoxProfile profile = new FirefoxProfile();
	  profile.setPreference("browser.download.dir", "C://Users//User//Desktop");
	  profile.setPreference("browser.download.folderList", 2);
	  profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "image/jpeg");
	  profile.setPreference("browser.download.manager.showWhenStarting", false);
	  profile.setPreference("browser.helperApps.neverAsk.openFile", 
			  "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	  profile.setPreference("browser.helpApps.alwaysAsk.force", false);
	  profile.setPreference("browser.download.manager.useWindow", true);
	  profile.setPreference("browser.download.manager.focusWhenStarting", true);
	  profile.setPreference("browser.download.manager.showAlertOnComplete", true);
	  profile.setPreference("browser.download.manager.closeWhenDone", true);
	  FirefoxOptions options = new FirefoxOptions();
	  options.setProfile(profile);
	  driver = new FirefoxDriver(options);
	  
	  
	  
	  baseURL = "https://www.demoqa.com/";
	  //driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
	  driver.get(baseURL + "upload-download");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
