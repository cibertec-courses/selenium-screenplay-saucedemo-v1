package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.questions.TheErrorMessage;
import edu.pe.cibertec.questions.TheProductCatalog;
import edu.pe.cibertec.tasks.Login;
import edu.pe.cibertec.ui.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;


public class LoginStepDefinitions {

    @Managed
    private WebDriver browser;

    private Actor pedro;

    @Before
    public void setUp() {
        pedro = Actor.named("Pedro").whoCan(BrowseTheWeb.with(browser));
    }

    @Given("Pedro is on the SauceDemo login page")
    public void pedro_is_on_the_SauceDemo_login_page() {
        pedro.attemptsTo(Open.url(LoginPage.URL));
    }

    @When("he logs in with username {string} and password {string}")
    public void he_logs_in_with_username_and_password(String username, String password) {
        pedro.attemptsTo(Login.withCredentials(username, password));
    }

    @Then("he should see the product catalog")
    public void he_should_see_the_product_catalog() {
        pedro.should(seeThat(TheProductCatalog.isDisplayed(), is(true)));
    }

    @Then("he should see the error message {string}")
    public void he_should_see_the_error_message(String message) {
        pedro.should(seeThat(TheErrorMessage.displayed(), equalTo(message)));
    }

}
