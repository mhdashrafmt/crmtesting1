package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import base.base;

public class historyandlogs extends base {

    @Test(priority = 3)
    public void searchAndSelectDates() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // ---- Click Admin Menu ----
            WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[4]/a")));
            js.executeScript("arguments[0].scrollIntoView(true);", adminMenu);
            adminMenu.click();
            Thread.sleep(1000);
            Reporter.log("✅ Admin Menu clicked", true);

            // ---- Click History & Logs ----
            WebElement historyAndLogs = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[normalize-space()='History & Logs']")));
            historyAndLogs.click();
            Reporter.log("✅ History & Logs opened", true);

            // ---- Search ----
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@placeholder,'Search here')]")));
            searchBox.clear();
            searchBox.sendKeys("Test User");
            Reporter.log("✅ Search done: Test User", true);
            Thread.sleep(2000);
            searchBox.clear();
            Reporter.log("🟡 Search cleared", true);

            // ---- Set Start & End Date ----
            WebElement startDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[2]")));
            js.executeScript("arguments[0].value='2025-09-01'; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            Reporter.log("✅ Start date set", true);
            Thread.sleep(1000);

            WebElement endDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[1]")));
            js.executeScript("arguments[0].value='2025-09-03'; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            Reporter.log("✅ End date set", true);
            Thread.sleep(1000);

            // ---- Clear Start & End Date ----
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            Reporter.log("🟡 Start and End dates cleared", true);
            Thread.sleep(1000);

            // ---------------- SELECT USER ----------------
            try {
                WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='main-wrapper']//div[contains(@class,'css-19bb58m')]")));
                userDropdown.click();

                // wait for at least one option to be visible
                WebElement firstOption = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'option') or contains(@class,'-option')]")));
                js.executeScript("arguments[0].click();", firstOption);
                Reporter.log("✅ User selected: " + firstOption.getText(), true);

            } catch (Exception e) {
                Reporter.log("⚠️ User selection failed: " + e.getMessage(), true);
            }

            // ---------------- Wait 2 sec before next page arrow ----------------
            Thread.sleep(2000);

            // ---------------- NEXT PAGE ARROW ----------------
            try {
                WebElement nextPageArrow = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[@id='main-wrapper']//i[@class='icon-arrow-right']")));

                js.executeScript("arguments[0].click();", nextPageArrow);
                Reporter.log("✅ Next page arrow clicked", true);

                // Wait 5 sec to let page render
                Thread.sleep(5000);

            } catch (Exception e) {
                Reporter.log("⚠️ Next page arrow click failed: " + e.getMessage(), true);
            }

            // ---- Close Browser ----
            driver.quit();
            Reporter.log("✅ Browser closed", true);

        } catch (Exception e) {
            Reporter.log("❌ Test failed: " + e.getMessage(), true);
            throw e;
        }
    }
}
