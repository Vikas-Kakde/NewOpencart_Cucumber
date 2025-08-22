package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Addcustomerpage {
	
public WebDriver ldriver;
	
	public Addcustomerpage(WebDriver rdriver) {
		ldriver = rdriver;	
		PageFactory.initElements(rdriver, this);
	}

	By lnkCustomers_menu=By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
	
	By lnkCustomers_menuitem=By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");
	
	By btnAddnew=By.xpath("//a[normalize-space()='Add new']");
	
	By txtEmail=By.xpath("//input[@id='Email']");
	By txtPassword=By.xpath("//input[@id='Password']");
	
	By txtFirstName=By.xpath("//input[@id='FirstName']");
	By txtLastName=By.xpath("//input[@id='LastName']");
	
	By txtCompany=By.xpath("//input[@id='Company']");
	By chktax=By.xpath("//input[@id='IsTaxExempt']");
	By txtcustomerRoles = By.xpath("//div[@class='input-group-append input-group-required']//input[@role='searchbox']");

	By lstitemAdministrators = By.xpath("//li[contains(text(),'Administrators')]");
	By lstitemRegistered     = By.xpath("//li[contains(text(),'Registered')]");
	By lstitemGuests         = By.xpath("//li[contains(text(),'Guests')]");
	By lstitemVendors        = By.xpath("//li[contains(text(),'Vendors')]");

	By drpmgrOfVendor  = By.xpath("//*[ @id='VendorId' ]");
	By rdMaleGender    = By.id("Gender_Male");
	By rdFeMaleGender  = By.id("Gender_Female");
	
	By txtAdmincontent = By.xpath("//textarea[@id='AdminComment']");
	
	By btnSave = By.xpath("//button[@name='save']//i[@class='far fa-floppy-disk']");
	
	//Actions Methods
	
	public String getPageTitle()
	{
		return ldriver.getTitle();
	}
	
	public void clickoncustomermenu() {
		ldriver.findElement(lnkCustomers_menu).click();
	}
	
	public void clickoncustomermenuitem() {
		ldriver.findElement(lnkCustomers_menuitem).click();
	}
		
	public void clickonaddnew() {
			ldriver.findElement(btnAddnew).click();
	}
	public void setEmail(String email) {
		ldriver.findElement(txtEmail).sendKeys(email);
	}
	public void setPassword(String pwd) {
		ldriver.findElement(txtPassword).sendKeys(pwd);
	}
	
	public void setCustomerRole(String role) throws InterruptedException
	{
		if(!role.equals("Vendors"))
		{
		ldriver.findElement(By.xpath("//span[@role='presentation']")).click();
		}
						
		WebElement lstitem;

		Thread.sleep(3000);

		if (role.equals("Administrators")) {
		    lstitem = ldriver.findElement(lstitemAdministrators);
		} 
		else if (role.equals("Guests")) {
		    lstitem = ldriver.findElement(lstitemGuests);
		} 
		else if (role.equals("Registered")) {
		    lstitem = ldriver.findElement(lstitemRegistered);
		} 
		else if (role.equals("Vendors")) {
		    lstitem = ldriver.findElement(lstitemVendors);
		} 
		else {
		    lstitem = ldriver.findElement(lstitemGuests);  // default
		}

		lstitem.click();
		
		JavascriptExecutor js =(JavascriptExecutor)ldriver;
		js.executeScript("arguments[0].click();", lstitem);
	}
	
	public void setManagerofVendor(String value)
	{
		Select drp=new Select(ldriver.findElement(drpmgrOfVendor));
		drp.selectByVisibleText(value);
	}
	
	public void setGender(String gender)
	{
		if (gender.equals("Male"))
		{
			ldriver.findElement(rdMaleGender).click();
		}
		else if (gender.equals("Female"))
		{
			ldriver.findElement(rdFeMaleGender).click();
		}
		else
		{
			ldriver.findElement(rdMaleGender).click(); //Default
		}
	}
	
	public void setFirstName(String fname)
	{
		ldriver.findElement(txtFirstName).sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		ldriver.findElement(txtLastName).sendKeys(lname);
	}
	
	public void setCompanyName(String comname)
	{
		ldriver.findElement(txtCompany).sendKeys(comname);
	}
	public void setAdminContent(String content)
	{
		ldriver.findElement(txtAdmincontent).sendKeys(content);
	}
	
	public void clickOnSave()
	{
		ldriver.findElement(btnSave).click();
	}
}
