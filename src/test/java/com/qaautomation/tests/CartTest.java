package com.qaautomation.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.Dimension;

import java.time.Duration;

public class CartTest {

    private WebDriver createDriver() {
        EdgeOptions options = new EdgeOptions();

        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        EdgeDriverService service = new EdgeDriverService.Builder()
                .withVerbose(false)
                .withLogOutput(System.out)
                .build();

        return new EdgeDriver(service, options);
    }

    @Test
    void addTwoUnitsToCart() {
        WebDriver driver = createDriver();
        try {
            driver.manage().window().setSize(new Dimension(1920, 1080));
            driver.get("http://localhost:4200");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//h5[@data-test='product-name' and normalize-space(.)='Combination Pliers']"))).click();

            WebElement quantityInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("quantity-input")));
            quantityInput.clear();
            quantityInput.sendKeys("2");

            assertEquals("2", quantityInput.getDomProperty("value"));

            wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-cart']"))).click();

            WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-title']")));
            assertEquals("Combination Pliers", productName.getText().strip());

            WebElement cartQuantityInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-quantity']")));
            assertEquals("2", cartQuantityInput.getDomProperty("value"));

            WebElement cartTotal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='cart-total']")));
            assertEquals("$28.30", cartTotal.getText());
        } finally {
            driver.quit();
        }
    }

    @Test
    void removeOnlyProductFromCart() {
        WebDriver driver = createDriver();
        try {
            driver.manage().window().setSize(new Dimension(1920, 1080));
            driver.get("http://localhost:4200");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h5[@data-test='product-name' and normalize-space(.)='Combination Pliers']"))).click();

            WebElement quantityInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("quantity-input")));
            quantityInput.clear();
            quantityInput.sendKeys("1");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-cart']"))).click();

            WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-title']")));
            assertEquals("Combination Pliers", productName.getText().strip());

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.btn.btn-danger"))).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("[data-test='product-title']")));

            WebElement emptyCartMessage = wait.until(ExpectedConditions.visibilityOfElementLocated
                    (By.xpath("//p[normalize-space(.)='The cart is empty. Nothing to display.']")));
            assertEquals("The cart is empty. Nothing to display.", emptyCartMessage.getText().strip());

        } finally {
            driver.quit();
        }
    }

    @Test
    void updateCartQuantity() {
        WebDriver driver = createDriver();
        try {
            driver.manage().window().setSize(new Dimension(1920, 1080));
            driver.get("http://localhost:4200");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h5[@data-test='product-name' and normalize-space(.)='Combination Pliers']"))).click();

            WebElement quantityInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("quantity-input")));
            quantityInput.clear();
            quantityInput.sendKeys("1");

            wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-cart']"))).click();

            WebElement quantityInputChange = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='product-quantity']")));
            quantityInputChange.click();
            quantityInputChange.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            quantityInputChange.sendKeys("3");

            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='product-title']"))).click();

            wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-test='cart-total']"), "$42.45"));

            quantityInputChange = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-quantity']")));

            assertEquals("3", quantityInputChange.getDomProperty("value"));

            WebElement cartTotalChanged = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='cart-total']")));
            assertEquals("$42.45", cartTotalChanged.getText());

        }
        finally {
            driver.quit();
        }
    }
}
