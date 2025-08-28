package stepDefinitions;

import java.util.Properties;

import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.WebDriver;
import org.apache.log4j.Logger;

import pageObjects.AddProductPage;
import pageObjects.Addcustomerpage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class BaseClass {
	public WebDriver driver;
	public LoginPage lp;
	public Addcustomerpage addCust;
	public SearchCustomerPage searchCust;

	public AddProductPage addProd;
	public static Logger logger;
	public static Properties configProp;
	
	public static String randomstring() {
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('a', 'z')  // you can also add 'A','Z' for uppercase
		        .get();

		String email = generator.generate(8) + "@gmail.com";
		System.out.println(email);   // e.g., abcdxyzq@gmail.com
		return email;

	}
}
