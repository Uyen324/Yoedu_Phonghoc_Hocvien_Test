package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import java.time.Duration;
import java.util.List;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected int timeOut;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        try {
            this.timeOut = Integer.parseInt(System.getProperty("objectTimeout", "10"));
        } catch (Exception e) {
            this.timeOut = 10;
        }
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(this.timeOut));
    }

    public void click(By locator) {
        waitClickable(locator);
        driver.findElement(locator).click();
    }

    public void type(By locator, String text) {
        waitVisible(locator);
        WebElement element = driver.findElement(locator);
        element.click();
        element.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
        element.sendKeys(org.openqa.selenium.Keys.DELETE);
        if (!element.getAttribute("value").isEmpty()) {
            element.clear();
        }
        element.sendKeys(text);
    }

    public String getText(By locator) {
        waitVisible(locator);
        return driver.findElement(locator).getText().trim();
    }

    public void waitVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void waitPresence(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void waitClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void clickJS(By locator) {
        waitVisible(locator);
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public String getPageTitle() {
        return driver.getTitle().trim();
    }

    public void waitTitleIs(String title) {
        wait.until(ExpectedConditions.titleIs(title));
    }

    public void navigateBack() {
        driver.navigate().back();
    }
}
