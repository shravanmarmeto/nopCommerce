package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import utilities.waitHelper;

public class searchCustomerPage {

	public static WebDriver ldriver;

	waitHelper wait;

	public searchCustomerPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(ldriver, this);
		wait = new waitHelper(ldriver);
	}

	@FindBy(how = How.ID, using = "SearchEmail")
	@CacheLookup
	WebElement emailTextField;

	@FindBy(how = How.ID, using = "SearchFirstName")
	@CacheLookup
	WebElement firstNameTextfField;
	@FindBy(how = How.ID, using = "SearchLastName")
	@CacheLookup
	WebElement LastNameTextfField;
	@FindBy(how = How.ID, using = "SearchRegistrationDateFrom")
	@CacheLookup
	WebElement registrationDateFrom;
	@FindBy(how = How.ID, using = "SearchRegistrationDateTo")
	@CacheLookup
	WebElement registrationDateTo;
	@FindBy(how = How.ID, using = "SearchCompany")
	@CacheLookup
	WebElement searchCompany;
	@FindBy(how = How.ID, using = "SearchIpAddress")
	@CacheLookup
	WebElement searchIpAddress;
	@FindBy(how = How.ID, using = "search-customers")
	@CacheLookup
	WebElement searchButton;
	@FindBy(how = How.XPATH, using = "//table[@id='customers-grid']")
	@CacheLookup
	WebElement table;
	@FindBy(how = How.XPATH, using = "//table[@id='customers-grid']//tbody/tr")
	@CacheLookup
	List<WebElement> tableRows;
	@FindBy(how = How.XPATH, using = "//table[@id='customers-grid']//tbody/tr/td")
	@CacheLookup
	List<WebElement> tableColumns;

	// Action methods
	public void setEmail(String email) {
		wait.waitForElement(emailTextField, 30);
		emailTextField.clear();
		emailTextField.sendKeys(email);
	}

	public void setFirstName(String name) {
		wait.waitForElement(firstNameTextfField, 30);
		firstNameTextfField.clear();
		firstNameTextfField.sendKeys(name);
	}

	public void setLastName(String name) {
		wait.waitForElement(LastNameTextfField, 30);
		LastNameTextfField.clear();
		LastNameTextfField.sendKeys(name);
	}

	public void clickSearch() {
		searchButton.click();
		wait.waitForElement(searchButton, 30);
	}

	public int getNoOfRows() {
		return (tableRows.size());
	}

	public int getNoOfColumns() {
		return (tableColumns.size());
	}

	public boolean searchCustomerByEmail(String email) {
		boolean flag = false;
		for (int i = 1; i <= getNoOfRows(); i++) {
			String emailId = table.findElement(By.xpath("//table[@id='customers-grid']/tbody/tr[" + i + "]/td[2]"))
					.getText();
			System.out.println(emailId);
			if (emailId.equals(email)) {
				flag = true;
			}

		}
		return flag;
	}
	public boolean searchCustomerByName(String Name) {
		boolean flag = false;
		for (int i = 1; i <= getNoOfRows(); i++) {
			String name = table.findElement(By.xpath("//table[@id='customers-grid']/tbody/tr[" + i + "]/td[3]"))
					.getText();
			String name2[] = name.split(" "); //seperating first name and last name 
			String Name2[] =Name.split(" "); //seperating user input firstname and last name 
 			if (name2[0].equals(Name2[0]) && name2[1].equals(Name2[1])) {
				flag = true;
			}

		}
		return flag;
	}
}
