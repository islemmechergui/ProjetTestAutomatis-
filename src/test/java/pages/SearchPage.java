
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SearchPage {
    WebDriver driver;
    By productList = By.cssSelector(".product-miniature, .product-list .product-miniature");
    By promoFilter = By.xpath("//label[contains(.,'Promotions') or contains(.,'promotion') or contains(.,'Promotion')]");
    By firstProductLink = By.cssSelector(".product-miniature a");

    public SearchPage(WebDriver driver) { this.driver = driver; }

    public int countProducts() { return driver.findElements(productList).size(); }

    public void applyPromoFilter() { try { driver.findElement(promoFilter).click(); } catch(Exception e) {} }

    public void openFirstProduct() {
        List<WebElement> items = driver.findElements(firstProductLink);
        if(!items.isEmpty()) items.get(0).click();
    }
}
