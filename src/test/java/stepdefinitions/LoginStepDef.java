package stepdefinitions;

import Screens.LoginPage;
import Screens.ProfilePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStepDef {

    WebDriver driver;

    LoginPage lgn ;

    ProfilePage profile;

    @Before
    public void setup() {

        //driver = new ChromeDriver();
    }

    @After
    public void tearDown() {

        //driver.quit();
    }
    @Given("user open toolsQa website")
    public void user_open_tools_qa_website() {
        // Write code here that turns the phrase above into concrete actions
       // driver = new ChromeDriver();
        driver.get("https://demoqa.com/login");
        driver.manage().window().maximize();

    }


    @When("user enters {string} in  userName")
    public void userEntersInUserName(String arg0) {
//        WebElement userName = driver.findElement(By.xpath("//input[@id='userName']"));
//        userName.sendKeys(arg0);

        // Page Object model

        lgn = new LoginPage(driver);
        lgn.enterUSerName(arg0);


    }

    @When("user enter password")
    public void user_enter_password() {
        // Write code here that turns the phrase above into concrete actions
//        WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
//        password.sendKeys("Papa@mummy25");

        lgn.enterPassword("Papa@mummy25");


    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        // Write code here that turns the phrase above into concrete actions

//        WebElement loginBtn = driver.findElement(By.xpath("//button[@id='login']"));
//        loginBtn.click();

        lgn.clickLoginBtn();

    }
    @Then("user should be able to login successfully")
    public void user_should_be_able_to_login_successfully() {
        // Write code here that turns the phrase above into concrete actions
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        WebElement label = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[@id='userName-value']"))
//        );

        profile = new ProfilePage(driver);
        System.out.println("Sample commit");

        String text = profile.getUserNameText();
        // How we verify actual condition
        Assert.assertEquals("riayadav",text);
    }

    @When("user clicks on logout button")
    public void user_clicks_on_logout_button() {
        // Write code here that turns the phrase above into concrete actions
      driver.findElement(By.id("submit")).click();
    }
    @Then("user should be log out succesfully")
    public void user_should_be_log_out_succesfully() {
        // Write code here that turns the phrase above into concrete actions
      String text = driver.findElement(By.xpath("//*[text()='Login in Book Store']")).getText();
        Assert.assertEquals("Login in Book Store",text);


    }


}
