package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import org.openqa.selenium.By;

public class BaseTest {
	WebDriver driver = new ChromeDriver();
		
		@BeforeMethod
		
		public void setUp() {
		
			driver.get("https://www.saucedemo.com/");
		    driver.manage().window().maximize();
		    
		    driver.manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(40));
		    
		
		
	}
		
		@AfterMethod
		public void teardown() throws InterruptedException {
			Thread.sleep(500);
			driver.quit();
		}
		

}
