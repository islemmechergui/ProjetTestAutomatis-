
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    By cartLink = By.xpath("//a[contains(@href,'panier') or contains(text(),'Panier')]");
    By checkoutBtn = By.xpath("//a[contains(@href,'checkout') or contains(.,'Checkout') or contains(.,'Commander') or contains(.,'Valider')]");
    By cartItems = By.cssSelector(".cart-items, .cart .product, .cart table tbody tr");

    public CartPage(WebDriver driver) { this.driver = driver; }

    public void openCart() { try { driver.findElement(cartLink).click(); } catch(Exception e) {} }

    public int getItemsCount() { try { return driver.findElements(cartItems).size(); } catch(Exception e) { return 0; } }

    public void proceedCheckout() { try { driver.findElement(checkoutBtn).click(); } catch(Exception e) {} }
}
