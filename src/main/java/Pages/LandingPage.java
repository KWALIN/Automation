package Pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends TestBase {

    //Page Factory - OR:
    @FindBy(css="input#userEmail")
    WebElement userEmail;
    @FindBy(css="input#userPassword")
    WebElement userPassword;
    @FindBy(css="input#login")
    WebElement submit;
    @FindBy(xpath="//h1[@class='login-title']")
    WebElement header;

    public LandingPage()
    {
        PageFactory.initElements(driver, this);

    }
    public String validateLandingPageTitle()
    {
        return driver.getTitle();

    }
    public boolean validateLandingPageHeader()
    {
        return header.isDisplayed();
    }
    public ProductCatalogPage loginToApplication(String email, String password)
    {
        userEmail.sendKeys(email);
        userPassword.sendKeys(password);
        submit.click();
      //  ProductCatalogPage productCatalogPage = new ProductCatalogPage(driver);
        return new ProductCatalogPage();
    }




}
