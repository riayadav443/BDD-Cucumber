package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;



public class Calculator_StepDef {

    long a;
    long b;
    long result;

    @Given("user enters {int} and {int}")
    public void user_enters_and(Integer int1, Integer int2) {
        // Write code here that turns the phrase above into concrete actions
        a = int1;
        b = int2;
    }
    @When("the user adds the numbers")
    public void the_user_adds_the_numbers() {
        // Write code here that turns the phrase above into concrete actions
        result = a + b;
    }
    @Then("the result should be {int}")
    public void the_result_should_be(Integer int1) {
        // Write code here that turns the phrase above into concrete actions
        long c = int1;
        System.out.println(c);
        System.out.println(result);
        Assert.assertEquals(c, result);
    }


    @When("the user multiply the numbers")
    public void the_user_multiply_the_numbers() {
        // Write code here that turns the phrase above into concrete actions
        result = a * b;
    }





}
