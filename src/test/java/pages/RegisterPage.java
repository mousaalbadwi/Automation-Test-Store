package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Personal Details ────────────────────────────────────────────────────────
    private By firstName       = By.id("AccountFrm_firstname");
    private By lastName        = By.id("AccountFrm_lastname");
    private By email           = By.id("AccountFrm_email");
    private By telephone       = By.id("AccountFrm_telephone");

    // ── Address ─────────────────────────────────────────────────────────────────
    private By address1  = By.id("AccountFrm_address_1");
    private By city      = By.id("AccountFrm_city");
    private By postcode  = By.id("AccountFrm_postcode");
    private By country   = By.id("AccountFrm_country_id");
    private By zone      = By.id("AccountFrm_zone_id");

    // ── Login Details ───────────────────────────────────────────────────────────
    private By loginName       = By.id("AccountFrm_loginname");
    private By password        = By.id("AccountFrm_password");
    private By passwordConfirm = By.id("AccountFrm_confirm");

    // ── Newsletter & Privacy ────────────────────────────────────────────────────
    private By newsletterYes = By.xpath("//label[@for='AccountFrm_newsletter1']");
    private By agreeCheckbox = By.name("agree");

    // ── Continue Button ─────────────────────────────────────────────────────────
    private By continueBtn = By.cssSelector("button[title='Continue']");

    // ── Result Messages ─────────────────────────────────────────────────────────
    // Success: heading after successful registration
    private By successMsg = By.cssSelector(".maintext");

    // Warning: the site renders the error banner with these classes —
    // we use a broad selector that works whether dismissible or not
    private By warningMsg = By.cssSelector(".alert-danger");

    // ── Constructor ─────────────────────────────────────────────────────────────
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Personal Details Methods ────────────────────────────────────────────────

    public void enterFirstName(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
            .sendKeys(value);
    }

    public void enterLastName(String value) {
        driver.findElement(lastName).sendKeys(value);
    }

    public void enterEmail(String value) {
        driver.findElement(email).sendKeys(value);
    }

    public void enterTelephone(String value) {
        driver.findElement(telephone).sendKeys(value);
    }

    // ── Address Methods ─────────────────────────────────────────────────────────

    public void enterAddress1(String value) {
        driver.findElement(address1).sendKeys(value);
    }

    public void enterCity(String value) {
        driver.findElement(city).sendKeys(value);
    }

    public void enterPostcode(String value) {
        driver.findElement(postcode).sendKeys(value);
    }

    public void selectCountryByVisibleText(String countryName) {
        WebElement el = wait.until(
            ExpectedConditions.elementToBeClickable(country));
        new Select(el).selectByVisibleText(countryName);
    }

    public void selectZoneByVisibleText(String zoneName) {
        // Wait until zone dropdown is populated with real options
        wait.until(driver -> {
            List<WebElement> options =
                new Select(driver.findElement(zone)).getOptions();
            return options.size() > 1;
        });
        new Select(driver.findElement(zone)).selectByVisibleText(zoneName);
    }

    // ── Login Details Methods ───────────────────────────────────────────────────

    public void enterLoginName(String value) {
        driver.findElement(loginName).sendKeys(value);
    }

    public void enterPassword(String value) {
        driver.findElement(password).sendKeys(value);
    }

    public void enterConfirmPassword(String value) {
        driver.findElement(passwordConfirm).sendKeys(value);
    }

    // ── Newsletter & Privacy Methods ────────────────────────────────────────────

    public void chooseNewsletterYes() {
        driver.findElement(newsletterYes).click();
    }

    public void checkPrivacyPolicy() {
        driver.findElement(agreeCheckbox).click();
    }

    // ── Action Methods ──────────────────────────────────────────────────────────

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    // ── Result Assertion Helpers ────────────────────────────────────────────────

    /**
     * Returns the success heading text (case-insensitive safe — caller should
     * use .toUpperCase() / .toLowerCase() when comparing).
     */
    public String getSuccessMessageText() {
        try {
            return wait.until(ExpectedConditions
                .visibilityOfElementLocated(successMsg))
                .getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Returns the warning/error banner text.
     * Uses presenceOfElementLocated so it picks up the element even if
     * it is technically hidden (display:block but zero-opacity etc.).
     */
    public String getWarningMessageText() {
        try {
            // Give the page up to 5 seconds to show the warning
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            List<WebElement> warnings = shortWait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(warningMsg));
            if (!warnings.isEmpty()) {
                return warnings.get(0).getText().trim();
            }
        } catch (Exception e) {
            // No warning found within timeout — return empty
        }
        return "";
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions
                .visibilityOfElementLocated(successMsg)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isWarningMessageDisplayed() {
        try {
            // Short wait: if warning isn't there in 5 s it won't appear at all
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            List<WebElement> warnings = shortWait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(warningMsg));
            return !warnings.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Happy Path Convenience Method ───────────────────────────────────────────

    public void fillAllMandatoryFieldsAndSubmit(
            String fname, String lname,   String mail,    String phone,
            String addr,  String cty,     String zip,     String cntry,
            String zn,    String logname, String pass) {

        enterFirstName(fname);
        enterLastName(lname);
        enterEmail(mail);
        enterTelephone(phone);

        enterAddress1(addr);
        enterCity(cty);
        enterPostcode(zip);
        selectCountryByVisibleText(cntry);
        selectZoneByVisibleText(zn);

        enterLoginName(logname);
        enterPassword(pass);
        enterConfirmPassword(pass);

        chooseNewsletterYes();
        checkPrivacyPolicy();

        clickContinue();
    }
}