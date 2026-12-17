package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	private By usernameField = By.id("user-name");
	private By passwordField = By.id("password");
	private By LoginButton = By.id("login-button");
	private By productsTitle = By.className("title");
	
	public void enterUsername(String username) {
	    driver.findElement(usernameField).sendKeys(username);
	}	
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
		
	}
	
	public void clicklogin() {
		driver.findElement(LoginButton).click();
	}
	
	public String getProductsTitle() {
        return driver.findElement(productsTitle).getText();
    }
	public LoginPage(WebDriver driver) {
		super(driver);
	
		
		
	}

	
	

}
