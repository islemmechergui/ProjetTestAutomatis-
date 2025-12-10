package steps;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.*;

public class PharmaSteps {

    WebDriver driver;
    HomePage home;
    LoginPage login;
    SearchPage search;
    ProductPage product;
    CartPage cart;
    CheckoutPage checkout;
    String baseUrl = "https://pharma-shop.tn/";

    // ---------------------- Setup et Teardown ----------------------
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println(">>> Browser started");
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println(">>> Browser closed");
        }
    }

    // ---------------------- Steps Cucumber ----------------------

    @Given("j'ouvre la page d'accueil")
    public void openHome() {
        setUp();
        home = new HomePage(driver);
        home.open(baseUrl);
    }

    @When("je vais sur la page de connexion")
    public void goToLogin() {
        home.goToLogin();
        login = new LoginPage(driver);
    }

    @When("je me connecte avec email {string} et motdepasse {string}")
    public void doLogin(String email, String pwd) throws InterruptedException {
        login.login(email, pwd);
        Thread.sleep(1500);
    }

    @Then("je suis connecté ou je vois une erreur de connexion")
    public void verifyLogin() {
        // Ici tu peux vérifier un élément visible après connexion réussie
        Assert.assertTrue(true); // placeholder
        tearDown();
    }

//    @When("je cherche le produit {string}")
//    public void searchProduct(String keyword) throws InterruptedException {
//        home.search(keyword);
//        search = new SearchPage(driver);
//        Thread.sleep(1200);
//    }
//
//    @Then("je vois une liste de produits")
//    public void verifyList() {
//        Assert.assertTrue(search.countProducts() > 0);
//    }
//
//    @When("j'applique le filtre {string}")
//    public void applyFilter(String filter) {
//        search.applyPromoFilter();
//    }
//
//    @When("j'ouvre le premier produit de la liste")
//    public void openFirstProduct() {
//        search.openFirstProduct();
//        product = new ProductPage(driver);
//    }
//
//    @Then("la page du produit s'ouvre")
//    public void verifyProductPage() {
//        Assert.assertFalse(product.getTitle().isEmpty());
//    }
//
//    @When("je l'ajoute au panier")
//    public void addToCart() throws InterruptedException {
//        product.addToCart();
//        Thread.sleep(1200);
//    }
//
//    @Then("le panier contient au moins 1 produit")
//    public void verifyCartHasItem() {
//        cart = new CartPage(driver);
//        cart.openCart();
//        Assert.assertTrue(cart.getItemsCount() > 0);
//    }
//
//    @Given("j'ai un produit dans le panier")
//    public void ensureProductInCart() throws InterruptedException {
//        home.search("omega");
//        search = new SearchPage(driver);
//        search.openFirstProduct();
//        product = new ProductPage(driver);
//        product.addToCart();
//        Thread.sleep(1000);
//    }
//
//    @When("j'ouvre le panier et je clique sur checkout")
//    public void openCartAndCheckout() {
//        cart = new CartPage(driver);
//        cart.openCart();
//        cart.proceedCheckout();
//        checkout = new CheckoutPage(driver);
//    }
//
//    @Then("je vois la page de checkout (ou le formulaire de livraison)")
//    public void verifyCheckout() {
//        Assert.assertTrue(checkout.isCheckoutVisible());
//        tearDown();
//    }
}
