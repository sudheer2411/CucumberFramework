package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions (
		
		features = "D:\\selenium_TNS\\com.cucumberFramework\\featurefiles", // Path to feature files
		glue = "com.stepdefination", // Package containing step definitions
		plugin = {"pretty","html:target/cucumberreports.html"}, // Reports
		dryRun= false,// false starts the execution and true cross verify that every step from feature file has corresponding implementation.
		monochrome = true // Readable console output
		)

public class LoginRunner {

}


