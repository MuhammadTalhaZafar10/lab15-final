package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By title = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropDown = By.className("product_sort_container");
    private final By price = By.className("inventory_item_price");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }

    public void addToCart(String productId) {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("add-to-cart-" + productId))).click();
    }

    public void removeFromCart(String productId) {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.id("remove-" + productId))).click();
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText();
    }

    public boolean isCartBadgeShown() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }

    public void sortBy(String value) {
        WebElement dropDown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(sortDropDown));
        new Select(dropDown).selectByValue(value);
    }

    public List<Double> getPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement element : wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(price))) {
            prices.add(Double.parseDouble(element.getText().replace("$", "")));
        }
        return prices;
    }
}
