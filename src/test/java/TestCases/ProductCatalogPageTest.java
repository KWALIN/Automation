package TestCases;

import Base.TestBase;
import Base.WebDriverManager;
import Pages.LandingPage;
import Pages.ProductCatalogPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class ProductCatalogPageTest extends TestBase {

    ProductCatalogPage productCatalog;
    LandingPage landingPage;

    public ProductCatalogPageTest()
    {
        super();
    }
    @BeforeMethod
    public void setUp()
    {
        initialize();
        landingPage= new LandingPage();
        productCatalog=landingPage.loginToApplication(prop.getProperty("userID"),prop.getProperty("pword"));

    }
    @Test
    public void addProductToCartTest()
    {
        productCatalog.addProductToCart(prop.getProperty("productName"));
    }

    @Test
    public void goToCartPageTest()
    {
        productCatalog.goToCart();
    }
    @AfterMethod
    public void tearDown()
    {
        WebDriverManager.quitBrowser();
    }

}