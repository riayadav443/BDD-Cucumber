package stepdefinitions;

import Screens.eComDashboardPage;
import Screens.eComLoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class eCommerceStepDef {


    WebDriver driver;

    eComLoginPage loginPage;
    eComDashboardPage dashboardPage;

    @Given("user opens {string} website")
    public void user_opens_website(String URL) {
        // Write code here that turns the phrase above into concrete actions
                 driver = new ChromeDriver();
                 driver.manage().window().maximize();
                 driver.get(URL);
    }

    @When("user enters {string} in email")
    public void user_enters_in_email(String email) {
        // Write code here that turns the phrase above into concrete actions
        loginPage = new eComLoginPage(driver);
        loginPage.enterEmail(email);

    }
    @When("user enters {string} in password")
    public void user_enters_in_password(String pwd) {
        // Write code here that turns the phrase above into concrete actions
        loginPage.enterPassword(pwd);

    }
    @When("user clicks on Login button")
    public void user_clicks_on_login_button() {
        // Write code here that turns the phrase above into concrete actions
        loginPage.clickLogin();

    }
    @When("user search for {string}")
    public void user_search_for(String item) {
        // Write code here that turns the phrase above into concrete actions
        dashboardPage = new eComDashboardPage(driver);
        dashboardPage.enterSearch(item);

    }
    @When("user clicks on add to cart")
    public void user_clicks_on_add_to_cart() {
        // Write code here that turns the phrase above into concrete actions
        dashboardPage.clickAddToCartBtn();
        dashboardPage.clickCartBtn();

    }



    @Then("user should be able to see {string} item in the cart")
    public void userShouldBeAbleToSeeItemInTheCart(String item) {
        // Write code here that turns the phrase above into concrete actions

        Assert.assertTrue(dashboardPage.isItemAddedToCart(item));

    }
}
