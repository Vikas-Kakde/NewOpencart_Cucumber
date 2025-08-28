package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class AddProductPage {
    public WebDriver ldriver;

    public AddProductPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }

    // ===== Locators =====
    By catalogMenu      = By.xpath("//p[normalize-space()='Catalog']");
    By productsMenu     = By.xpath("//p[normalize-space()='Products']");
    By addNewBtn        = By.xpath("//a[normalize-space()='Add new']");
    By productName      = By.xpath("//input[@id='Name']");
    By productShortDesc = By.xpath("//textarea[@id='ShortDescription']");
    By productSKU       = By.xpath("//input[@id='Sku']");
    By saveBtn          = By.xpath("//button[@name='save']");
    By confirmationMsg  = By.cssSelector(".alert-success");

    // ===== Actions =====
    public String getPageTitle()
    {
        return ldriver.getTitle();
    }
    public void clickOnCatalog() {ldriver.findElement(catalogMenu).click();}
    public void clickOnProducts() {ldriver.findElement(productsMenu).click();}
    public void clickAddNew() {ldriver.findElement(addNewBtn).click();}
    public void enterProductInfo(String name, String desc, String sku) {
        ldriver.findElement(productName).clear();
        ldriver.findElement(productName).sendKeys(name);

        ldriver.findElement(productShortDesc).clear();
        ldriver.findElement(productShortDesc).sendKeys(desc);

        ldriver.findElement(productSKU).clear();
        ldriver.findElement(productSKU).sendKeys(sku);
    }

    public void clickSave() {ldriver.findElement(saveBtn).click();}

    public String getConfirmationMessage() {return ldriver.findElement(confirmationMsg).getText();}
}
