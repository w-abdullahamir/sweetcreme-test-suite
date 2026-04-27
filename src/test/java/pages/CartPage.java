/* Student ID_1 :L1F22BSSE0245    Student ID_2 :L1F22BSSE0249   Section: G1  */
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@data-testid='ShoppingBagIcon']")
    WebElement shoppingBagIcon;

    @FindBy(xpath = "//div[@class='hazle-cart-content_cartItemQuantity__ssgkf MuiBox-root blink-style-9yi89j']")
    WebElement cartItemQuantity;

    @FindBy(xpath = "//div[@class='hazle-cart-content_cartItem__21qHV MuiBox-root blink-style-0']//*[@data-testid=\"AddIcon\"]")
    WebElement addIcon;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        PageFactory.initElements(driver, this);
    }

    public void openCart() {
        shoppingBagIcon.click();
    }

    public void verifyProductQuantity(int quantity) {
        Assert.assertEquals(
                cartItemQuantity.getText().trim(),
                String.valueOf(quantity),
                "Product quantity should be equal to cart item quantity");
    }

    public void incrementProductQuantity() {
        addIcon.click();
    }
}