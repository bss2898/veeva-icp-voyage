package stepDefinitions;

import com.sun.source.tree.AssertTree;
import hooks.Hooks;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.Logged_in_Page;
import pages.LoginPage;

public class MyStepdefs {
    HomePage home;
    LoginPage login;
    Logged_in_Page loggegIn;

    @Given("user opens the login page")
    public void userOpensTheLoginPage() {
        home=new HomePage(Hooks.driver,Hooks.wait);
        home.go_to_login();
        login=new LoginPage(Hooks.driver,Hooks.wait);
    }

    @When("user enters valid credentials")
    public void userEntersValidCredentials() {
        login.enter_login_details("zoro12@gmail.com","1234");
        login.click_login();
    }
    @Then("user should see the successful login")
    public void userShouldSeeTheSuccessfulLogin() {
        loggegIn=new Logged_in_Page(Hooks.driver,Hooks.wait);
        String actual=loggegIn.return_logged_in_user();

        Assert.assertTrue(actual.contains("Logged in as"));
    }
}
