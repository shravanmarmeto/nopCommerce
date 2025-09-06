package stepDefinitions;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.WebDriver;

import pageObjects.addCustomerPage;
import pageObjects.loginPage;
import pageObjects.searchCustomerPage;

public class baseClass {

	public WebDriver driver;
	public loginPage lp;
	public addCustomerPage acp;
	public searchCustomerPage scp;
	public Properties configProp;
	//public static Logger log;
	
	
	//we need random string value for email 
	public static String randomString() {
		String generateString1=RandomStringUtils.randomAlphabetic(5);
		return generateString1;
		
	}
}
