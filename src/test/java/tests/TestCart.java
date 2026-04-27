/* Student ID_1 :L1F22BSSE0245    Student ID_2 :L1F22BSSE0249   Section: G1  */
package tests;

import base.BaseTest;
import config.ConfigReader;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ContactPage;
import pages.HomePage;
import pages.ProductPage;
import utils.Utils;

public class TestCart extends BaseTest {
    @Test
    public void addProductAndVerifyCart() throws InterruptedException {
        HomePage home = new HomePage(driver);
        // Step 1: Opens baseUrl from config.properties
        home.open();
        home.selectLocation(); // Selects location Lahore...

        Thread.sleep(2000); // To easily view changes
        ProductPage product = new ProductPage(driver);
        product.navigateTo(ConfigReader.getProperty("productUrl"));
        // Step 2: Add, the opened url product, to cart
        product.clickAddToCart();
        Thread.sleep(3000);

        // Step 3: Cart details Verification
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();

        Thread.sleep(2000);
        cartPage.verifyProductQuantity(1);

        // Step 4: Increment quantity
        cartPage.incrementProductQuantity();
        Thread.sleep(3000);
        cartPage.verifyProductQuantity(2);

        cartPage.incrementProductQuantity();
        Thread.sleep(3000);
        cartPage.verifyProductQuantity(3);

        // Step 5: Take screenshot
        Utils.takeScreenshot(driver, "target/screenshots/cart_test_result.png");

        // Contact Page...
        String cartTab = driver.getWindowHandle(); // Save the Cart Tab ID
        driver.switchTo().newWindow(WindowType.TAB);
        ContactPage contact = new ContactPage(driver);
        // Step 6: Navigate to specified link
        contact.open();

        // Step 7: Fill the form
        String dummyFilePath = System.getProperty("user.dir") + "/src/test/resources/dummy.txt";
        contact.fillForm("John", "Doe", "test@example.com", "This software testing course has been incredibly insightful. The transition from manual concepts to Selenium Page Factory implementation is explained very clearly and effectively.", dummyFilePath);

        // Verify submission
        // This may sometimes fail based on how the success is shown and if the internet is slow for the output
        Assert.assertTrue(contact.isSuccessMessageDisplayed(), "Form submission failed!");

        // Step 8: Take screenshot after submission
        Utils.takeScreenshot(driver, "target/screenshots/Contact_Submission.png");
        Thread.sleep(2000);

        // Step 9: Go back to the other tab and verify
        driver.switchTo().window(cartTab);
        // Verify if we are back at the cartPage
        Assert.assertTrue(driver.getCurrentUrl().contains(ConfigReader.getProperty("baseUrl")),
                "Not on the correct webpage (Cart)!");
    }
}