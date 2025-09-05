package pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import base.base;

public class historyandlogs extends base {

    @Test(priority = 3)
    public void searchAndSelectDates() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // ---- Click Admin Menu (scroll only here) ----
            WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[4]/a")));
            js.executeScript("arguments[0].scrollIntoView(true);", adminMenu);
            adminMenu.click();
            Thread.sleep(1000);

            // ---- Click History & Logs ----
            WebElement historyAndLogs = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[normalize-space()='History & Logs']")));
            historyAndLogs.click();
            System.out.println("✅ History & Logs opened");

            // ---- Search ----
            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@placeholder,'Search here')]")));
            searchBox.clear();
            searchBox.sendKeys("Test User");
            System.out.println("✅ Search done");

            Thread.sleep(2000);
            highlightVisibleRows(js);
            searchBox.clear();
            System.out.println("🟡 Search cleared");

            // ---------------- START DATE ----------------
            WebElement startDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[2]"))); // Start Date
            js.executeScript("arguments[0].value='2025-09-01'; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            System.out.println("✅ Start date 2025-09-01 set");
            Thread.sleep(4000);
            highlightVisibleRows(js);

            // ---------------- END DATE ----------------
            WebElement endDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[1]"))); // End Date
            js.executeScript("arguments[0].value='2025-09-03'; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            System.out.println("✅ End date 2025-09-03 set");
            Thread.sleep(4000);
            highlightVisibleRows(js);

            // ---------------- Clear START DATE ----------------
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            System.out.println("🟡 Start date cleared");
            Thread.sleep(4000);
            highlightVisibleRows(js);

            // ---------------- Clear END DATE ----------------
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            System.out.println("🟡 End date cleared");
            Thread.sleep(2000);
            highlightVisibleRows(js);

            // ---------------- SELECT USER (Super Admin) ----------------
            try {
                WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'user-dropdown')]//svg")));
                js.executeScript("arguments[0].scrollIntoView(true);", userDropdown);
                Thread.sleep(500);
                userDropdown.click();

                WebElement superAdminOption = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'dropdown-options')]//div[normalize-space()='Super Admin']")));
                superAdminOption.click();
                System.out.println("✅ Super Admin selected");
                Thread.sleep(4000); // visually confirm selection
                highlightVisibleRows(js);
            } catch (Exception e) {
                System.out.println("⚠️ Super Admin option not available: " + e.getMessage());
            }

            // ---- Console verification ----
            System.out.println("Start Date (input value): " + startDateInput.getAttribute("value"));
            System.out.println("End Date (input value): " + endDateInput.getAttribute("value"));

        } catch (Exception e) {
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }

    // Utility method to highlight all visible table rows for visual verification
    private void highlightVisibleRows(JavascriptExecutor js) {
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr[not(contains(@style,'display: none'))]"));
        for (WebElement row : rows) {
            js.executeScript("arguments[0].style.border='3px solid red'", row);
        }
    }
}
