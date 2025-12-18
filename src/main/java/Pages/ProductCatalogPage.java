package Pages;

import Base.TestBase;
import Utilities.TestUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;

import static Utilities.TestUtil.*;

public class ProductCatalogPage extends TestBase {

    //Page Factory
    @FindBy(css=".col-lg-4")
    List<WebElement> products;

    By productsBy = By.cssSelector(".col-lg-4");
    By addToCart = By.cssSelector(".card-body button:last-of-type");
    By toastMessage = By.cssSelector("#toast-container");
    By cartList = By.cssSelector(".cartSection h3");
    By goCart= By.cssSelector("[routerlink*='cart']");
    @FindBy(css="[routerlink*='cart']")
     WebElement goToCart;
    public ProductCatalogPage() {
        PageFactory.initElements(driver,this);
    }

    public List<WebElement> getProductList()
    {
        waitForElementToAppear(productsBy);
        return products;
    }
    public WebElement getProductByName(String productName)
    {
        WebElement prod = getProductList().stream()
                .filter(p->p.findElement(By.cssSelector("b")).getText().equals(productName))
                .findFirst().orElse(null);
        return prod;
    }
    public void addProductToCart(String productName)
    {
        getProductByName(productName).findElement(addToCart).click();
        //TestUtil.waitForElementToDisappear(toastMessage);
    }
    public CartPage goToCart()
    {
        TestUtil.waitForElementToAppear(goCart);
        TestUtil.waitForElementToDisappear(toastMessage);
        goToCart.click();
        return new CartPage();
    }
}


