/* Student ID_1 :L1F22BSSE0245    Student ID_2 :L1F22BSSE0249   Section: G1  */
package pages;

import config.ConfigReader;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@placeholder='Select City / Region']")
    WebElement selectCityButton;

    @FindBy(xpath = "//input[@placeholder='Select Area / Sub Region']")
    WebElement selectAreaButton;

    @FindBy(xpath = "//button[text()='Select']")
    WebElement selectButton;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    public void selectLocation(){
        wait.until(ExpectedConditions.visibilityOf(selectCityButton));
        selectCityButton.sendKeys(ConfigReader.getProperty("city"));
        selectCityButton.sendKeys(Keys.ARROW_UP);
        selectCityButton.sendKeys(Keys.ENTER);

        selectAreaButton.sendKeys(ConfigReader.getProperty("area"));
        selectAreaButton.sendKeys(Keys.ARROW_UP);
        selectAreaButton.sendKeys(Keys.ENTER);

        selectButton.click();
    }
}