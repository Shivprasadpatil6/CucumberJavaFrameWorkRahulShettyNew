
package cucumberOptions;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="@target/failed_scenarios.txt"
//,dryRun=true
//dryrun true check all stepdefinition associate feature file for compliation
// glue tell path of stepDefinitions
//when you use monchrome is true then output would be more readable
,glue="stepDefinitions"
,monochrome=true
//,tags="@SmokeTest or @RegressionTest"
,plugin= {"pretty","html:target/cucumber.html","json:target/cucumber.json",
		// added cucumber plug in below for extent report
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
		}
)
//testng runner does not have ability we have to extends 
//AbstractTestNG class provide everything you need to wrap
// for maven command for single tags  mvn test -Dcucumber.filter.tags="@PlaceOrder"


public class FailedTestRunner extends AbstractTestNGCucumberTests  {
  
	// for parallel test case
	@Override
	@DataProvider(parallel=true)
	public Object[][]scenarios()
	{
		//when you are asking say super that means you are asking to execute the method present in this parent the class
		return super.scenarios();
	}
	// inteview quest-how do you make your test run parallel in cucumber using testing zero?
	//you will call the scenarios method from its parent class and send the parallel attribute true
}
