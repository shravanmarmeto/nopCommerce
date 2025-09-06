package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class addCustomerPage {
	public static WebDriver ldriver;

	public addCustomerPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(ldriver, this);
	}

	By customerMain = By.xpath("//a[@href='#']//p[contains(text(),\"Customers\")]");
	By customersub = By.xpath("//a[@href=\"/Admin/Customer/List\"]//p[contains(text(),\"Customers\")]");
	By addNewButton = By.xpath("//a[@class=\"btn btn-primary\"]");
	By emailTextfield = By.xpath("//input[@id=\"Email\"]");
	By passwordTextfield = By.xpath("//input[@id=\"Password\"]");
	By customerRoles = By.xpath("(//span[@class=\"select2-selection select2-selection--multiple\"])[2]");
	By adminstrators = By.xpath("//li[contains(text(),'Administrators')]");
	By registered = By.xpath("//li[contains(text(),'Registered')]");
	By guests = By.xpath("//li[contains(text(),'Guests')]");
	By vendors = By.xpath("//li[contains(text(),'Vendors')]");
	By venderDropdown = By.xpath("//select[@id=\"VendorId\"]");
	By genderMale = By.id("Gender_Male");
	By genderFemale = By.id("Gender_Female");
	By firstName = By.id("FirstName");
	By lastName = By.id("LastName");
	By dob = By.id("DateOfBirth");
	By companyName = By.id("Company");
	By adminComment = By.id("AdminComment");
	By saveButton = By.xpath("//button[@name=\"save\"]");

	// Action methods
	public String getPageTitle() {
		return ldriver.getTitle();
	}
	public void clickOnCustomerMenu() {
		ldriver.findElement(customerMain).click();
	}

	public void clickOnCustomerMenuItem() {
		ldriver.findElement(customersub).click();
	}

	public void clickOnAddnew() {
		ldriver.findElement(addNewButton).click();
	}

	public void SetEmail(String email) {
		ldriver.findElement(emailTextfield).sendKeys(email);
	}

	public void SetPassword(String pass) {
		ldriver.findElement(passwordTextfield).sendKeys(pass);
	}

	WebElement listItem;

	public void setCustomerRoles(String role) throws InterruptedException {
//		if(!role.equals("Vendors")) {
//			WebElement a = ldriver.findElement(By.xpath("//ul[@class=\"select2-selection__rendered\"]/li/span"));
//			a.clear();
//		}
		WebElement cust=ldriver.findElement(By.xpath("//select[@name=\"SelectedCustomerRoleIds\"]//following-sibling::span"));
		Select s=new Select(cust);
		s.deselectByVisibleText("registered");
		ldriver.findElement(customerRoles).click();

		Thread.sleep(2000);
		if (role.equals("Administrators")) {
			listItem = ldriver.findElement(adminstrators);
		} else if (role.equals("Guests")) {
			listItem = ldriver.findElement(guests);
		} else if (role.equals("Registered")) {
			listItem = ldriver.findElement(registered);
		} else if (role.equals("Vendors")) {
			listItem = ldriver.findElement(vendors);
		}

		// listItem.click();

		JavascriptExecutor js = (JavascriptExecutor) ldriver;
		js.executeScript("arguments[0].click();", listItem);
	}

	public void setManagerOfVender(String value) {
		Select s = new Select(ldriver.findElement(venderDropdown));
		s.selectByVisibleText(value);
	}

	public void setGender(String gender) {
		if (gender.equals("Male")) {
			ldriver.findElement(genderMale).click();
		} else if (gender.equals("Female")) {
			ldriver.findElement(genderFemale).click();
		} else {
			ldriver.findElement(genderMale).click();

		}
	}

	public void setFirstName(String name) {
		ldriver.findElement(firstName).sendKeys(name);
	}

	public void setLastName(String name) {
		ldriver.findElement(lastName).sendKeys(name);
	}

	public void setDOB(String dob) {
		ldriver.findElement(this.dob).sendKeys(dob);
	}

	public void setCompanyName(String name) {
		ldriver.findElement(companyName).sendKeys(name);
	}

	public void setAdminContent(String content) {
		ldriver.findElement(adminComment).sendKeys(content);
	}

	public void clickOnSave() {
		ldriver.findElement(saveButton).click();
	}

}
