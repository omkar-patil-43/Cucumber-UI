package Pages;

import Base.DriverInstance;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class HomePage extends DriverInstance {
    WebDriver driver;

    public HomePage(RemoteWebDriver driver){
        this.driver = driver;
    }

    public void viewProductPage(){
        driver.findElement(By.xpath("//a[@href='/products']")).click();
    }
    public void viewProduct(String Product){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement element = driver.findElement(By.xpath("//p[text()='"+Product+"']//parent::div//parent::div//parent::div//following-sibling::div[@class='choose']//ul//li//a"));
        js.executeScript("arguments[0].scrollIntoView(true);",element);
        js.executeScript("arguments[0].click();", element);
    }
}
