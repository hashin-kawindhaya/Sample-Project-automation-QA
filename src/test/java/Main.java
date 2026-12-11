import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.testng.Assert;




public class Main {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void before(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    //  Registration page loads
    @Test
    public void RegistrationPageLoads() {
        driver.get("http://localhost/food-delivery/register.php");

        // Expected: the registration page is displayed successfully
        wait.until(ExpectedConditions.urlContains("register.php"));
        Assert.assertTrue(driver.getCurrentUrl().contains("register.php"),
                "Registration page URL not loaded. Actual URL: " + driver.getCurrentUrl());

        WebElement form = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));
        Assert.assertTrue(form.isDisplayed(), "Registration form is not displayed");
    }

    // Successful Registration
    @Test
    public void verifySuccessfulRegistration() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("Hashini kawindhaya");

        // Step 3: Enter Email
        driver.findElement(By.name("email"))
                .sendKeys("hashinikawi" + System.currentTimeMillis()
                        + "@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711232123");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("Hashini@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("Hashini@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();

        // Step 9: Verify successful registration message
        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Account created. Log in to start ordering.')]")
                )
        );

        Assert.assertTrue(
                successMessage.isDisplayed(),
                "Registration success message is not displayed."
        );

        Assert.assertEquals(
                successMessage.getText().trim(),
                "Account created. Log in to start ordering.",
                "Incorrect registration success message."
        );
    }

    //Registration with existing email
    @Test
    public void verifyRegistrationWithExistingEmail() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("hashini");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("hashini@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711232123");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("Hashini@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("Hashini@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

        // Step 9: Verify error message
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'That email already has an account.')]")
                )
        );

        Assert.assertTrue(
                errorMessage.isDisplayed(),
                "Existing email error message is not displayed."
        );

        Assert.assertEquals(
                errorMessage.getText().trim(),
                "That email already has an account.",
                "Incorrect error message displayed for existing email."
        );
    }


    @Test
    public void verifyRegistrationWithEmptyAllFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

