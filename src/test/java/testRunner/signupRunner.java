package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/java/features/signupFeature.feature"},
        glue = {"steps", "hooks"},
        monochrome = true,
        snippets = io.cucumber.testng.CucumberOptions.SnippetType.CAMELCASE,
        plugin={"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        dryRun = false
)
public class signupRunner extends AbstractTestNGCucumberTests {
}
