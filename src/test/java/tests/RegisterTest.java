package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;

import java.util.Random;

public class RegisterTest extends BaseTest {

    private final Random random = new Random();

    // ─── Data Helpers ──────────────────────────────────────────────────────────

    private String randomString(int length) {
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    private String generateUniqueEmail() {
        return "auto_" + randomString(8) + "@testmail" + random.nextInt(9999) + ".com";
    }

    private String generateUniqueLoginName() {
        return "user_" + randomString(7) + random.nextInt(1000);
    }

    private String generatePassword() {
        return "Pass" + randomString(6) + "!";
    }

    private String generatePhone() {
        return "079" + (1000000 + random.nextInt(9000000));
    }

    // ─── Logging Helpers ───────────────────────────────────────────────────────

    private void logStep(String step) {
        System.out.println("\n  [STEP] " + step);
    }

    private void logAssert(String name, boolean passed, String expected, String actual) {
        System.out.println("  [ASSERT] " + name);
        System.out.println("           Expected : " + expected);
        System.out.println("           Actual   : " + actual);
        System.out.println("           Result   : " + (passed ? "PASS" : "FAIL"));
    }

    // ─── Test 1: Successful Registration ──────────────────────────────────────

    @Test(description = "Successful registration with random valid data")
    public void testSuccessfulRegistration() {
        System.out.println("\n==================================================");
        System.out.println("  TEST: testSuccessfulRegistration");
        System.out.println("==================================================");

        logStep("Navigate to Register Page");
        navigateToRegisterPage();

        RegisterPage registerPage = new RegisterPage(driver);

        String email     = generateUniqueEmail();
        String loginName = generateUniqueLoginName();
        String password  = generatePassword();
        String phone     = generatePhone();

        System.out.println("  [DATA]  Email     : " + email);
        System.out.println("  [DATA]  LoginName : " + loginName);
        System.out.println("  [DATA]  Phone     : " + phone);

        logStep("Fill all mandatory fields and submit");
        registerPage.fillAllMandatoryFieldsAndSubmit(
                "Mousa",
                "AutoTest",
                email,
                phone,
                "123 Test Street",
                "Los Angeles",
                "90001",
                "United States",
                "California",
                loginName,
                password
        );

        // Assertion 1: Success message visible
        boolean successDisplayed = registerPage.isSuccessMessageDisplayed();
        logAssert("Success message container is visible",
                successDisplayed, "true", String.valueOf(successDisplayed));
        Assert.assertTrue(successDisplayed,
                "Success message container should be visible after registration");

        // Assertion 2: Correct success text — CASE-INSENSITIVE comparison
        String successText = registerPage.getSuccessMessageText();
        String successUpper = successText.toUpperCase();
        boolean hasCorrectText = successUpper.contains("YOUR ACCOUNT HAS BEEN CREATED");
        logAssert("Success message text is correct (case-insensitive)",
                hasCorrectText,
                "contains 'YOUR ACCOUNT HAS BEEN CREATED' (any case)",
                "\"" + successText + "\"");
        Assert.assertTrue(hasCorrectText,
                "Expected success text not found. Actual: " + successText);

        // Assertion 3: No warning shown
        boolean warningDisplayed = registerPage.isWarningMessageDisplayed();
        logAssert("No warning/error message shown",
                !warningDisplayed, "false", String.valueOf(warningDisplayed));
        Assert.assertFalse(warningDisplayed,
                "No warning/error should appear on successful registration");

        System.out.println("\n  [RESULT] testSuccessfulRegistration --> PASSED\n");
    }

    // ─── Test 2: Missing First Name ────────────────────────────────────────────

    @Test(description = "Registration fails when First Name is missing")
    public void testMissingFirstName() {
        System.out.println("\n==================================================");
        System.out.println("  TEST: testMissingFirstName");
        System.out.println("==================================================");

        logStep("Navigate to Register Page");
        navigateToRegisterPage();

        RegisterPage registerPage = new RegisterPage(driver);

        String email     = generateUniqueEmail();
        String loginName = generateUniqueLoginName();
        String password  = generatePassword();

        logStep("Fill all fields EXCEPT First Name, then submit");
        // Intentionally skip enterFirstName()
        registerPage.enterLastName("AutoTest");
        registerPage.enterEmail(email);
        registerPage.enterTelephone(generatePhone());

        registerPage.enterAddress1("123 Test Street");
        registerPage.enterCity("Los Angeles");
        registerPage.enterPostcode("90001");
        registerPage.selectCountryByVisibleText("United States");
        registerPage.selectZoneByVisibleText("California");

        registerPage.enterLoginName(loginName);
        registerPage.enterPassword(password);
        registerPage.enterConfirmPassword(password);

        registerPage.chooseNewsletterYes();
        registerPage.checkPrivacyPolicy();
        registerPage.clickContinue();

        // Assertion 1: Warning is shown
        boolean warningDisplayed = registerPage.isWarningMessageDisplayed();
        logAssert("Warning message shown when First Name is empty",
                warningDisplayed, "true", String.valueOf(warningDisplayed));
        Assert.assertTrue(warningDisplayed,
                "Warning message should appear when First Name is empty");

        // Assertion 2: Warning mentions 'first name' (case-insensitive)
        String warning = registerPage.getWarningMessageText();
        boolean mentionsFirstName = warning.toLowerCase().contains("first name");
        logAssert("Warning mentions 'first name'",
                mentionsFirstName, "true",
                "Warning text: \"" + warning + "\"");
        Assert.assertTrue(mentionsFirstName,
                "Warning should mention 'First Name'. Actual: " + warning);

        System.out.println("\n  [RESULT] testMissingFirstName --> PASSED\n");
    }

    // ─── Test 3: Passwords Do Not Match ────────────────────────────────────────

    @Test(description = "Registration fails when passwords do not match")
    public void testPasswordsDoNotMatch() {
        System.out.println("\n==================================================");
        System.out.println("  TEST: testPasswordsDoNotMatch");
        System.out.println("==================================================");

        logStep("Navigate to Register Page");
        navigateToRegisterPage();

        RegisterPage registerPage = new RegisterPage(driver);

        String email     = generateUniqueEmail();
        String loginName = generateUniqueLoginName();

        logStep("Fill all fields with MISMATCHED passwords, then submit");
        registerPage.enterFirstName("Mousa");
        registerPage.enterLastName("AutoTest");
        registerPage.enterEmail(email);
        registerPage.enterTelephone(generatePhone());

        registerPage.enterAddress1("123 Test Street");
        registerPage.enterCity("Los Angeles");
        registerPage.enterPostcode("90001");
        registerPage.selectCountryByVisibleText("United States");
        registerPage.selectZoneByVisibleText("California");

        registerPage.enterLoginName(loginName);
        registerPage.enterPassword("StrongPass123!");
        registerPage.enterConfirmPassword("DifferentPass456!");  // Mismatch intentional

        registerPage.chooseNewsletterYes();
        registerPage.checkPrivacyPolicy();
        registerPage.clickContinue();

        // Assertion 1: Warning is shown
        boolean warningDisplayed = registerPage.isWarningMessageDisplayed();
        logAssert("Warning message shown for password mismatch",
                warningDisplayed, "true", String.valueOf(warningDisplayed));
        Assert.assertTrue(warningDisplayed,
                "Should show error when passwords don't match");

        // Assertion 2: Warning mentions 'password' or 'confirm'
        String warning = registerPage.getWarningMessageText();
        boolean mentionsPassword = warning.toLowerCase().contains("password")
                                || warning.toLowerCase().contains("confirm");
        logAssert("Warning mentions 'password' or 'confirm'",
                mentionsPassword, "true",
                "Warning text: \"" + warning + "\"");
        Assert.assertTrue(mentionsPassword,
                "Warning should mention password mismatch. Actual: " + warning);

        System.out.println("\n  [RESULT] testPasswordsDoNotMatch --> PASSED\n");
    }

    // ─── Test 4: Missing Privacy Policy ────────────────────────────────────────

    @Test(description = "Registration fails without agreeing to privacy policy")
    public void testMissingPrivacyAgreement() {
        System.out.println("\n==================================================");
        System.out.println("  TEST: testMissingPrivacyAgreement");
        System.out.println("==================================================");

        logStep("Navigate to Register Page");
        navigateToRegisterPage();

        RegisterPage registerPage = new RegisterPage(driver);

        String email     = generateUniqueEmail();
        String loginName = generateUniqueLoginName();
        String password  = generatePassword();

        logStep("Fill all fields WITHOUT checking Privacy Policy, then submit");
        // Fill manually so we can skip checkPrivacyPolicy()
        registerPage.enterFirstName("Mousa");
        registerPage.enterLastName("AutoTest");
        registerPage.enterEmail(email);
        registerPage.enterTelephone(generatePhone());

        registerPage.enterAddress1("123 Test Street");
        registerPage.enterCity("Los Angeles");
        registerPage.enterPostcode("90001");
        registerPage.selectCountryByVisibleText("United States");
        registerPage.selectZoneByVisibleText("California");

        registerPage.enterLoginName(loginName);
        registerPage.enterPassword(password);
        registerPage.enterConfirmPassword(password);

        registerPage.chooseNewsletterYes();
        // Intentionally skip: registerPage.checkPrivacyPolicy()

        registerPage.clickContinue();

        // Assertion 1: Warning is shown
        boolean warningDisplayed = registerPage.isWarningMessageDisplayed();
        logAssert("Warning shown when Privacy Policy not checked",
                warningDisplayed, "true", String.valueOf(warningDisplayed));
        Assert.assertTrue(warningDisplayed,
                "Should show error when Privacy Policy not agreed");

        // Assertion 2: Warning mentions 'privacy' or 'agree'
        String warning = registerPage.getWarningMessageText();
        boolean mentionsPrivacy = warning.toLowerCase().contains("privacy")
                               || warning.toLowerCase().contains("agree");
        logAssert("Warning mentions 'privacy' or 'agree'",
                mentionsPrivacy, "true",
                "Warning text: \"" + warning + "\"");
        Assert.assertTrue(mentionsPrivacy,
                "Warning should mention Privacy Policy. Actual: " + warning);

        System.out.println("\n  [RESULT] testMissingPrivacyAgreement --> PASSED\n");
    }
}