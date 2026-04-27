/* Student ID_1 :L1F22BSSE0245    Student ID_2 :L1F22BSSE0249   Section: G1  */
package pages;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ContactPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "first_name") private WebElement firstName;
    @FindBy(id = "last_name") private WebElement lastName;
    @FindBy(id = "email") private WebElement email;
    @FindBy(id = "subject") private WebElement subjectDropdown;
    @FindBy(id = "message") private WebElement messageArea;
    @FindBy(id = "attachment") private WebElement fileUpload;
    @FindBy(css = "input[type='submit']") private WebElement submitBtn;
    @FindBy(className = "alert-success") private WebElement successMessage;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("contactUrl"));
    }

    public void fillForm(String fName, String lName, String mail, String msg, String filePath) {
        firstName.sendKeys(fName);
        lastName.sendKeys(lName);
        email.sendKeys(mail);

        Select select = new Select(subjectDropdown);
        select.selectByVisibleText("Customer service");

        messageArea.sendKeys(msg);
        fileUpload.sendKeys(filePath); // Uploading the dummy text file
        submitBtn.click();
    }

    public boolean isSuccessMessageDisplayed() {
        wait.until(ExpectedConditions.visibilityOf(successMessage));
        return successMessage.isDisplayed();
    }
}