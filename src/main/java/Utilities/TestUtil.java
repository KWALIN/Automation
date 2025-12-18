package Utilities;

import Base.TestBase;
import Pages.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class TestUtil extends TestBase
{
    //public WebDriver driver;
    @FindBy(css="[routerlink*='cart']")
   //public static WebElement goToCart;
  //  static By goCart= By.cssSelector("[routerlink*='cart']");
    static By toastMessage = By.cssSelector("#toast-container");

    public static void waitForElementToAppear(By findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public static void waitForElementToDisappear(By findBy)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
    }

    /*public static CartPage goToCart()
    {   waitForElementToAppear(goCart);
        waitForElementToDisappear(toastMessage);
        goToCart.click();
        return new CartPage();
    }*/
}



