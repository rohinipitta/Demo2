package Cucumber_Practice.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Cucumber_Practice/features/Login.feature" , glue="Cucumber_Practice.StepDefinations")
public class LoginPageRunner extends AbstractTestNGCucumberTests {
}