//        // Step 9: Verify error message
//        WebElement errorMessage = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'That email already has an account.')]")
//                )
//        );
//
//        Assert.assertTrue(
//                errorMessage.isDisplayed(),
//                "Existing email error message is not displayed."
//        );
//
//        Assert.assertEquals(
//                errorMessage.getText().trim(),
//                "That email already has an account.",
//                "Incorrect error message displayed for existing email."
//        );
    }

    @Test
    public void verifyRegistrationWithInvalidPhoneNumber() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("hashini");

        // Step 3: Enter Email
        driver.findElement(By.name("email"))
                .sendKeys("hashinikawi" + System.currentTimeMillis()
                        + "@gmail.com");

        // Step 4: Enter Invalid Phone Number
        driver.findElement(By.name("phone"))
                .sendKeys("071aassaaAaaaaa");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("Hashini@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm_password"))
                .sendKeys("Hashini@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

        // Step 9: Verify that invalid phone number is rejected
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Invalid phone')]")
                )
        );

        Assert.assertTrue(
                errorMessage.isDisplayed(),
                "Invalid phone number was accepted by the system."
        );
    }


    @Test
    public void verifyRegistrationPasswordMasking() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("hashini");

        // Step 3: Enter Email
        driver.findElement(By.name("email"))
                .sendKeys("hashinikawi" + System.currentTimeMillis()
                        + "@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711232123");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        WebElement password = driver.findElement(
                By.name("password"));

        password.sendKeys("Hashini@123");

        // Step 7: Enter Confirm Password
        WebElement confirmPassword = driver.findElement(
                By.name("confirm"));

        confirmPassword.sendKeys("Hashini@2002");

        // Step 8: Verify Password field is masked
        String passwordType = password.getAttribute("type");

        Assert.assertEquals(
                passwordType,
                "password",
                "Password field is not masked."
        );

        // Step 9: Verify Confirm Password field is masked
        String confirmPasswordType =
                confirmPassword.getAttribute("type");

        Assert.assertEquals(
                confirmPasswordType,
                "password",
                "Confirm Password field is not masked."
        );

        // Step 10: Verify entered password values
        Assert.assertEquals(
                password.getAttribute("value"),
                "Hashini@123",
                "Password value was not entered correctly."
        );

        Assert.assertEquals(
                confirmPassword.getAttribute("value"),
                "Hashini@2002",
                "Confirm Password value was not entered correctly."
        );

        System.out.println("Both password fields are masked successfully.");
    }

    //  Registration password mismatch
    @Test
    public void RegistrationMismatchedPasswords() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("Hashini kawindhaya");

        // Step 3: Enter Email
        driver.findElement(By.name("email"))
                .sendKeys("hashinikawi" + System.currentTimeMillis()
                        + "@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711232123");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("Hashini@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("Hashini@2001");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();

        // Step 9: Verify registration password mismatch message
        WebElement mismatchMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/div")
                )
        );

        Assert.assertTrue(
                mismatchMessage.isDisplayed(),
                "Passwords don’t match."
        );

        Assert.assertEquals(
                mismatchMessage.getText().trim(),
                "Passwords don’t match.",
                "Passwords don’t match."
        );
    }

    //  Registration week password
    @Test
    public void RegistrationWeekPasswords() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("Hashini kawindhaya");

        // Step 3: Enter Email
        driver.findElement(By.name("email"))
                .sendKeys("hashinikawi" + System.currentTimeMillis()
                        + "@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711232123");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Rathnapura");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();

        // Step 9: Verify registration password mismatch message
        WebElement weekMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/label[6]")
                )
        );

        Assert.assertTrue(
                weekMessage.isDisplayed(),
                "Please use at least 8 characters"
        );
    }

    @Test
    public void verifyRegistrationWithEmptyNameFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("gimhan@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

  }

    @Test
    public void verifyRegistrationWithEmptyEmailFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("gimhan");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();
    }

    @Test
    public void verifyRegistrationWithEmptyPhoneFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("gimhan");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("gimhan@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

//        // Step 9: Verify error message
//        WebElement errorMessage = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'That email already has an account.')]")
//                )
//        );
//
//        Assert.assertTrue(
//                errorMessage.isDisplayed(),
//                "Existing email error message is not displayed."
//        );
//
//        Assert.assertEquals(
//                errorMessage.getText().trim(),
//                "That email already has an account.",
//                "Incorrect error message displayed for existing email."
//        );
    }

    @Test
    public void verifyRegistrationWithEmptyAdressFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("Gimhan");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("gimhantharu@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

//        // Step 9: Verify error message
//        WebElement errorMessage = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'That email already has an account.')]")
//                )
//        );
//
//        Assert.assertTrue(
//                errorMessage.isDisplayed(),
//                "Existing email error message is not displayed."
//        );
//
//        Assert.assertEquals(
//                errorMessage.getText().trim(),
//                "That email already has an account.",
//                "Incorrect error message displayed for existing email."
//        );
    }

    @Test
    public void verifyRegistrationWithEmptyPasswordFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("gimhan");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("gimhan@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();
    }

    @Test
    public void verifyRegistrationWithEmptyConfirmPasswordFiled() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("gimhan");

        // Step 3: Enter Already Registered Email
        driver.findElement(By.name("email"))
                .sendKeys("gimhan@gmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("Eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();
    }


    @Test
    public void verifyRegistrationWithInvalidEmail() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Enter Name
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.name("name")))
                .sendKeys("gimhan");

        // Step 3: Enter Invalid Email (without @ symbol)
        WebElement email = driver.findElement(By.name("email"));

        email.sendKeys("gimhangmail.com");

        // Step 4: Enter Phone
        driver.findElement(By.name("phone"))
                .sendKeys("0711823244");

        // Step 5: Enter Delivery Address
        driver.findElement(By.name("address"))
                .sendKeys("eheliyagoda");

        // Step 6: Enter Password
        driver.findElement(By.name("password"))
                .sendKeys("gimhan@123");

        // Step 7: Enter Confirm Password
        driver.findElement(By.name("confirm"))
                .sendKeys("gimhan@123");

        // Step 8: Click Create Account button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Create account')]")))
                .click();

        // Step 9: Verify email validation message
        String validationMessage = email.getAttribute("validationMessage");

        Assert.assertTrue(
                validationMessage.contains("include an '@'"),
                "Invalid email validation message was not displayed. Actual: "
                        + validationMessage
        );

        // Step 10: Verify user remains on registration page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("register.php"),
                "User was redirected despite entering an invalid email."
        );

        System.out.println("Email validation message: " + validationMessage);
    }

    //"Already have an account? Log in" link redirects to the login page
    @Test
    public void verifyLoginLinkRedirectsToLoginPage() {

        // Step 1: Open Registration page
        driver.get("http://localhost/food-delivery/register.php");

        // Step 2: Verify Registration page is loaded
        wait.until(ExpectedConditions.urlContains("register.php"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("register.php"),
                "Registration page was not loaded."
        );

        // Step 3: Locate the Log in link
        WebElement loginLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Log in")
                )
        );

        // Step 4: Click Log in link
        loginLink.click();

        // Step 5: Wait until Login page is loaded
        wait.until(ExpectedConditions.urlToBe(
                "http://localhost/food-delivery/login.php"
        ));

        // Step 6: Verify redirection to Login page
        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/login.php",
                "User was not redirected to the Login page."
        );

        System.out.println("Successfully redirected to the Login page.");
    }

    //  Login page loads
    @Test
    public void LogInPageLoads() {
        driver.get("http://localhost/food-delivery/login.php");

        // Expected: the Login page is displayed successfully
        wait.until(ExpectedConditions.urlContains("login.php"));
        Assert.assertTrue(driver.getCurrentUrl().contains("login.php"),
                "Login page URL not loaded. Actual URL: " + driver.getCurrentUrl());

        WebElement form = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));
        Assert.assertTrue(form.isDisplayed(), "Login form is not displayed");
    }

    //Login
    @Test
    public void ValidUserEmailAndValidPasswodloginToSystem(){
        driver.get(" http://localhost/food-delivery/login.php");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")))
                .sendKeys("hashini@gmail.com");

        driver.findElement(By.id("password"))
                .sendKeys("Hashini@123");
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))

                .click();
    }

    @Test
    public void ValidUserEmailAndInvalidPasswodloginToSystem(){
        driver.get(" http://localhost/food-delivery/login.php");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")))
                .sendKeys("hashini@gmail.com");

        driver.findElement(By.id("password"))
                .sendKeys("Hashini@2001");

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();
    }

    @Test
    public void InvalidUserEmailAndValidPasswodloginToSystem(){
        driver.get(" http://localhost/food-delivery/login.php");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")))
                .sendKeys("admin@gmail.com");

        driver.findElement(By.id("password"))
                .sendKeys("Hashini@123");

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();
    }

    @Test
    public void EmptyEmailAndEmptyPasswodloginToSystem(){
        driver.get(" http://localhost/food-delivery/login.php");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")))
                .sendKeys("");

        driver.findElement(By.id("password"))
                .sendKeys("");

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();
    }

    @Test
    public void InvalidUserEmailAndInvalidPasswodloginToSystem(){
        driver.get(" http://localhost/food-delivery/login.php");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")))
                .sendKeys("admin@gmail.com");

        driver.findElement(By.id("password"))
                .sendKeys("Hashini@2001");

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();
    }


    @Test
    public void verifyLoginBlockedAfterTooManyFailedAttempts() {

        // Step 1: Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        String loginUrl = "http://localhost/food-delivery/login.php";

        // Step 2: Enter incorrect password repeatedly
        boolean accountLocked = false;

        for (int i = 1; i <= 10; i++) {

            // Enter valid email
            WebElement email = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("email")));

            email.clear();
            email.sendKeys("hashini@gmail.com");

            // Enter incorrect password
            WebElement password = driver.findElement(By.id("password"));

            password.clear();
            password.sendKeys("Wrong@123");

            // Click Login button
            wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("/html/body/main/form/p[1]/button")))
                    .click();

            System.out.println("Failed login attempt: " + i);

            // Check whether account/login is locked
            try {

                WebDriverWait shortWait =
                        new WebDriverWait(driver, Duration.ofSeconds(2));

                WebElement lockMessage = shortWait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Too many attempts. Wait 5 minutes and try again.')]")
                        )
                );

                if (lockMessage.isDisplayed()) {
                    accountLocked = true;

                    System.out.println(
                            "Login blocked after " + i + " failed attempts."
                    );

                    break;
                }

            } catch (org.openqa.selenium.TimeoutException e) {

                // Lockout message not displayed yet.
                // Continue with the next incorrect login attempt.
            }
        }

        // Step 3: Verify that login lockout was triggered
        Assert.assertTrue(
                accountLocked,
                "Login was not blocked after 10 failed attempts."
        );

        // Step 4: Enter valid email
        WebElement validEmail = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")));

        validEmail.clear();
        validEmail.sendKeys("hashini@gmail.com");

        // Step 5: Enter valid password
        WebElement validPassword = driver.findElement(
                By.id("password"));

        validPassword.clear();
        validPassword.sendKeys("Hashini@123");

        // Step 6: Click Login button
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")))
                .click();

        // Step 7: Verify login is still blocked
        WebElement finalLockMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Too many attempts. Wait 5 minutes and try again.')]")
                )
        );

        Assert.assertEquals(
                finalLockMessage.getText().trim(),
                "Too many attempts. Wait 5 minutes and try again.",
                "Incorrect login lockout message."
        );

        // Step 8: Verify user remains on Login page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("login.php"),
                "User was redirected despite the login lockout."
        );

        System.out.println(
                "PASS: Login remains blocked even with valid credentials."
        );
    }

    @Test
    public void verifyRegistrationLinkRedirectsToRegistrationPage() {

        // Step 1: Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Verify login page is loaded
        wait.until(ExpectedConditions.urlContains("login.php"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login.php"),
                "Registration page was not loaded."
        );

        // Step 3: Locate the registration in link
        WebElement registerLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Create an account")
                )
        );

        // Step 4: Click registration in link
        registerLink.click();

        // Step 5: Wait until registration page is loaded
        wait.until(ExpectedConditions.urlToBe(
                "http://localhost/food-delivery/register.php"
        ));

        // Step 6: Verify redirection to Login page
        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/register.php",
                "User was not redirected to the Registration page."
        );

        System.out.println("Successfully redirected to the Registration page.");
    }

    @Test
    public void verifyLoginWithSQLInjection() {

        // Step 1: Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Enter SQL injection input in Email field
        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        email.sendKeys("' OR '1'='1' -- ");

        // Step 3: Enter SQL injection input in Password field
        WebElement password = driver.findElement(By.id("password"));

        password.sendKeys("' OR '1'='1' -- ");

        // Step 4: Click Login button
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")
                )
        ).click();

        // Step 5: Verify that login is rejected
        wait.until(ExpectedConditions.urlContains("login.php"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("login.php"),
                "Security failure: User was redirected after SQL injection input."
        );

        // Step 6: Verify user is not redirected to dashboard
        Assert.assertFalse(
                driver.getCurrentUrl().contains("dashboard.php"),
                "Security failure: SQL injection bypassed authentication."
        );

        // Step 7: Verify login form remains displayed
        WebElement loginForm = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("form")
                )
        );

        Assert.assertTrue(
                loginForm.isDisplayed(),
                "Login form is not displayed after SQL injection attempt."
        );

        System.out.println(
                "PASS: SQL injection input did not bypass login authentication."
        );
    }


    @Test
    public void verifyLoginRejectsSQLInjectionInValidFormatEmail() {

        // Step 1: Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Enter SQL injection payload in Email field
        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        email.sendKeys("' OR '1'='1'--@gmail.com");

        // Step 3: Enter valid password
        WebElement password = driver.findElement(By.id("password"));

        password.sendKeys("Hashini@123");

        // Step 4: Click Login button
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")
                )
        ).click();

        // Step 5: Verify email validation message
        String validationMessage = email.getAttribute("validationMessage");

        Assert.assertTrue(
                validationMessage.contains("part followed by '@'"),
                "Expected email validation message was not displayed. Actual: "
                        + validationMessage
        );

        // Step 6: Verify user remains on Login page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("login.php"),
                "User was redirected despite invalid email input."
        );

        System.out.println(
                "Email validation message: " + validationMessage
        );

        System.out.println(
                "PASS: SQL injection payload was rejected by email validation."
        );
    }


    @Test
    public void verifyLoginRejectsSQLInjectionInPasswordField() {

        // Step 1: Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Enter valid Email
        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );

        email.sendKeys("hashini@gmail.com");

        // Step 3: Enter SQL injection payload in Password field
        WebElement password = driver.findElement(By.id("password"));

        password.sendKeys("' OR '1'='1' -- ");

        // Step 4: Click Login button
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/p[1]/button")
                )
        ).click();

        // Step 5: Verify error message
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Email or password is incorrect.')]")
                )
        );

        Assert.assertTrue(
                errorMessage.isDisplayed(),
                "Login error message was not displayed."
        );

        Assert.assertEquals(
                errorMessage.getText().trim(),
                "Email or password is incorrect.",
                "Incorrect error message displayed."
        );

        // Step 6: Verify user remains on Login page
        Assert.assertTrue(
                driver.getCurrentUrl().contains("login.php"),
                "Security failure: User was redirected after SQL injection input."
        );

        System.out.println(
                "PASS: SQL injection payload in Password field was rejected."
        );
    }

    //  Restaurants page loads
    @Test
    public void RestaurantsPageLoads() {
        driver.get("http://localhost/food-delivery/index.php");

        // Expected: the Restaurants page is displayed successfully
        wait.until(ExpectedConditions.urlContains("index.php"));
        Assert.assertTrue(driver.getCurrentUrl().contains("index.php"),
                "Restaurants page URL not loaded. Actual URL: " + driver.getCurrentUrl());

        WebElement form = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));
        Assert.assertTrue(form.isDisplayed(), "Restaurants form is not displayed");
    }


    @Test
    public void verifyRestaurantSearchFunctionality() {

        //  Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 6: Click Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );

        restaurantsButton.click();

        //  Locate Search field
        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/input")
                )
        );

        //  Enter restaurant name
        searchField.sendKeys("Green Bowl");

        //  Click Search button
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form/button")
                )
        );

        searchButton.click();

        //  Verify Green Bowl restaurant is displayed
        WebElement restaurantName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Green Bowl')]")
                )
        );

        Assert.assertTrue(
                restaurantName.isDisplayed(),
                "Green Bowl restaurant was not displayed."
        );

        //  Verify restaurant category and delivery fee
        WebElement restaurantDetails = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Healthy') and contains(text(),'Delivery Rs. 100.00')]")
                )
        );

        Assert.assertTrue(
                restaurantDetails.isDisplayed(),
                "Restaurant category or delivery fee is incorrect."
        );

        //  Verify restaurant description
        WebElement description = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Salads, wraps and smoothies.')]")
                )
        );

        Assert.assertTrue(
                description.isDisplayed(),
                "Restaurant description was not displayed."
        );

        System.out.println(
                "PASS: Green Bowl restaurant search completed successfully."
        );
    }



    @Test
    public void verifyRestaurantSearchReturnsNoMatchingResults() {

        //  Open the login page
        driver.get("http://localhost/food-delivery/login.php");


        // Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        //  Enter "rice" in the search bar
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/input")
                )
        );

        searchBox.clear();
        searchBox.sendKeys("rice");

        //  Click the Search button
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(normalize-space(.),'Search')]")
                )
        );
        searchButton.click();

        // Verify the no matching results message
        WebElement noResultsMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/div/p")
                )
        );

        String actualMessage = noResultsMessage.getText();

        Assert.assertEquals(
                actualMessage.trim(),
                "No restaurants match “rice”. Try another search.",
                "The expected no-results message was not displayed."
        );
    }


    @Test
    public void verifyRestaurantCardOpensMenuPage() {

        // Step 1: Open the login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );

        restaurantsButton.click();

        // Step 3: Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );

        spiceGardenCard.click();

        // Step 4: Verify the expected menu page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/restaurant.php?id=1",
                "Spice Garden menu page URL is incorrect."
        );

        // Step 5: Verify restaurant name
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Spice Garden')]")
                )).isDisplayed(),
                "Restaurant name was not displayed."
        );

        // Step 6: Verify cuisine
        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Sri Lankan')]")
                ).isDisplayed(),
                "Restaurant cuisine was not displayed."
        );

        // Step 7: Verify delivery fee
        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Delivery Rs. 150.00')]")
                ).isDisplayed(),
                "Delivery fee was not displayed."
        );

        // Step 8: Verify Chicken kottu
        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Chicken kottu')]")
                ).isDisplayed(),
                "Chicken kottu was not displayed."
        );

        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Rs. 950.00')]")
                ).isDisplayed(),
                "Chicken kottu price was not displayed."
        );

        // Step 9: Verify Egg hoppers (3)
        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Egg hoppers (3)')]")
                ).isDisplayed(),
                "Egg hoppers (3) was not displayed."
        );

        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Rs. 450.00')]")
                ).isDisplayed(),
                "Egg hoppers price was not displayed."
        );

        // Step 10: Verify Rice and curry
        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Rice and curry')]")
                ).isDisplayed(),
                "Rice and curry was not displayed."
        );

        Assert.assertTrue(
                driver.findElement(
                        By.xpath("//*[contains(normalize-space(.),'Rs. 650.00')]")
                ).isDisplayed(),
                "Rice and curry price was not displayed."
        );

        // Step 11: Verify Add buttons are displayed
        java.util.List<WebElement> addButtons = driver.findElements(
                By.xpath("//button[contains(normalize-space(.),'Add')]")
        );

        Assert.assertTrue(
                addButtons.size() >= 3,
                "Add buttons were not displayed for all menu items."
        );
    }


    @Test
    public void verifyAddMenuItemToCart() {

        // Step 1: Open the login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        // Step 3: Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );
        spiceGardenCard.click();

        // Step 4: Verify Spice Garden menu page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/restaurant.php?id=1",
                "Spice Garden menu page was not opened."
        );

        // Step 5: Locate and click the first Add button
        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div[1]/form/button")
                )
        );

        addButton.click();

        // Step 6: Verify the success message
        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/div[1]")
                )
        );

        String actualMessage = successMessage.getText().trim();

        Assert.assertEquals(
                actualMessage,
                "Added to cart.",
                "The item was not successfully added to the cart."
        );
    }

    //  cart page loads
    @Test
    public void CartPageLoads() {
        driver.get("http://localhost/food-delivery/cart.php");

        // Expected: the Login page is displayed successfully
        wait.until(ExpectedConditions.urlContains("cart.php"));
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.php"),
                "cart page URL not loaded. Actual URL: " + driver.getCurrentUrl());

        WebElement form = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("form")));
        Assert.assertTrue(form.isDisplayed(), "cart form is not displayed");
    }



    @Test
    public void verifyUpdateCartRecalculatesTotals() {

        //  Open Login page
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        // Step 3: Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );
        spiceGardenCard.click();

        // Step 4: Verify Spice Garden menu page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        // Step 5: Click Add button for Chicken kottu
        WebElement chickenKottuAddButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//*[contains(normalize-space(.),'Chicken kottu')]"
                                        + "/ancestor::*[self::div or self::article][.//button[contains(.,'Add')]][1]"
                                        + "//button[contains(normalize-space(.),'Add')]"
                        )
                )
        );
        chickenKottuAddButton.click();

        // Step 6: Verify item added confirmation
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Added to cart.')]")
                )
        );

        // Step 7: Click the Cart button
        WebElement cartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[4]")
                )
        );
        cartButton.click();

        // Step 8: Verify Cart page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 9: Locate the Chicken kottu row
        WebElement chickenKottuRow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div")
                )
        );

        // Step 10: Change Chicken kottu quantity to 2
        WebElement quantityField = chickenKottuRow.findElement(
                By.xpath("/html/body/main/form/div/div[2]/input")
        );

        quantityField.clear();
        quantityField.sendKeys("2");

        // Step 11: Click Update cart button
        WebElement updateCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(normalize-space(.),'Update cart')]")
                )
        );
        updateCartButton.click();

        // Step 12: Wait for updated cart values
        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"),
                        "Chicken kottu"
                )
        );

        String pageText = driver.findElement(By.tagName("body")).getText();

        // Step 13: Verify Chicken kottu line total
        Assert.assertTrue(
                pageText.contains("Rs. 1,900.00"),
                "Incorrect line total. Expected Rs. 1,900.00"
        );


    }


    @Test
    public void verifyLoginToCheckoutRedirectsToLoginPage() {

        // Step 1: Open the login page without logging in
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        // Step 3: Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );
        spiceGardenCard.click();

        // Step 4: Verify Spice Garden menu page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        // Step 5: Click Add button for Chicken kottu
        WebElement chickenKottuAddButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//*[contains(normalize-space(.),'Chicken kottu')]"
                                        + "/ancestor::*[self::div or self::article]"
                                        + "[.//button[contains(.,'Add')]][1]"
                                        + "//button[contains(normalize-space(.),'Add')]"
                        )
                )
        );
        chickenKottuAddButton.click();

        // Step 6: Verify item added confirmation
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Added to cart.')]")
                )
        );

        // Step 7: Click the Cart button
        WebElement cartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[4]")
                )
        );
        cartButton.click();

        // Step 8: Verify Cart page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 9: Locate the Chicken kottu cart section
        WebElement chickenKottuRow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div")
                )
        );

        // Step 10: Change Chicken kottu quantity to 2
        WebElement quantityField = chickenKottuRow.findElement(
                By.xpath(".//div[2]/input")
        );

        quantityField.clear();
        quantityField.sendKeys("2");

        // Step 11: Click Update cart button
        WebElement updateCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(normalize-space(.),'Update cart')]")
                )
        );
        updateCartButton.click();

        // Step 12: Wait for the cart page to update
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 13: Click "Log in to check out" button
        WebElement loginToCheckoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//*[self::a or self::button]"
                                        + "[contains(normalize-space(.),'Log in to check out')]"
                        )
                )
        );
        loginToCheckoutButton.click();

        // Step 14: Verify redirection to the login page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/login.php"
                )
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/login.php",
                "Unauthenticated user was not redirected to the login page."
        );
    }


    @Test
    public void verifyCartPreservedAfterLoginAndCheckoutDisplayed() {

        //  Open the login page without logging in
        driver.get("http://localhost/food-delivery/login.php");

        // Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        //  Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );
        spiceGardenCard.click();

        //  Verify Spice Garden menu page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        // Add Chicken kottu to the cart
        WebElement chickenKottuAddButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//*[contains(normalize-space(.),'Chicken kottu')]"
                                        + "/ancestor::*[self::div or self::article]"
                                        + "[.//button[contains(.,'Add')]][1]"
                                        + "//button[contains(normalize-space(.),'Add')]"
                        )
                )
        );
        chickenKottuAddButton.click();

        //  Verify item added confirmation
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Added to cart.')]")
                )
        );

        //  Click the Cart button
        WebElement cartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[4]")
                )
        );
        cartButton.click();

        //  Verify Cart page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        //  Locate the Chicken kottu cart section
        WebElement chickenKottuRow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div")
                )
        );

        //  Change Chicken kottu quantity to 2
        WebElement quantityField = chickenKottuRow.findElement(
                By.xpath(".//div[2]/input")
        );

        quantityField.clear();
        quantityField.sendKeys("2");

        //  Click Update cart button
        WebElement updateCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(normalize-space(.),'Update cart')]")
                )
        );
        updateCartButton.click();

        //  Wait for cart page to update
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        //  Click Log in to check out
        WebElement loginToCheckoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "/html/body/main/p[2]/a"
                        )
                )
        );
        loginToCheckoutButton.click();

        //  Verify login page is displayed
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/login.php"
                )
        );

        //  Enter valid email
        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );
        email.sendKeys("hashini@gmail.com");

        //  Enter valid password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Hashini@123");

        //  Click Log in button
        driver.findElement(
                By.xpath("/html/body/main/form/p[1]/button")
        ).click();

        //  Wait for successful login
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/index.php"
                )
        );

        //  Navigate to the Cart page
        driver.get("http://localhost/food-delivery/cart.php");

        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        //  Verify Chicken kottu is still in the cart
        String pageText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        ).getText();

        Assert.assertTrue(
                pageText.contains("Chicken kottu"),
                "Chicken kottu was not preserved after login."
        );

        //  Verify quantity is 2
        WebElement preservedQuantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div/div[2]/input")
                )
        );

        Assert.assertEquals(
                preservedQuantity.getAttribute("value"),
                "2",
                "Cart quantity was not preserved after login."
        );

        //  Verify line total
        Assert.assertTrue(
                pageText.contains("Rs. 1,900.00"),
                "Incorrect Chicken kottu line total."
        );

        // Step 26: Verify checkout section
        Assert.assertTrue(
                pageText.contains("Delivery address"),
                "Delivery address field was not displayed."
        );

        Assert.assertTrue(
                pageText.contains("rathnapura"),
                "Saved delivery address was not displayed."
        );


        Assert.assertTrue(
                pageText.contains("Note"),
                "Note field was not displayed."
        );

        Assert.assertTrue(
                pageText.contains("Cash on delivery"),
                "Cash on delivery option was not displayed."
        );

        Assert.assertTrue(
                pageText.contains("Place order"),
                "Place order button was not displayed."
        );
    }


    @Test
    public void verifyPlaceOrderSuccessfully() {

        // Step 1: Open the login page without logging in
        driver.get("http://localhost/food-delivery/login.php");

        // Step 2: Click the Restaurants button
        WebElement restaurantsButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[1]")
                )
        );
        restaurantsButton.click();

        // Step 3: Click the Spice Garden restaurant card
        WebElement spiceGardenCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/div/a[3]")
                )
        );
        spiceGardenCard.click();

        // Step 4: Verify Spice Garden menu page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/restaurant.php?id=1"
                )
        );

        // Step 5: Add Chicken kottu to the cart
        WebElement chickenKottuAddButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//*[contains(normalize-space(.),'Chicken kottu')]"
                                        + "/ancestor::*[self::div or self::article]"
                                        + "[.//button[contains(.,'Add')]][1]"
                                        + "//button[contains(normalize-space(.),'Add')]"
                        )
                )
        );
        chickenKottuAddButton.click();

        // Step 6: Verify item added confirmation
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Added to cart.')]")
                )
        );

        // Step 7: Click the Cart button
        WebElement cartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/header/nav/a[4]")
                )
        );
        cartButton.click();

        // Step 8: Verify Cart page URL
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 9: Locate the Chicken kottu cart section
        WebElement chickenKottuRow = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div")
                )
        );

        // Step 10: Change Chicken kottu quantity to 2
        WebElement quantityField = chickenKottuRow.findElement(
                By.xpath(".//div[2]/input")
        );

        quantityField.clear();
        quantityField.sendKeys("2");

        // Step 11: Click Update cart button
        WebElement updateCartButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(normalize-space(.),'Update cart')]")
                )
        );
        updateCartButton.click();

        // Step 12: Wait for cart page to update
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 13: Click Log in to check out
        WebElement loginToCheckoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/p[2]/a")
                )
        );
        loginToCheckoutButton.click();

        // Step 14: Verify login page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/login.php"
                )
        );

        // Step 15: Enter valid email
        WebElement email = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("email")
                )
        );
        email.sendKeys("hashini@gmail.com");

        // Step 16: Enter valid password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Hashini@123");

        // Step 17: Click Log in button
        driver.findElement(
                By.xpath("/html/body/main/form/p[1]/button")
        ).click();

        // Step 18: Wait for successful login
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/index.php"
                )
        );

        // Step 19: Navigate to the Cart page
        driver.get("http://localhost/food-delivery/cart.php");

        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/cart.php"
                )
        );

        // Step 20: Verify cart item and quantity
        String pageText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("body")
                )
        ).getText();

        Assert.assertTrue(
                pageText.contains("Chicken kottu"),
                "Chicken kottu was not preserved after login."
        );

        WebElement preservedQuantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("/html/body/main/form/div/div[2]/input")
                )
        );

        Assert.assertEquals(
                preservedQuantity.getAttribute("value"),
                "2",
                "Cart quantity was not preserved."
        );

        // Step 21: Verify delivery address
        Assert.assertTrue(
                pageText.contains("rathnapura"),
                "Delivery address was not displayed."
        );

        // Step 22: Verify phone number
