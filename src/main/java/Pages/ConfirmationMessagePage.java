package Pages;

import Base.TestBase;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationMessagePage extends TestBase {
    @FindBy(css=".hero-primary")
    public WebElement confirmtxt;
    //Page Factory RO:
    public ConfirmationMessagePage()
    {
        PageFactory.initElements(driver,this);
    }
    //actions:
    public String verifyConfirmationText()
    {
        String confirmMessage = confirmtxt.getText();
        return confirmMessage;
    }
}
