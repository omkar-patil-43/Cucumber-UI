package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.util.List;

public class ViewProductPage {
    WebDriver driver;

    public ViewProductPage(RemoteWebDriver driver){
        this.driver = driver;
    }

    public String getProductName(){
        return driver.findElement(By.xpath("//div[@class='product-information']//h2")).getText();
    }

    public String getProductCategory(){
        String temp = driver.findElement(By.xpath("//div[@class='product-information']//p[1]")).getText();
        String[] p = temp.split(": ");
        return p[1];
    }

    public String getProductPrice(){
        String temp = driver.findElement(By.xpath("//div[@class='product-information']//span//span[1]")).getText();
        String[] p = temp.split("\\. ");

        return p[1];
    }

    public int getProductQuantity(){
       return Integer.parseInt(driver.findElement(By.xpath("//div[@class='product-information']//span//input[@id='quantity']")).getAttribute("value"));
    }

    public String getProductAvailable(){
        String temp = driver.findElement(By.xpath("//div[@class='product-information']//p[2]")).getText();
        String[] p = temp.split(": ");
        return p[1];
    }

    public String getProductCondition(){
        String temp =  driver.findElement(By.xpath("//div[@class='product-information']//p[3]")).getText();
        String[] p = temp.split(": ");
        return p[1];
    }

    public String getProductBrand(){
        String temp = driver.findElement(By.xpath("//div[@class='product-information']//p[4]")).getText();
        String[] p = temp.split(": ");
        return p[1];
    }

    public void addProductToCart(){
        driver.findElement(By.xpath("//div[@class='product-information']//span//button")).click();
    }





}
