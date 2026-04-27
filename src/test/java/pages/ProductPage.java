/* Student ID_1 :L1F22BSSE0245    Student ID_2 :L1F22BSSE0249   Section: G1  */
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
    private WebDriver driver;

    @FindBy(xpath = "//button[@aria-label='Add To Cart']//div[text()='Add To Cart']")
    WebElement addToCartButton;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Navigate to product
    public void navigateTo(String url) {
        driver.navigate().to(url);
    }

    // Try to find 'Add to cart' button by common patterns
    public void clickAddToCart() {
        addToCartButton.click();
    }
}