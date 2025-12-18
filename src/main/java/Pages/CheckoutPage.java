package Pages;

import Base.TestBase;
import Utilities.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends TestBase {
    //Page Factory RO:
    @FindBy(css="input[placeholder='Select Country']")
    WebElement country;
    @FindBy(css=".btnn")
    WebElement btnplaceOrder;
    @FindBy(css=".ta-item:nth-of-type(2)")
    WebElement selectCountry;
    By drpCountryList = By.cssSelector(".ta-results");

    public CheckoutPage()
    {
        PageFactory.initElements(driver,this);
    }

    //action
    public ConfirmationMessagePage placeOrder()
    {
        Actions ac= new Actions(driver);
        ac.moveToElement(country).click().sendKeys("Can").build().perform();
        TestUtil.waitForElementToAppear(drpCountryList);
        selectCountry.click();
        btnplaceOrder.click();
        return new ConfirmationMessagePage();
    }
}
