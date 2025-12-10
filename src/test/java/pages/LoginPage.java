
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By email = By.id("field-email");
    By password = By.id("field-password");
    By submit = By.id("submit-login");

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public void login(String userEmail, String pwd) {
        driver.findElement(email).clear();
        driver.findElement(email).sendKeys(userEmail);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pwd);
        driver.findElement(submit).click();
    }

    public String getSubmitText() { return driver.findElement(submit).getText().trim(); }
}
