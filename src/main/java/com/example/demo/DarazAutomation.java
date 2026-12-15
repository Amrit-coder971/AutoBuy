
package com.example.demo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DarazAutomation {

    private WebDriver driver;
    private WebDriverWait wait;

    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(80));

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(40)
        );

        System.out.println("Chrome browser launched!");

    }

    public void openDaraz() {

        driver.get("https://www.daraz.com.np/");

        System.out.println("Daraz website opened!");

    }

    public void searchProduct(String productName) {

        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("q")
                )
        );

        searchBox.clear();

        searchBox.sendKeys(productName);

        searchBox.submit();

        System.out.println("Searching product: " + productName);

    }

    public void selectFirstProduct() {

        WebElement product = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href*='.html']")
                )
        );

        product.click();

        System.out.println("Product page opened!");

    }

    public void addProductToCart() {

        WebElement addToCart = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//button[contains(translate(normalize-space(.),"
                                        + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
                                        + "'abcdefghijklmnopqrstuvwxyz'),"
                                        + "'add to cart')]"
                        )
                )
        );

        addToCart.click();

        System.out.println("Add to Cart clicked!");

    }

    public void takeScreenshot(String fileName) {

        try {

            File screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(
                    screenshot.toPath(),
                    new File(fileName).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: " + fileName);

        } catch (IOException e) {

            System.out.println(
                    "Screenshot error: " + e.getMessage()
            );

        }

    }

    public void closeBrowser() {

        if (driver != null) {

            driver.quit();

            System.out.println("Browser closed!");

        }

    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DarazAutomation automation = new DarazAutomation();

        try {

            System.out.print("Enter product name: ");

            String productName = scanner.nextLine().trim();

            if (productName.isEmpty()) {

                throw new IllegalArgumentException(
                        "Product name cannot be empty!"
                );

            }

            automation.setup();

            automation.openDaraz();

            automation.searchProduct(productName);

            automation.selectFirstProduct();

            automation.takeScreenshot("daraz-product.png");

            automation.addProductToCart();

            System.out.println(
                    "Automation completed successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Automation failed: " + e.getMessage()
            );

            if (automation.driver != null) {

                automation.takeScreenshot("daraz-error.png");

            }

        } finally {

            automation.closeBrowser();

            scanner.close();

        }

    }

}
