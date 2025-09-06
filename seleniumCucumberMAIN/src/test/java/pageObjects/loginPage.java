package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {

	public loginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "Email")
	@CacheLookup
	WebElement emailTextfield;

	@FindBy(id = "Password")
	@CacheLookup
	WebElement passwordTextfield;

	@FindBy(xpath = "//button[@type='submit']")
	@CacheLookup
	WebElement loginButton;

	@FindBy(linkText = "Logout")
	@CacheLookup
	WebElement logoutButton;

	public void setEmail(String email) {
		emailTextfield.clear();
		emailTextfield.sendKeys(email);
	}

	public void setPassword(String pass) {
		passwordTextfield.clear();
		passwordTextfield.sendKeys(pass);
	}

	public void clickLoginButton() {
		loginButton.click();
	}

	public void clickLogoutButton() {
		logoutButton.click();
	}
}
