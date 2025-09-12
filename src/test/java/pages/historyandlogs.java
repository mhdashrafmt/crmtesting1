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
            highlightVisibleRows(js);
            searchBox.clear();
            Reporter.log("🟡 Search cleared", true);

            // ---------------- START DATE ----------------
            WebElement startDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[2]"))); // Start Date
            js.executeScript("arguments[0].value='2025-09-01'; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            Reporter.log("✅ Start date 2025-09-01 set", true);
            Thread.sleep(3000);
            highlightVisibleRows(js);

            // ---------------- END DATE ----------------
            WebElement endDateInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//input[@name='assignedDate'])[1]"))); // End Date
            js.executeScript("arguments[0].value='2025-09-03'; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            Reporter.log("✅ End date 2025-09-03 set", true);
            Thread.sleep(3000);
            highlightVisibleRows(js);

            // ---------------- Clear START DATE ----------------
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", startDateInput);
            Reporter.log("🟡 Start date cleared", true);
            Thread.sleep(2000);
            highlightVisibleRows(js);

            // ---------------- Clear END DATE ----------------
            js.executeScript("arguments[0].value=''; arguments[0].dispatchEvent(new Event('change'));", endDateInput);
            Reporter.log("🟡 End date cleared", true);
            Thread.sleep(2000);
            highlightVisibleRows(js);

            // ---------------- SELECT USER ----------------
            try {
                WebElement userDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='main-wrapper']//div[contains(@class,'css-19bb58m')]")));
                userDropdown.click();
                Thread.sleep(1000);
                Reporter.log("✅ User dropdown clicked", true);

                boolean selected = false;
                int retries = 0;

                while (!selected && retries < 3) {
                    try {
                        // Always re-locate options freshly to avoid stale element
                        List<WebElement> allOptions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                                By.xpath("//div[contains(@class,'option') or contains(@class,'-option')]")));

                        if (!allOptions.isEmpty()) {
                            WebElement firstOption = allOptions.get(0);
                            js.executeScript("arguments[0].style.border='3px solid green';", firstOption);

                            try {
                                firstOption.click();
                            } catch (Exception e) {
                                js.executeScript("arguments[0].click();", firstOption);
                            }

                            Reporter.log("✅ User selected: " + firstOption.getText(), true);
                            selected = true;
                        } else {
                            Reporter.log("⚠️ No options available in dropdown!", true);
                        }
                    } catch (org.openqa.selenium.StaleElementReferenceException e) {
                        Reporter.log("⚠️ Stale element on user option, retrying...", true);
                        Thread.sleep(500);
                    }
                    retries++;
                }

                Thread.sleep(2000);
                highlightVisibleRows(js);

                // ---------------- NEXT PAGE ARROW ----------------
                
                    WebElement nextPageArrow = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//*[@id='main-wrapper']//i[@class='icon-arrow-right']")));
                    System.out.println("next page arrow found");
                      Thread.sleep(2000);
                      nextPageArrow.click();
                      System.out.println("next page arrow clicked");
                    js.executeScript("arguments[0].scrollIntoView(true);", nextPageArrow);
                    js.executeScript("arguments[0].style.border='3px solid purple';", nextPageArrow);

                    Thread.sleep(2000);

                    try {
                        //nextPageArrow.click();
                    } catch (Exception e) {
                        js.executeScript("arguments[0].click();", nextPageArrow);
                    }

                    Reporter.log("✅ Next page arrow clicked", true);

                    Thread.sleep(5000);
                    highlightVisibleRows(js);

                 
                    //Reporter.log("⚠️ Next page arrow click failed: " + e.getMessage(), true);
                

            } catch (Exception e) {
                Reporter.log("⚠️ User selection failed: " + e.getMessage(), true);
            }

            // ---- Console verification ----
            Reporter.log("Start Date (input value): " + startDateInput.getAttribute("value"), true);
            Reporter.log("End Date (input value): " + endDateInput.getAttribute("value"), true);

            // close browser after 2 sec delay
            Thread.sleep(2000);
            driver.quit();
            Reporter.log("✅ Browser closed", true);

        } catch (Exception e) {
            Reporter.log("❌ Test failed: " + e.getMessage(), true);
            throw e;
        }
    }

    // Utility: highlight all visible table rows
    private void highlightVisibleRows(JavascriptExecutor js) {
        List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr[not(contains(@style,'display: none'))]"));
        for (WebElement row : rows) {
            js.executeScript("arguments[0].style.border='3px solid red'", row);
        }
    }
}
