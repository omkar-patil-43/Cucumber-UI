package steps;

import Base.DriverInstance;
import Pages.HomePage;
import Pages.ViewProductPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class viewProductSteps extends DriverInstance{

    ViewProductPage ProductPage = new ViewProductPage(DriverInstance.getDriver());
    HomePage HomePage = new HomePage(DriverInstance.getDriver());

    @Then("Click on products button")
    public void clickOnProductsButton() {
        HomePage.viewProductPage();
    }
    @Then("Click on view product button to view {string} details")
    public void clickOnViewProductButtonToView(String productName) {
        HomePage.viewProduct(productName);
    }
    @Then("Verify product name as {string}")
    public void verifyProductName(String productName) {
        Assert.assertEquals(ProductPage.getProductName(),productName);
    }

    @Then("Verify product category as {string}")
    public void verifyProductCategory(String category) {
       Assert.assertEquals(ProductPage.getProductCategory(),category);
    }

    @Then("Verify product price as {string}")
    public void verifyProductPrice(String price) {
       Assert.assertEquals(ProductPage.getProductPrice(),price);
    }

    @Then("Verify product availability as {string}")
    public void verifyProductAvailability(String availability) {
       Assert.assertEquals(ProductPage.getProductAvailable(),availability);
    }

    @Then("Verify product condition as {string}")
    public void verifyProductCondition(String condition) {
       Assert.assertEquals(ProductPage.getProductCondition(),condition);
    }

    @Then("Verify product Brand as {string}")
    public void verifyProductBrand(String brand) {
       Assert.assertEquals(ProductPage.getProductBrand(),brand);
    }

}
