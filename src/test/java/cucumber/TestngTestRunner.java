package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/cucumber",glue="rahulshettyacademy.stepDefinations",
monochrome=true,tags="@Regression",plugin= {"html:target/cucumber.html"}) //@CucumberOptions is used to configure how your tests run. When you integrate it with TestNG
//use this tag we need to use helper attribute 
public class TestngTestRunner extends AbstractTestNGCucumberTests {

}
