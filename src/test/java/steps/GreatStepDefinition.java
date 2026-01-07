package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jxl.common.Assert;

public class GreatStepDefinition {
    private int one;

    @Given("Always")
    public void empty() {
    }

    @When("I assign one to one")
    public void oneIsOne() {
        one = 1;
    }

    @Then("Then it is indeed one")
    public void responseStatus() {
        Assert.verify(one == 1);
    }
}
