package ActionDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionDriver {
    private WebDriver driver;
    private WebDriverWait wait;

    public ActionDriver(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }


    // click element
    public void click(By by)
    {
        waitForElementToBeClickable(by);
        try {
            driver.findElement(by).click();
        } catch (Exception e) {
            System.out.println("element is not clickable "+e.getMessage());
        }
    }
    //wait for element to be clickable
      public void waitForElementToBeClickable(By by)
     {
         try {
             wait.until(ExpectedConditions.elementToBeClickable(by));
         } catch (Exception e) {
             System.out.println("element is not clickable: "+e.getMessage());
         }
     }

     //enter text in an input field
    public void enterText(By by, String value)
    {
        try {
            waitForElementToBeVisible(by);
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(value);
        } catch (Exception e) {
            System.out.println("unable to enter text " +e.getMessage());
        }
    }

    //get text from an input field
    public String getText(By by)
    {
        try {
            waitForElementToBeVisible(by);
            return driver.findElement(by).getText();
        } catch (Exception e) {
            System.out.println("Unable to get text "+e.getMessage());
        }
        return "";
    }

    //compare two texts
    public void compareTexts(By by, String expectedText)
    {
        try {
            waitForElementToBeVisible(by);
            String actualText = driver.findElement(by).getText();
            if(expectedText.equals(actualText)) {
                System.out.println("Text are matching :" + actualText + " equals " + expectedText);
            }  else{
                System.out.println("Text are not matching :" + actualText + " not equals " + expectedText);
                 }

        } catch (Exception e) {
            System.out.println("Unable to compare texts"+e.getMessage());
        }
    }

    //method to check of an element is displayed
    public boolean isDisplayed(By by)
    {
        try {
            waitForElementToBeVisible(by);
            boolean isDisplayed =  driver.findElement(by).isDisplayed();
            if(isDisplayed)
            {
                System.out.println("Element is visible");
                return isDisplayed;
            }
            else
            {
                 System.out.println("System is not displayed");
                 return isDisplayed;
            }
        } catch (Exception e) {
            System.out.println("Element is not displayed"+e.getMessage());
           return false;
        }
    }
 

    //wait for element to be visible
    public void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        } catch (Exception e) {
            System.out.println("element is not visible "+e.getMessage());
        }
    }
    //wait for element to be invisible
    public void waitForElementToBeInvisible(By by)
    {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
        } catch (Exception e) {
            System.out.println("element has not disappeared "+e.getMessage());
        }
    }

}
