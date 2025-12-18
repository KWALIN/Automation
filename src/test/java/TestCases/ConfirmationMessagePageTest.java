package TestCases;

import Base.TestBase;
import Base.WebDriverManager;
import Pages.*;
import Utilities.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ConfirmationMessagePageTest extends TestBase {
    LandingPage landingPage;
    ProductCatalogPage productCatalog;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    ConfirmationMessagePage confirmationMessagePage;

    public ConfirmationMessagePageTest()
    {    super();
    }

    @BeforeMethod
    public void setUp()
    {
        initialize();
        landingPage = new LandingPage();
        productCatalog=landingPage.loginToApplication(prop.getProperty("userID"),prop.getProperty("pword"));
        productCatalog.addProductToCart(prop.getProperty("productName"));
        cartPage = productCatalog.goToCart();
        checkoutPage= cartPage.goToCheckout();
        confirmationMessagePage=checkoutPage.placeOrder();
    }

    @Test
    public void verifyConfirmationTest()
    {
        confirmationMessagePage.verifyConfirmationText();
        Assert.assertTrue(confirmationMessagePage.verifyConfirmationText().equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }
    @AfterMethod
    public void tearDown()
    {
        WebDriverManager.quitBrowser();
    }

}