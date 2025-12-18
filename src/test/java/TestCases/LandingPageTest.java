package TestCases;

import Base.TestBase;
import Base.WebDriverManager;
import Pages.LandingPage;
import Pages.ProductCatalogPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class LandingPageTest extends TestBase{

    LandingPage landingPage;
    ProductCatalogPage productCatalogPage;
    public LandingPageTest()
    {
        super();
    }

    @BeforeMethod

    public void setUp()
    {
       initialize();
       landingPage = new LandingPage();
    }

    @Test
    public void validateLandingPageTest()
    {
        String title = landingPage.validateLandingPageTitle();
        Assert.assertEquals(title, "Let's Shop");
    }


    @Test
    public void  landingPageHeaderTest()
    {
        boolean flag= landingPage.validateLandingPageHeader();
        Assert.assertTrue(flag);
    }

    @Test(dataProvider = "getData")
    public void loginApplicationTest(ConcurrentHashMap<String,String>input) throws IOException
    {
       productCatalogPage = landingPage.loginToApplication(prop.getProperty(input.get("email")),prop.getProperty(input.get("password")));

    }

    @DataProvider
    public Object[][] getData()
    {
      ConcurrentHashMap<String,String> map = new ConcurrentHashMap<String,String>();
      map.put("email","userID");
      map.put("password","pword");

      ConcurrentHashMap<String,String> map1 = new ConcurrentHashMap<String,String>();
      map1.put("email","userID");
      map1.put("password","pword");

      return new Object[][] {{map},{map1}};

      // return new String[][] {{"email","password"},{"email","password"}};

    }

    @AfterMethod
    public void tearDown()

    {
        WebDriverManager.quitBrowser();
    }
}


