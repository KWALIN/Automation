package TestCases;

import Base.TestBase;
import Base.WebDriverManager;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.LandingPage;
import Pages.ProductCatalogPage;
import Utilities.TestUtil;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartPageTest extends TestBase {
    LandingPage landingPage;
    ProductCatalogPage productCatalog;
    CartPage cartPage;
    CheckoutPage checkoutPage;
    public CartPageTest()
    {
        super();
    }

    @BeforeMethod
    public void setUp()
    {
        initialize();
        landingPage = new LandingPage();
        productCatalog=landingPage.loginToApplication(prop.getProperty("userID"),prop.getProperty("pword"));
        productCatalog.addProductToCart(prop.getProperty("productName"));
        cartPage = productCatalog.goToCart();
    }
    @Test
    public void verifyProductDisplayTest()
    {
        boolean match = cartPage.verifyProductDisplay(prop.getProperty("productName"));
        Assert.assertTrue(match);
    }
    @Test
    public void goToCheckoutTest()
    {
        checkoutPage = cartPage.goToCheckout();
    }

    @AfterMethod
    public void tearDown()
    {
        WebDriverManager.quitBrowser();

    }
}