package stepDefinitions;

import java.io.File;
import java.io.IOException;

import java.sql.Driver;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;



public class Hooks {
	TestContextSetup testContextSetup;
	//after annotation does excute this annotation will get executed on any court after completing your current scerario
	// we have o create constructor we have to use dependency injector you can inject test Context set up
	
	public Hooks(TestContextSetup testContextSetup)
	{
		this.testContextSetup=testContextSetup;
	}
	// after hook will execute after completing the complete scenario
	@After
	public void AfterScenario() throws IOException
	{
		// testContextSetup we have to called testbase class in test base class we can call WebDriverManager method so as we can call driver
		//testContextSetup is heart of framework we are taking driver from webdriver manager method
		testContextSetup.testBase.WebDriverManager().quit();
	}
	//this method execute each and every step and there is class define in sceanrio  nothing but scenario you try to execute
	// it hold every information about scenario it is pass or fail
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException
	{
		//assign this to driver 
		WebDriver driver=testContextSetup.testBase.WebDriverManager();
	        if(scenario.isFailed())
	        {
	        	//once you told output type as file catch this to source path
	       File sourcePath= 	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	       // to convert into byte format why beacaue attach method accept in byte format
	     byte[]fileContent=  FileUtils.readFileToByteArray(sourcePath);
	        	// with the help of scenario you can attached to extends reports
	       //  we have to add apahe common utility help us to convert file to byte format
	       scenario.attach(fileContent,"image/png", "image");
	        }
			
	}
	
}
