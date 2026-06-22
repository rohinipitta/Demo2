package Cucumber_Practice.StepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

public class LoginPageSteps {
    @Given("A Registraion pahe")
    public void a_registraion_pahe() {
        // Write code here that turns the phrase above into concrete actions
        System.out.print("At Regirstion page");

    }
    @When("User enters {string} and {string}")
    public void user_enters_and(String string1, String string2) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println(string1);
        System.out.println(string2);

    }
    @Then("Register to the page")
    public void register_to_the_page() {
        // Write code here that turns the phrase above into concrete actions

        System.out.println("User regristred succed");
    }
    @Given("A Login page")
    public void a_login_page() {
      System.out.println("User at login page");
    }
    @When("User enters")
    public void user_enters(List<String> dataTable) {
        System.out.println(dataTable.get(0));
        System.out.println(dataTable.get(1));
//        List<String> crdet=dataTable.asList(String.class);
//        System.out.println(crdet.get(0));
//        System.out.print(crdet.get(1));


    }
    @Then("login  to the page")
    public void login_to_the_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
