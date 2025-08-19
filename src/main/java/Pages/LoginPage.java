package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LoginPage {
    WebDriver driver;
    public LoginPage(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public String getLoginFormTitle(){
      return driver.findElement(By.xpath("//div[@class='login-form']//h2")).getText();
    }

    public void enterLoginCreds(String email, String password){
        driver.findElement(By.xpath("//form[@action='/login']//input[@name='email']")).sendKeys(email);
        driver.findElement(By.xpath("//form[@action='/login']//input[@name='password']")).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(By.xpath("//form[@action='/login']//button")).click();
    }

    public String checkLoggedin(){
        return driver.findElement(By.xpath("//ul[@class='nav navbar-nav']//li//a[text()=' Logged in as ']//b")).getText();
    }

    public String checkInvalidLogin(){
        return driver.findElement(By.xpath("//form[@action='/login']//p")).getText();
    }
}
