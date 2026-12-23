package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.InventoryPage;
import pages.LoginPage;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTest extends BaseTest {

    @Test
    @DisplayName("TC-05 Checkout with valid details shows the thank-you message")
    void checkoutWithValidDetails() {
        new LoginPage(driver).loginAs(
            System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart("sauce-labs-backpack");
        inventory.openCart();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // click Checkout
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("checkout"))).click();
        // type a first name, a last name and a postal code (test data only)
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("first-name"))).sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("User");
        driver.findElement(By.id("postal-code")).sendKeys("44000");
        // click Continue, then click Finish
        driver.findElement(By.id("continue")).click();
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("finish"))).click();
        // assert that the confirmation text is "Thank you for your order!"
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.className("complete-header"))).getText();
        assertEquals("Thank you for your order!", message);
    }
}
