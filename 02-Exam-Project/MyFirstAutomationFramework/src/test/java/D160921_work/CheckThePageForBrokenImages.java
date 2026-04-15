package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class CheckThePageForBrokenImages {
	WebDriver driver;
	String baseURL;
	public static String status = "passed";

	@Test
	public void CheckForBrokenImages() {
		Integer brokenImageCounter = 0;
		try {
			brokenImageCounter = 0;
			List<WebElement> image_list = driver.findElements(By.tagName("img"));
			System.out.println("The page contains" + image_list.size() + "images");
			for (WebElement img:image_list) {
				if (img != null) {
					if (img.getAttribute("naturalWidth").equals("0")) {
						System.out.println(img.getAttribute("outerHTML" + "is broken."));
						brokenImageCounter++;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			status = "failed";
			System.out.println(e.getMessage());
		}
		status = "passed";
		System.out.println("The page" + baseURL + "broken" + "has" + brokenImageCounter + "broken images");
		
	}

	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "broken");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
