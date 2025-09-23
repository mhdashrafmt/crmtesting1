package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import base.Base;

import java.time.Duration;

public class Leads extends Base {

    @Test(priority = 3)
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
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[1]/div/div/div[1]/div[2]/input", "Admin");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[2]/div/div/div[1]/div[2]/input", "CBSE 10");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[3]/div/div/div[1]/div[2]/input", "online meet");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[4]/div/div/div[1]/div[2]/input", "Meetings");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[5]/div/div/div[1]/div[2]/input", "New");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[6]/div/div/div[1]/div[2]/input", "Meta");
            setInputValue(wait, "//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[7]/div/div/div[1]/div[2]/input", "Admin");

            // ---- Step 6: Save Default Values ----
            WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/form/div[8]/button")));
            js.executeScript("arguments[0].scrollIntoView(true);", saveBtn);
            js.executeScript("arguments[0].click();", saveBtn);
            Reporter.log("✅ Default values saved successfully", true);

            // ---- Wait 3 seconds after default values saved ----
            Thread.sleep(3000);

            // ---- Step 7: Open Sidebar Menu again ----
            js.executeScript("arguments[0].click();", menuIcon);
            Thread.sleep(2000);

            // ---- Step 8: Click LDS Menu ----
            WebElement ldsMenu = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='menu']/li[2]/a/span"))); 
            ldsMenu.click();

            // ---- Wait 2 seconds after LDS click ----
            Thread.sleep(2000);

            // ---- Step 9: Wait for LDS Page ----
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div")));

            // ---- Step 10: Scroll to Top ----
            js.executeScript("window.scrollTo(0, 0);");

            // ---- Step 11: Click 'New Lead' button ----
            WebElement newLeadBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-wrapper\"]/div[3]/div/div/div/div/div[2]/div/div[1]/div[2]/div/div[3]/a")));
            js.executeScript("arguments[0].scrollIntoView(true);", newLeadBtn);
            js.executeScript("arguments[0].click();", newLeadBtn);
            Reporter.log("✅ 'New Lead' button clicked successfully", true);

            // ---- Step 12: Fill New Lead Form (Page 1) ----
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[1]/div/input", "ashraf");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[2]/div/input", "7012717129");

            WebElement stageDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"smartwizard\"]/form/div[1]/div[3]/div/select")));
            new Select(stageDropdown).selectByVisibleText("New Lead");

            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[4]/div/input", "palakkad pattambi");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[5]/div/input", "ashraf123@gmail.com");

            WebElement countryDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"smartwizard\"]/form/div[1]/div[7]/div/select")));
            new Select(countryDropdown).selectByVisibleText("India");

            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[8]/div/input", "new led creating");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[12]/div/input", "muhdashraf");
            js.executeScript("window.scrollBy(0, 300);");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[14]/div/input", "newtest");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[16]/div/input", "uhduidd");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[17]/div/input", "jdhkjhf");
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[18]/div/input", "jhfdgu");

            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='68c048c58f5c4cdc98a72c0f']")))).selectByVisibleText("bmw");

            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='68c294eda1ee2d7eca616c50']")))).selectByVisibleText("western");

            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[21]/div/input", "76377");

            Reporter.log("✅ New Lead form (Step 1) filled successfully", true);

            // ---- Step 13: Move to Step 2 ----
            WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"smartwizard\"]/div/button[2]")));
            js.executeScript("arguments[0].scrollIntoView(true);", nextBtn);
            js.executeScript("arguments[0].click();", nextBtn);
            Thread.sleep(2000);
            Reporter.log("✅ Moved to Step 2 of New Lead form", true);

            // ---- Step 14: Step 2 Dropdowns ----
            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='owner']")))).selectByVisibleText("Admin");
            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='assignedTo']")))).selectByVisibleText("new_test");
            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='education']")))).selectByVisibleText("Graduates");
            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='leadSource']")))).selectByVisibleText("Meta");
            Reporter.log("🎯 Step 2 dropdowns completed successfully", true);

            // ---- Step 15: WhatsApp Checkbox & Place ----
            WebElement whatsappCheckbox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@id='whatsappSameAsPhone']")));
            if (!whatsappCheckbox.isSelected()) js.executeScript("arguments[0].click();", whatsappCheckbox);
            setInputValue(wait, "//input[@name='place']", "pattambi");

            // ---- Step 16: Lead Action Dropdown ----
            new Select(wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@name='leadAction']")))).selectByVisibleText("Calls");

            // ---- Step 17: Additional Field ----
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[8]/div/input", "sjhhdjhdj");

            // ---- Step 18: Assign Date ----
            WebElement assignedDate = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@name='assignedDate']")));
            assignedDate.clear();
            assignedDate.sendKeys("09-19-2025");
            Reporter.log("✅ Assigned Date set to 09-19-2025", true);

            // ---- Step 19: Website Field ----
            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[10]/div/input", "jhduidhc");
            Reporter.log("✅ Website entered successfully", true);

            // ---- Step 20: Move to Step 3 ----
            WebElement nextBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"smartwizard\"]/div/button[3]")));
            js.executeScript("arguments[0].scrollIntoView(true);", nextBtn1);
            js.executeScript("arguments[0].click();", nextBtn1);
            Thread.sleep(2000);
            Reporter.log("✅ Moved to Step 3 of New Lead form", true);

            // ---- Step 21: Enter Quotation Amount ----
            WebElement quotationAmount = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("quotationAmount")));
            js.executeScript("arguments[0].scrollIntoView(true);", quotationAmount);
            quotationAmount.clear();
            quotationAmount.sendKeys("10000");
            Reporter.log("✅ Quotation Amount entered", true);

            // ---- Step 22: Save Lead ----
            WebElement saveBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@type='submit' and contains(text(),'Save')]")));
            js.executeScript("arguments[0].scrollIntoView(true);", saveBtn1);
            js.executeScript("arguments[0].click();", saveBtn1);
            Reporter.log("✅ Lead saved successfully", true);

            // ---- Step 23: Click Edit Icon & Update Lead Name ----
            WebElement row1 = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[@id='main-wrapper']//table/tbody/tr[1]")));
            WebElement editIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='main-wrapper']//table/tbody/tr[1]//i[contains(@class,'fa-pencil-alt')]")));
            js.executeScript("arguments[0].scrollIntoView(true);", editIcon);
            Thread.sleep(500);
            js.executeScript("arguments[0].click();", editIcon);
            Thread.sleep(2000);
            Reporter.log("✅ Edit icon clicked", true);

            setInputValue(wait, "//*[@id=\"smartwizard\"]/form/div[1]/div[1]/div/input", "ashraf1");
            Reporter.log("✅ edit name updated", true);

            WebElement saveBtn2 = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@type='submit' and contains(text(),'Save')]")));
            js.executeScript("arguments[0].scrollIntoView(true);", saveBtn2);
            Thread.sleep(500);
            js.executeScript("arguments[0].click();", saveBtn2);
            Reporter.log("✅ Edited lead saved successfully", true);

            // ---- Step 24: Verify Updated Name in Table ----
            WebElement updatedNameCell = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[@id='main-wrapper']/div[3]/div/div/div/div/div[2]/div/div[3]/div/div/table/tbody/tr[1]/td[1]")));
            js.executeScript("arguments[0].scrollIntoView(true);", updatedNameCell);

            String updatedNameText = updatedNameCell.getText();
            Assert.assertTrue(updatedNameText.contains("ashraf1"),
                    "❌ Name update not reflected in table. Found: " + updatedNameText);

            Reporter.log("✅ Verified updated lead name in table: " + updatedNameText, true);

        } catch (Exception e) {
            Reporter.log("❌ Test failed: " + e.getMessage(), true);
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    // Helper method
    private void setInputValue(WebDriverWait wait, String xpath, String value) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.clear();
        element.sendKeys(value);
    }
}
