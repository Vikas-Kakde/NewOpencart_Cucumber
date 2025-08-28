package stepDefinitions;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pageObjects.Addcustomerpage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;
import pageObjects.AddProductPage;

public class Steps extends BaseClass {
	
	@Before
	public void setup() throws IOException
	{
		
		logger = Logger.getLogger("nopComemrce");
		PropertyConfigurator.configure("Log4j.properties");
		//Reading Properties file
		
		configProp=new Properties();
		FileInputStream ConfigPropfile=new FileInputStream("config.properties");
		configProp.load(ConfigPropfile);
				
		String br=configProp.getProperty("browser");
		
		if(br.equals("chrome"))
		{
			System.setProperty("webdriver.chrome.driver",configProp.getProperty("chromepath"));
			driver=new ChromeDriver();
		}
		
		else if(br.equals("firefox"))
		{
			System.setProperty("webdriver.gecko.driver",configProp.getProperty("firefoxpath"));
			driver=new FirefoxDriver();
		}
		
		else if(br.equals("ie"))
		{
			System.setProperty("webdriver.ie.driver",configProp.getProperty("iepath"));
			driver=new InternetExplorerDriver();
		}
		
	   logger.info("*********Launching Browser*********");
	}
	
	@Given("User Launch Chrome browser")
	public void user_launch_chrome_browser() {
		
		
	   lp=new LoginPage(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
		logger.info("*********Opening URL*********");
	    driver.get(url);
	    driver.manage().window().maximize();
	}

	@When("User enters Email as {string} and Password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
		logger.info("*********Providing login details*********");
		lp.setUserName(email);
		lp.setPassword(password);
	}

	@When("Click on Login")
	public void click_on_login() throws InterruptedException {
		logger.info("*********Started login process*********");
		lp.clickLogin();
	   Thread.sleep(3000);
	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String title) {
		
		if(driver.getPageSource().contains("Login was unsuccessful.")) {
			driver.close();
			logger.info("*********Login Failed*********");
			assertTrue(false);
		}else {
			logger.info("*********Login Passed*********");
			assertEquals(title, driver.getTitle());
		}
	   
	}

	@When("User click on Log out link")
	public void user_click_on_log_out_link() throws InterruptedException {
	    
	    lp.clickLogout();
	    Thread.sleep(1000);
	}

	@Then("Close browser")
	public void close_browser() {
		logger.info("*********Closing Browser*********");
		driver.close();
	}
	
	//Customers Feature Step Definition
	@Then("User can view Dashboard")
	public void user_can_view_dashboard() throws InterruptedException {
	    addCust=new Addcustomerpage(driver);
	    assertEquals("Dashboard / nopCommerce administration", addCust.getPageTitle());
	    Thread.sleep(2000);
	}

	@When("User click on customers Menu")
	public void user_click_on_customers_menu() throws InterruptedException {
	   addCust.clickoncustomermenu();
	   Thread.sleep(3000);
	}

	@When("click on customers Menu Item")
	public void click_on_customers_menu_item() throws InterruptedException {
	    addCust.clickoncustomermenuitem();
	    Thread.sleep(3000);
	}

	@When("click on Add new button")
	public void click_on_add_new_button() {
	    addCust.clickonaddnew();
	}

	@Then("User can view Add new customer page")
	public void user_can_view_add_new_customer_page() {
		assertEquals("Add a new customer / nopCommerce administration", addCust.getPageTitle());
	}

	@When("User enter customer info")
	public void user_enter_customer_info() throws InterruptedException {
		logger.info("*********Adding new customer*********");
		String email=randomstring();
	   addCust.setEmail(email);
	   addCust.setPassword("test123");
	   addCust.setGender("Male");
	   addCust.setCustomerRole("Guest");
	   Thread.sleep(3000);
	   
	   addCust.setManagerofVendor("Vendor 2");
	   addCust.setFirstName("Test");
	   addCust.setLastName("Test");
	   addCust.setCompanyName("XYZ");
	   addCust.setAdminContent("This is for testing");
	   
	}

	@When("click on Save button")
	public void click_on_save_button() throws InterruptedException {
		logger.info("*********Saving Customer Data*********");
		addCust.clickOnSave();
	    Thread.sleep(2000);
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String msg) 
	{
		assertTrue(driver.findElement(By.tagName("body")).getText()
		.contains("The new customer has been added successfully.")); 
	
	}
	
	//Steps for searching a customer by email id...
	
	@Then("Enter customer Email")
	public void enter_customer_email() {
		logger.info("*********Searching Customer by email id*********");
		searchCust= new SearchCustomerPage(driver);
	    searchCust.setEmail("victoria_victoria@nopCommerce.com");
	}

	@When("click on search button")
	public void click_on_search_button() throws InterruptedException {
	  searchCust.clickSearch();
	  Thread.sleep(3000);
	}

	@Then("User should found Email in the search table")
	public void user_should_found_email_in_the_search_table() {
	    boolean status =searchCust.searchCustomerByEmail("l2odvssp@gmail.com");
	    assertEquals(true, status);
	}
	
	// Steps for searching a customer by using FirstName and LastName
	
	@Then("Enter customer FirstName")
	public void enter_customer_first_name() {
		logger.info("*********Searching Customer By Name*********");
		searchCust= new SearchCustomerPage(driver);
		searchCust.SetFirstName("Victoria");
	}

	@Then("Enter customer LastName")
	public void enter_customer_last_name() {
	   searchCust.SetLastName("Terces");
	}

	@Then("User should found Name in the search table")
	public void user_should_found_name_in_the_search_table() {
	   boolean status= searchCust.searchCustomerByName("Victoria Terces");
	   assertEquals(true,status);
	}

	// Steps for adding new product
	@Then("User click on Catalog")
	public void user_click_on_catalog() throws InterruptedException {
		addProd=new AddProductPage(driver);
		addProd.clickOnCatalog();
		Thread.sleep(3000);
	}

	@Then("Click on Products")
	public void click_on_products() throws InterruptedException {
		addProd.clickOnProducts();
		Thread.sleep(3000);
	}

	@Then("click on Add new button of product")
	public void click_on_add_new_button_of_product() throws InterruptedException {
		addProd.clickAddNew();
		Thread.sleep(3000);
	}

	@Then("User can view Add new product page")
	public void user_can_view_add_new_product_page() throws InterruptedException {
		assertEquals("Add a new product / nopCommerce administration", addProd.getPageTitle());
		Thread.sleep(3000);

	}

	@When("User enter product info")
	public void user_enter_product_info() throws InterruptedException {
		addProd.enterProductInfo("Test Product", "This is a test product", "SKU1234");
		Thread.sleep(2000);
	}

	@When("click on Save button of product")
	public void click_on_save_button_of_product() {
		addProd.clickSave();
	}

	@Then("User can view product confirmation message {string}")
	public void user_can_view_product_confirmation_message(String expectedMsg) {

		assertTrue(driver.findElement(By.cssSelector(".alert-success")).getText()
				.contains("The new product has been added successfully."));
			}

}
