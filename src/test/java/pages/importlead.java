package pages;

import base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class importlead extends Base {

    @Test(priority = 4)
    public void createNewLead() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // ---- Step 1: Open Sidebar Menu ----
            WebElement menuIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']/div[1]/div[1]/div/div/span[2]")));
            js.executeScript("arguments[0].click();", menuIcon);
            Thread.sleep(2000);

            // ---- Step 2: Click Admin Dropdown ----
            WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[4]/a")));
            js.executeScript("arguments[0].click();", adminMenu);
            Thread.sleep(2000);

            // ---- Step 3: Click Lead Settings ----
            WebElement leadSettings = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[4]/ul/li[2]/a")));
            js.executeScript("arguments[0].click();", leadSettings);
            Thread.sleep(2000);

            // ---- Step 4: Click Lead Settings 2 ----
            WebElement leadSettings2 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[1]/div/a[5]")));
            js.executeScript("arguments[0].click();", leadSettings2);
            Thread.sleep(2000);
            Reporter.log("✅ Lead Settings opened", true);

            // ---- Step 5: Set Default Values ----
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[1]/div/div/div[1]/div[2]/input",
                    "Admin");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[2]/div/div/div[1]/div[2]/input",
                    "CBSE 10");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[3]/div/div/div[1]/div[2]/input",
                    "online meet");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[4]/div/div/div[1]/div[2]/input",
                    "Meetings");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[5]/div/div/div[1]/div[2]/input",
                    "New");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[6]/div/div/div[1]/div[2]/input",
                    "Meta");
            setInputValue(wait,
                    "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[7]/div/div/div[1]/div[2]/input",
                    "Admin");

            // ---- Step 6: Save Default Values ----
            WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[8]/button")));
            js.executeScript("arguments[0].scrollIntoView(true);", saveBtn);
            js.executeScript("arguments[0].click();", saveBtn);
            Reporter.log("✅ Default values saved successfully", true);

            Thread.sleep(3000);

            // ---- Step 7: Open Sidebar Menu again ----
            js.executeScript("arguments[0].click();", menuIcon);
            Thread.sleep(2000);

            // ---- Step 8: Click LDS Menu ----
            WebElement ldsMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[2]/a/span")));
            ldsMenu.click();
            Thread.sleep(2000);

            // ---- Step 9: Wait for LDS Page ----
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div")));

            // ---- Step 10: Scroll to Top ----
            js.executeScript("window.scrollTo(0, 0);");

            // ---- Step 11: Click 'Import Lead' button ----
            WebElement newLeadBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div[2]/div/div[1]/div[2]/div/div[4]/button")));
            js.executeScript("arguments[0].scrollIntoView(true);", newLeadBtn);
            js.executeScript("arguments[0].click();", newLeadBtn);
            Reporter.log("✅ 'Import Lead' button clicked successfully", true);

            // ---- Step 12: Wait for Import Lead Page OR Modal ----
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("import-lead"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Import Lead')]"))
            ));
            Reporter.log("✅ Import Lead page loaded successfully", true);

            // ---- Step 13: Upload latest file from Downloads ----
            File downloadsFolder = new File("C:\\Users\\HP\\Downloads");
            File[] files = downloadsFolder.listFiles();
            File latestFile = null;
            long lastModified = Long.MIN_VALUE;

            for (File file : files) {
                if (file.isFile() && file.lastModified() > lastModified) {
                    latestFile = file;
                    lastModified = file.lastModified();
                }
            }

            if (latestFile != null) {
                WebElement fileInput = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='file' and @name='name']")));
                fileInput.sendKeys(latestFile.getAbsolutePath());
                Reporter.log("✅ File uploaded successfully: " + latestFile.getName(), true);
                Thread.sleep(3000);

                // ---- Step 14: Click 'close' button ----
                WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div[4]/div/div/form/div[2]/button")));
                js.executeScript("arguments[0].scrollIntoView(true);", closeBtn);
                js.executeScript("arguments[0].click();", closeBtn);
                Thread.sleep(3000);
                Reporter.log("✅ 'close' button clicked successfully", true);

                // ---- Step 15: Click 'Import Lead' button again ----
                WebElement againimportBtn = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div[2]/div/div[1]/div[2]/div/div[4]/button")));
                js.executeScript("arguments[0].scrollIntoView(true);", againimportBtn);
                js.executeScript("arguments[0].click();", againimportBtn);
                Reporter.log("✅ 'again Import Lead' button clicked successfully", true);

                // ---- Step 16: Wait for Import Lead Page OR Modal ----
                wait.until(ExpectedConditions.or(
                        ExpectedConditions.urlContains("import-lead"),
                        ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Import Lead')]"))
                ));
                Reporter.log("✅ Again Import Lead page loaded successfully", true);

                // ---- Step 17: Upload latest file again ----
                File downloadsFolder1 = new File("C:\\Users\\HP\\Downloads");
                File[] files1 = downloadsFolder1.listFiles();
                File latestFile1 = null;
                long lastModified1 = Long.MIN_VALUE;

                for (File file : files1) {
                    if (file.isFile() && file.lastModified() > lastModified1) {
                        latestFile1 = file;
                        lastModified1 = file.lastModified();
                    }
                }

                if (latestFile1 != null) {
                    WebElement fileInput1 = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//input[@type='file' and @name='name']")));
                    fileInput1.sendKeys(latestFile1.getAbsolutePath());
                    Reporter.log("✅ File already exists (uploaded again): " + latestFile1.getName(), true);
                    Thread.sleep(5000);
                } else {
                    Reporter.log("❌ No file found in Downloads folder (2nd time)", true);
                }

            } else {
                Reporter.log("❌ No file found in Downloads folder (1st time)", true);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.log("❌ Test failed due to: " + e.getMessage(), true);
        }
    }

    // Helper method for setting input fields
    private void setInputValue(WebDriverWait wait, String xpath, String value) {
        WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        inputField.clear();
        inputField.sendKeys(value);
    }
}

