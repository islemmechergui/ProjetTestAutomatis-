
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;
    By checkoutForm = By.cssSelector("form.checkout, form#checkout, .checkout-form");

    public CheckoutPage(WebDriver driver) { this.driver = driver; }

    public boolean isCheckoutVisible() {
        try { return driver.findElement(checkoutForm).isDisplayed(); } catch(Exception e) { return false; }
    }
}
