package steps;

import Base.DriverInstance;
import Pages.LoginPage;
import Pages.SignupPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class loginSteps {
    LoginPage loginPage = new LoginPage(DriverInstance.getDriver());
    SignupPage signupPage = new SignupPage(DriverInstance.getDriver());

    @When("Verify {string} is visible")
    public void verifyIsVisible(String msg) {
        Assert.assertEquals(loginPage.getLoginFormTitle(),msg);
    }

    @Then("Enter correct {string} address and {string}")
    public void enterCorrectAddressAnd(String email, String password) {
        loginPage.enterLoginCreds(email,password);
    }

    @When("Click login button")
    public void clickLoginButton() {
        loginPage.clickLogin();
    }

    @Then("Verify that Logged in as {string} is visible")
    public void verifyThatIsVisible(String name) {
        Assert.assertEquals(loginPage.checkLoggedin(),name);
    }

    @Then("Verify that {string} message is visible")
    public void invalidLoginCheck(String msg){
        Assert.assertEquals(loginPage.checkInvalidLogin(), msg);
    }
}
