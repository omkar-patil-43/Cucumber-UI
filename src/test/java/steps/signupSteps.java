package steps;

import Base.DriverInstance;
import Pages.LoginPage;
import Pages.SignupPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;



public class signupSteps extends DriverInstance {

    SignupPage signupPage = new SignupPage(DriverInstance.getDriver());

    @Given("Home page is visible successfully")
    public void homePageIsVisibleSuccessfully() {
        signupPage.checkOnHomePage();
    }

    @When("User clicks on Signup-Login button")
    public void userClicksOnButton() {
        signupPage.clickOnSignupOrLoginlink();
    }

    @Then("{string} is visible")
    public void verifyTextIsVisible(String text) {
        Assert.assertEquals(signupPage.getSignupFormTitle(),text);
    }

    @When("User enters {string} and {string} address")
    public void userEntersNameAndEmail(String name, String email) {
        signupPage.enterSignupDetails(name,email);
    }

    @When("Clicks Signup button")
    public void clicksButton() {
        signupPage.clickOnSignupButton();
    }

    @When("User selects title")
    public void userSelectsTitle() {
        signupPage.selectNameTitle();

    }

    @When("Enters {string}")
    public void entersPassword(String password) {
        signupPage.setPassword(password);
    }

    @When("Selects {string}")
    public void selectsDateOfBirth(String dob) {
        signupPage.selectDateofBirth(dob);
    }

    @When("Enters {string}, {string}, and {string}")
    public void entersFirstLastCompany(String firstName, String lastName, String company) {
        signupPage.enterCompanyDetails(firstName,lastName,company);
    }

    @When("Enters {string}, {string}, {string}, {string}, and {string}")
    public void entersAddressDetails(String address, String state, String city, String zipcode, String mobileNumber) {
        signupPage.enterAddress(address,state,city,zipcode,mobileNumber);
    }

    @When("User clicks on create account")
    public void userClicksOnCreateAccount() {
        signupPage.clickOnCreateAccount();
    }

    @Then("Verify that account is created successfully")
    public void verifyAccountIsCreatedSuccessfully() {
        Assert.assertEquals(signupPage.checkAccountCreated(),"Account Created!");
    }




}
