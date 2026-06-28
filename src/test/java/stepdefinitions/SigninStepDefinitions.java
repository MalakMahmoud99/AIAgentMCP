package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Step Definitions for Signin Feature
 * Tests sign in functionality on Rahul Shetty Academy
 */
public class SigninStepDefinitions {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final String LOGIN_URL = "https://rahulshettyacademy.com/loginpagePractise/";

    // Locators
    private By usernameLocator = By.id("username");
    private By passwordLocator = By.id("password");
    private By loginButtonLocator = By.id("signInBtn");
    private By iPhoneXLocator = By.xpath("//a[contains(@href, 'iphone') and contains(text(), 'iPhone X')] | //h4[contains(text(), 'iPhone X')] | //h5[contains(text(), 'iPhone X')]");
    private By addToCartButtonLocator = By.xpath("//button[contains(text(), 'Add') or contains(text(), 'add to cart')]");
    private By checkoutButtonLocator = By.xpath("//a[contains(@class, 'nav-link') and contains(@class, 'btn-primary') and contains(text(), 'Checkout')]");

    /**
     * Step: User navigates to the signin page
     */
    @Given("User navigates to the signin page")
    public void user_navigates_to_signin_page() {
        // Initialize WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Maximize window
        driver.manage().window().maximize();

        // Navigate to signin page
        driver.navigate().to(LOGIN_URL);
        System.out.println("User navigated to signin page: " + LOGIN_URL);
    }

    /**
     * Step: User enters signin username
     */
    @When("User enters signin username {string}")
    public void user_enters_signin_username(String username) {
        wait.until(ExpectedConditions.presenceOfElementLocated(usernameLocator));
        driver.findElement(usernameLocator).clear();
        driver.findElement(usernameLocator).sendKeys(username);
        System.out.println("Username entered: " + username);
    }

    /**
     * Step: User enters signin password
     */
    @And("User enters signin password {string}")
    public void user_enters_signin_password(String password) {
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys(password);
        System.out.println("Password entered: " + password);
    }

    /**
     * Step: User clicks the signin button
     */
    @And("User clicks the signin button")
    public void user_clicks_signin_button() {
        driver.findElement(loginButtonLocator).click();
        System.out.println("Signin button clicked");

        // Wait for page to load after signin
        wait.until(driver -> {
            return ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete");
        });
    }

    /**
     * Step: User should be successfully signed in
     */
    @Then("User should be successfully signed in")
    public void user_should_be_successfully_signed_in() {
        try {
            // Verify signin was successful by checking if we're on dashboard
            String currentUrl = driver.getCurrentUrl();
            System.out.println("Current URL after signin: " + currentUrl);

            // Verify we're no longer on signin page
            Assert.assertNotEquals(currentUrl, LOGIN_URL, "User should be redirected from signin page");
            System.out.println("User successfully signed in");

        } catch (Exception e) {
            System.out.println("Signin verification failed: " + e.getMessage());
            throw new AssertionError("Failed to verify signin: " + e.getMessage());
        }
    }


    /**
     * Step: User clicks on iPhone X product
     */
    @And("User clicks on iPhone X product")
    public void user_clicks_on_iphone_x() {
        try {
            // Wait for the iPhone X product to be clickable
            wait.until(ExpectedConditions.elementToBeClickable(iPhoneXLocator));

            // Click on iPhone X
            driver.findElement(iPhoneXLocator).click();
            System.out.println("iPhone X product clicked");

            // Wait for page to load
            wait.until(driver -> {
                return ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return document.readyState").equals("complete");
            });

            System.out.println("iPhone X product page loaded");

        } catch (Exception e) {
            System.out.println("Failed to click on iPhone X: " + e.getMessage());
            throw new AssertionError("Failed to click on iPhone X: " + e.getMessage());
        }
    }

    /**
     * Step: User adds iPhone X to cart
     */
    @And("User adds iPhone X to cart")
    public void user_adds_iphone_x_to_cart() {
        try {
            // Wait for the Add to Cart button to be clickable
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButtonLocator));

            // Click on Add to Cart button
            driver.findElement(addToCartButtonLocator).click();
            System.out.println("Add to Cart button clicked for iPhone X");

            // Wait for the action to complete
            Thread.sleep(2000); // Wait for cart to be updated
            System.out.println("iPhone X added to cart successfully");

        } catch (Exception e) {
            System.out.println("Failed to add iPhone X to cart: " + e.getMessage());
            throw new AssertionError("Failed to add iPhone X to cart: " + e.getMessage());
        }
    }

    /**
     * Step: User proceeds to checkout
     */
    @And("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
        try {
            // Wait for the Checkout button to be clickable
            wait.until(ExpectedConditions.elementToBeClickable(checkoutButtonLocator));

            // Click on Checkout button
            driver.findElement(checkoutButtonLocator).click();
            System.out.println("Checkout button clicked");

            // Wait for checkout page to load
            wait.until(driver -> {
                return ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("return document.readyState").equals("complete");
            });

            System.out.println("Checkout page loaded successfully");

        } catch (Exception e) {
            System.out.println("Failed to proceed to checkout: " + e.getMessage());
            throw new AssertionError("Failed to proceed to checkout: " + e.getMessage());
        } finally {
            // Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed");
            }
        }
    }
}

