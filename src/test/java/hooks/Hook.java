package hooks;

import Base.DriverInstance;
import com.aventstack.extentreports.MediaEntityBuilder;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hook extends DriverInstance {
    @Before
    public void setUp(){
        setDriver();
        getDriver().get("https://automationexercise.com/");
        getDriver().manage().window().maximize();
    }
    @AfterStep
    public void CaptureSS(Scenario scenario){
        byte[] screenshot = getDriver().getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "Step Pass Screenshot");

    }

    @After(order=1)
    public void captureFailure(Scenario scenario){
         if(scenario.isFailed()) {
           byte[] screenshot = getDriver().getScreenshotAs(OutputType.BYTES);
           scenario.attach(screenshot, "image/png", "Failure Screenshot");
       }
    }

    @After(order=0)
    public void tearDown(){
       quitDriver();
    }
}
