package tests;

import org.junit.After;
import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        // Windows path example
        // System.setProperty("webdriver.chrome.driver", "C:/chromedriver.exe");

        // UNIX/Linux/Mac path example
        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        // Login first
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Functional Verification of login
        assertEquals("PRODUCTS", driver.findElement(By.className("title")).getText());
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    // Test Case 1: Add products to cart and verify
    @Test
    public void addProductsToCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        // Verify cart count shows 2 items
        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
        assertEquals("2", cartCount);
    }

    // Test Case 2: Remove product from cart
    @Test
    public void removeProductFromCart() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        // Verify cart badge is not present (0 items)
        boolean cartBadgePresent = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
        assertEquals(false, cartBadgePresent);
    }

    // Regression Test Example
    @Test
    public void regressionTestCartFunctionality() {
        // Re-run add/remove product scenarios to verify nothing breaks
        addProductsToCart();
        removeProductFromCart();
    }
}
