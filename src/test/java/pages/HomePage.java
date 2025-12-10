package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
    WebDriver driver;
    By loginLink = By.cssSelector("a.popup-title[title='Identifiez-vous'] span");
    By searchInput = By.name("s");
    By searchBtn = By.cssSelector("button[type='submit'].icon-search, button.icon-search");

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void open(String url) { driver.get(url); }

    // Clique sur le lien Connexion
    public void goToLogin() {
        driver.findElement(loginLink).click();
    }
//    public void search(String keyword) {
//        WebElement input = driver.findElement(searchInput);
//        input.clear();
//        input.sendKeys(keyword);
//        try { driver.findElement(searchBtn).click(); } catch(Exception e) { input.submit(); }
//    }
}
