package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;

public class SignupPage {

    WebDriver driver;
    public SignupPage(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public void checkOnHomePage(){
        Assert.assertEquals(driver.getTitle(),"Automation Exercise");
    }

    public void clickOnSignupOrLoginlink(){
        driver.findElement(By.xpath("//a[@href=\"/login\"]")).click();
    }
    public String getSignupFormTitle(){
        return driver.findElement(By.xpath("//div[@class='signup-form']//h2")).getText();
    }

    public void enterSignupDetails(String name, String email){
        driver.findElement(By.xpath("//div[@class='signup-form']//form//input[@name='name']")).sendKeys(name);
        driver.findElement(By.xpath("//div[@class='signup-form']//form//input[@name='email']")).sendKeys(email);
    }

    public void clickOnSignupButton(){
        driver.findElement(By.xpath("//div[@class='signup-form']//form//button")).click();
    }

    public void selectNameTitle(){
        driver.findElement(By.xpath("//input[@id='id_gender1']")).click();
    }

    public void setPassword(String password){
        driver.findElement(By.id("password")).sendKeys(password);
    }

    public void selectDateofBirth(String dob){
        List<String> dobParts = Arrays.asList(dob.split("-"));

        Select day = new Select(driver.findElement(By.id("days")));
        day.selectByVisibleText(dobParts.get(0));

        Select month = new Select(driver.findElement(By.id("months")));
        month.selectByVisibleText(dobParts.get(1));

        Select year = new Select(driver.findElement(By.id("years")));
        year.selectByVisibleText(dobParts.get(2));
    }

    public void enterCompanyDetails(String firstName, String lastName, String company){
        driver.findElement(By.id("first_name")).sendKeys(firstName);
        driver.findElement(By.id("last_name")).sendKeys(lastName);
        driver.findElement(By.id("company")).sendKeys(company);
    }

    public void enterAddress(String address, String state, String city, String zipcode, String mobileNumber){
        driver.findElement(By.id("address1")).sendKeys(address);
        driver.findElement(By.id("state")).sendKeys(state);
        driver.findElement(By.id("city")).sendKeys(city);
        driver.findElement(By.id("zipcode")).sendKeys(zipcode);
        driver.findElement(By.id("mobile_number")).sendKeys(mobileNumber);
    }

    public void clickOnCreateAccount(){
        driver.findElement(By.xpath("//button[text()='Create Account']")).click();
    }

    public String checkAccountCreated(){
        return driver.findElement(By.xpath("//h2[@data-qa=\"account-created\"]")).getText();
    }

}
