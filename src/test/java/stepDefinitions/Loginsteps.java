package stepDefinitions;





import Pages.Loginpage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class Loginsteps {

    Loginpage loginPage = new Loginpage();

    @Given("user is on the login page")
    public void user_is_on_login_page() {
        Assert.assertTrue(true, "User is on OrangeHRM login page");
    }

    @When("user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("clicks on login button")
    public void clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        Assert.assertTrue(loginPage.isUserLoggedIn(), "Login failed!");
    }

    @Then("an error message {string} should be displayed")
    public void error_message_should_be_displayed(String expected) {
        Assert.assertEquals(loginPage.getErrorMessage(), expected);
    }

    @Then("error message {string} should appear")
    public void error_message_should_appear(String expected) {
        Assert.assertEquals(loginPage.getErrorMessage(), expected);
    }
}

