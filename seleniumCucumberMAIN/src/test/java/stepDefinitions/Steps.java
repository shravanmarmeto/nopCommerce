package stepDefinitions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.addCustomerPage;
import pageObjects.loginPage;
import pageObjects.searchCustomerPage;

public class Steps extends baseClass {
	private static final Logger logger = (Logger) LogManager.getLogger("nopCOmmerce");

	@Before
	public void setup() throws Exception {

		configProp = new Properties();
		FileInputStream f = new FileInputStream(
				"C:\\Users\\shrav\\eclipse-workspace\\seleniumCucumberMAIN\\config.properties");
		configProp.load(f);
		String br = configProp.getProperty("browser");
		if (br.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (br.equalsIgnoreCase("fire")) {
			driver = new FirefoxDriver();
		}
		// before will execute once before the testcase
		logger.info("----launching browser----");
	}

	// webdriver and loginPage object is in base class
	@Given("Launch the browser")
	public void launch_the_browser() {

//		driver = new ChromeDriver();
//		logger.info("----launching browser----");
		lp = new loginPage(driver);
		driver.manage().window().maximize();
	}

	@When("user navigates to login page using url {string}")
	public void user_naviates_to_login_page_using_url(String url) {
		logger.info("----openeing URL----");

		driver.get(url);
	}

	@When("user enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String pass) {
		lp.setEmail(email);
		lp.setPassword(pass);
	}

	@When("click on login")
	public void click_on_login() {
		lp.clickLoginButton();
	}

	@Then("page title should be {string}")
	public void page_title_should_be(String title) {

		if (driver.getPageSource().contains("Login was unsuccessful.")) {
			driver.close();
			logger.info("----login passed----");

			Assert.assertTrue(false);
		} else {
			logger.info("----login failed----");
			Assert.assertEquals(title, driver.getTitle());
		}
	}

	@When("user click on logout")
	public void user_click_on_logout() throws InterruptedException {
		Thread.sleep(3000);

		lp.clickLogoutButton();
		Thread.sleep(3000);
	}

	@Then("close browser")
	public void close_browser() {
		driver.quit();
	}

	// customer feature step definition
	// ------------------------------------------------------------------------------------
	@Then("User can view the Dashboard")
	public void user_can_view_the_dashboard() {
		acp = new addCustomerPage(driver);
		Assert.assertEquals("Dashboard / nopCommerce administration", driver.getTitle());
	}

	@When("user clicks on customer menu")
	public void user_clicks_on_customer_menu() throws InterruptedException {
		Thread.sleep(2000);
		acp.clickOnCustomerMenu();
	}

	@When("click on customer menu icon")
	public void click_on_customer_menu_icon() throws InterruptedException {
		Thread.sleep(2000);
		acp.clickOnCustomerMenuItem();
	}

	@When("click on add new item")
	public void click_on_add_new_item() throws InterruptedException {
		Thread.sleep(2000);
		acp.clickOnAddnew();
		Thread.sleep(2000);

	}

	@Then("User can view add new customer page")
	public void user_can_view_add_new_customer_page() {
		Assert.assertEquals("Add a new customer / nopCommerce administration", driver.getTitle());
	}

	@When("user enters cutomer info")
	public void user_enters_cutomer_info() throws InterruptedException {
		// multiple inputs
		logger.info("----Adding new customer----");

		String email = randomString() + "@gmail.com";
		acp.SetEmail(email);
		acp.SetPassword("1234yui");
		// acp.setCustomerRoles("Guest"); // will keep by default registered
		Thread.sleep(2000);
		acp.setManagerOfVender("Vendor 2");
		acp.setGender("Male");
		acp.setFirstName("Shravan");
		acp.setLastName("Shetty");
		// acp.setDOB("27/7/1998"); // Format: DD/MM/YYYY // Filed is missing
		acp.setCompanyName("QA TOP");
		acp.setAdminContent("Hi.. this is for testing :)");

	}

	@When("click on save button")
	public void click_on_save_button() throws InterruptedException {
		acp.clickOnSave();
		Thread.sleep(2000);
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String string) {
		Assert.assertTrue(driver.findElement(By.tagName("body")).getText()
				.contains("The new customer has been added successfully."));
	}

	// steps for searching a customer using Email ----------------------
	@When("enter customer email")
	public void enter_customer_email() {
		scp = new searchCustomerPage(driver);
		scp.setEmail("admin@yourStore.com");
	}

	@When("click on search button")
	public void click_on_search_button() throws InterruptedException {
		scp.clickSearch();
		Thread.sleep(3000);
	}

	@Then("user should find the email in search table")
	public void user_should_find_the_email_in_search_table() {
		boolean status = scp.searchCustomerByEmail("admin@yourStore.com");
		Assert.assertEquals(true, status);
	}

	// steps for searching a customer using First and last name
	// ------------------------
	@When("enter customer Firstname")
	public void enter_customer_firstname() {
		scp = new searchCustomerPage(driver);
		scp.setFirstName("John");
	}

	@When("enter customer Lastname")
	public void enter_customer_lastname() {
		scp.setLastName("Smith");

	}

	@Then("user should find the Name in search table")
	public void user_should_find_the_name_in_search_table() {
		boolean status = scp.searchCustomerByName("John Smith");
		Assert.assertEquals(true, status);
	}

}
