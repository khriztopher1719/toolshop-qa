package com.qaautomation.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CarritoTest {

    @Test
    void agregarDosUnidadesAlCarrito() {
        WebDriver driver = new EdgeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("http://localhost:4200");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable
                    (By.xpath("//h5[@data-test='product-name' and normalize-space(.)='Combination Pliers']"))).click();

            WebElement cantidad = wait.until(ExpectedConditions.elementToBeClickable(By.id("quantity-input")));
            cantidad.clear();
            cantidad.sendKeys("2");

            assertEquals("2",cantidad.getDomProperty("value"));

            wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='nav-cart']"))).click();

            WebElement nombreProducto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-title']")));
            assertEquals("Combination Pliers",nombreProducto.getText().strip());

            WebElement cantidadCarrito = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-quantity']")));
            assertEquals("2",cantidadCarrito.getDomProperty("value"));

            WebElement totalCarrito = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='cart-total']")));
            assertEquals("$28.30",totalCarrito.getText());
        }
        finally {
            driver.quit();
        }
    }
}
