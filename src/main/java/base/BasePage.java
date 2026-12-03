//package base;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class BasePage {
//
//    protected WebDriver driver;
//    protected WebDriverWait wait;
//
//    // Constructor
//    public BasePage(WebDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    }
//
//    // Wait until element is visible
//    public WebElement waitForElement(By locator) {
//        return wait.until(
//            ExpectedConditions.visibilityOfElementLocated(locator)
//        );
//    }
//
//    // Click an element
//    public void clickElement(By locator) {
//        wait.until(
//            ExpectedConditions.elementToBeClickable(locator)
//        ).click();
//    }
//
//    // Enter text into an input field
//    public void enterText(By locator, String text) {
//        WebElement element = waitForElement(locator);
//        element.clear();
//        element.sendKeys(text);
//    }
//
//    // Get element text
//    public String getElementText(By locator) {
//        return waitForElement(locator).getText();
//    }
//}
