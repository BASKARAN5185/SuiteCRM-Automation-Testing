package crm.demo.suiteondemand.com;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public WebDriver driver;

	@BeforeClass
	public void setup() {

		// WebDriver Manager Setup
		WebDriverManager.chromedriver().setup();

		// ChromeDriver Setup
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");

	}

	@Test
	public void test() {
		System.out.println("Opened Browser successfully");
	}

	@AfterClass
	public void teardown() {

		// Driver null close the browser
		if (driver != null) {
			driver.quit();
		}

	}

}
