package Pages;

import Base.TestBase;
import Utilities.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends TestBase {

    //Page Factory
    @FindBy(css=".cartSection h3")
    List<WebElement> cartList;

    @FindBy(css=".totalRow button")
    WebElement chkOutButton;

    By cartListBy = By.cssSelector(".cartSection h3");

    public CartPage()
    {
        PageFactory.initElements(driver,this);
    }

    public boolean verifyProductDisplay(String productName)
    {
        TestUtil.waitForElementToAppear(cartListBy);
        boolean match;
        match = cartList.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckoutPage goToCheckout()
    {
        chkOutButton.click();
        return new CheckoutPage();

    }
}
