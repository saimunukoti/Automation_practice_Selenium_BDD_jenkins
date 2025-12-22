package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import AutomationPractice.Factory.Driverfactory;


/**
 * Login Page – Page Object Model
 * Contains:
 *  - WebElements (Locators)
 *  - Page Actions (Methods)
 *  - Reusable business login flow
 */
public class Loginpage{
	
	private WebDriver driver;
    private WebDriverWait wait;

    // ------------ OrangeHRM Locators ------------
    private By usernameInput = By.name("username");
    private By passwordInput = By.name("password");
    private By loginButton   = By.cssSelector(".oxd-button--main");
    private By errorMessage  = By.cssSelector("div.oxd-alert-content-text");

    // Dashboard Validation
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    public Loginpage() {
        this.driver = Driverfactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // -------- Utility Wait --------
    private WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // -------- Actions --------
    public void enterUsername(String username) {
        waitForElement(usernameInput).clear();
        waitForElement(usernameInput).sendKeys(username);
        System.out.println("Java version : "+System.getProperty("java.version"));

    }

    public void enterPassword(String password) {
        waitForElement(passwordInput).clear();
        waitForElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        waitForElement(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        try {
            return waitForElement(errorMessage).getText();
        } catch (Exception e) {
            return null;
        }
    }

    // -------- Validations --------
    public boolean isUserLoggedIn() {
        try {
            return waitForElement(dashboardHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}