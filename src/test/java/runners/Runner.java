package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(tags="@apiTest", features="src/test/resources/features", glue="stepdefinitions",
        plugin={"pretty", "html:target/cucumber-report.html", "json:target/cucumber.json"}
)
public class Runner {
	
}