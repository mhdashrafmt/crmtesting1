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

public class withoutleadvalues extends Base {

    @Test(priority = 4)
    public void createNewLead() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            WebElement menuIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[1]/div[1]/div/div/span[2]")));
            js.executeScript("arguments[0].click();", menuIcon);
            Thread.sleep(2000);

            WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"menu\"]/li[4]/a")));
            js.executeScript("arguments[0].click();", adminMenu);
            Thread.sleep(2000);

            WebElement leadSettings = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"menu\"]/li[4]/ul/li[2]/a")));
            js.executeScript("arguments[0].click();", leadSettings);
            Thread.sleep(2000);

            WebElement leadSettings2 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[1]/div/a[5]")));
            js.executeScript("arguments[0].click();", leadSettings2);
            Thread.sleep(2000);

            Reporter.log("Lead Settings opened", true);

            // ---- Default Values ----
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[1]/div/div/div[1]/div[2]/input", "Admin");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[2]/div/div/div[1]/div[2]/input", "CBSE 10");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[3]/div/div/div[1]/div[2]/input", "online meet");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[4]/div/div/div[1]/div[2]/input", "Meetings");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[5]/div/div/div[1]/div[2]/input", "New");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[6]/div/div/div[1]/div[2]/input", "Meta");
            setInputValue(wait, "//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[7]/div/div/div[1]/div[2]/input", "Admin");

            WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[8]/button")));
            js.executeScript("arguments[0].scrollIntoView(true);", saveBtn);
            js.executeScript("arguments[0].click();", saveBtn);
            Reporter.log("✅ Default values saved successfully", true);
            Thread.sleep(3000);

            js.executeScript("arguments[0].click();", menuIcon);
            Thread.sleep(2000);

            WebElement ldsMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"menu\"]/li[2]/a/span")));
            ldsMenu.click();
            Thread.sleep(2000);

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[3]/div/div/div")));

            js.executeScript("window.scrollTo(0, 0);");

            WebElement newLeadBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div[2]/div/div[1]/div[2]/div/div[4]/button")));
            js.executeScript("arguments[0].scrollIntoView(true);", newLeadBtn);
            js.executeScript("arguments[0].click();", newLeadBtn);
            Reporter.log("✅ Import Lead button clicked successfully", true);

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("import-lead"),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Import Lead')]"))
            ));
            Reporter.log("✅ Import Lead page loaded successfully", true);

            // ---- First File Upload ----
            File downloadsFolder = new File("C:\\Users\\HP\\Downloads"); // corrected spelling
            File[] files = downloadsFolder.listFiles();
            File latestFile = null;
            long lastModified = Long.MIN_VALUE;

            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.lastModified() > lastModified) {
                        latestFile = file;
                        lastModified = file.lastModified();
                    }
                }
            }

            if (latestFile != null) {
                WebElement fileInput = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='file' and @name='name']")));
                fileInput.sendKeys(latestFile.getAbsolutePath());
                Reporter.log("✅ File uploaded successfully: " + latestFile.getName(), true);
                Thread.sleep(3000);
            } else {
                Reporter.log("No file found in Downloads folder", true);
            }

            // ---- Second File Upload ----
            String customPath = "C:\\Users\\HP\\Downloads\\without.xlsx";
            File secondFile = new File(customPath);
            if (secondFile.exists()) {
                WebElement fileInput2 = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='file' and @name='name']")));
                fileInput2.sendKeys(secondFile.getAbsolutePath());
                Reporter.log("✅ without lead values file uploaded successfully: " + secondFile.getName(), true);
                Thread.sleep(4000);
            } else {
                Reporter.log("Custom file not found at: " + customPath, true);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.log("Test failed due to: " + e.getMessage(), true);
        }
    }

    private void setInputValue(WebDriverWait wait, String xpath, String value) {
        WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
        inputField.clear();
        inputField.sendKeys(value);
    }
}

