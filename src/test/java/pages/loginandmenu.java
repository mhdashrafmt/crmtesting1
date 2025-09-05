package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.base;

public class loginandmenu extends base {

    @Test(priority = 1)
    public void loginTest() throws InterruptedException {

        driver.get("https://demo.scaleup-business-builder.xyz/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // ---- LOGIN ----
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("super-admin");
            driver.findElement(By.name("password")).sendKeys("00000");

            WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//label[contains(text(),'Remember my preference')]/preceding-sibling::input")));
            js.executeScript("arguments[0].click();", checkbox);

            WebElement loginButton = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//button[contains(normalize-space(),'Sign Me In')]")));
            js.executeScript("arguments[0].click();", loginButton);

            Thread.sleep(1000);

            // ---- Optional Change Password Popup ----
            try {
                WebElement okButton = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'OK')]")));
                js.executeScript("arguments[0].click();", okButton);
            } catch (Exception e) {
                // ignore if popup not found
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 2)
    public void navigatetomenu() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement menuIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-wrapper\"]/div[1]/div[1]/div/div/span[2]")));
        js.executeScript("arguments[0].click();", menuIcon);
        Thread.sleep(1000);
    }
}
