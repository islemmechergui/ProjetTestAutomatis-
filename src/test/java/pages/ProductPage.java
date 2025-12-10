
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;
    By addToCartBtn = By.cssSelector("button.add-to-cart, button#add-to-cart, button[data-link-action='add-to-cart'], button.btn-add-to-cart, button[name='add']");
    By productTitle = By.cssSelector("h1, .product-title");

    public ProductPage(WebDriver driver) { this.driver = driver; }

    public void addToCart() { driver.findElement(addToCartBtn).click(); }

    public String getTitle() { try { return driver.findElement(productTitle).getText().trim(); } catch(Exception e){ return ""; } }
}
