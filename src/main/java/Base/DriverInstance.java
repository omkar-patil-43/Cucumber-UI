package Base;

// Importing necessary Selenium classes
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class manages WebDriver instances using ThreadLocal for parallel test execution.
 */
public class DriverInstance {

    // ThreadLocal ensures each thread gets its own instance of RemoteWebDriver.
    private static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<>();

    /**
     * Initializes and sets the WebDriver instance for the current thread.
     * Here, ChromeDriver is used (you can change to any browser).
     */
    public static void setDriver() {
        RemoteWebDriver webDriver = new ChromeDriver();
        driver.set(webDriver);

    }

    /**
     * Returns the WebDriver instance associated with the current thread.
     */
    public static RemoteWebDriver getDriver() {
        return driver.get();
    }

    /**
     * Quits the WebDriver instance and removes it from ThreadLocal to prevent memory leaks.
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();  // Close the browser and end the session
            driver.remove();      // Remove the driver reference from ThreadLocal
        }
    }
}