//        Assert.assertTrue(
//                pageText.contains("0711232123"),
//                "Phone number was not displayed."
//        );

        // Step 23: Verify payment option
        Assert.assertTrue(
                pageText.contains("Cash on delivery"),
                "Cash on delivery option was not displayed."
        );

        // Step 24: Enter note for the rider
        WebElement noteField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//textarea")
                )
        );

        noteField.clear();
        noteField.sendKeys("nimal");

        // Step 25: Click Place order button
        WebElement placeOrderButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/main/form[2]/input[4]")
                )
        );

        placeOrderButton.click();

        // Step 26: Verify redirection to Orders page
        wait.until(
                ExpectedConditions.urlToBe(
                        "http://localhost/food-delivery/orders.php"
                )
        );

        Assert.assertEquals(
                driver.getCurrentUrl(),
                "http://localhost/food-delivery/orders.php",
                "User was not redirected to the Orders page."
        );

        // Step 27: Verify successful order confirmation
        WebElement orderConfirmation = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(normalize-space(.),'Order #3 placed. Track it below.')]")
                )
        );

        Assert.assertEquals(
                orderConfirmation.getText().trim(),
                "Order #3 placed. Track it below.",
                "Order confirmation message was not displayed."
        );
    }






































    // .............screenshort.............//

    public void takeScreenshot(String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            File dest = new File("screenshots/" + testName + ".png");

            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            takeScreenshot(result.getName() + "_PASS");
        }
        else if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(result.getName() + "_FAIL");
        }

        if (driver != null) {
            driver.quit();
        }
    }
}
