package com.urbanladder.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features = {"src\\test\\resources\\features\\HomePage.feature",
				"src\\test\\resources\\features\\RegisterAndLogin.feature",
				"src\\test\\resources\\features\\SearchFunctionality.feature",
				"src\\test\\resources\\features\\TheProductDetails.feature",
"src\\test\\resources\\features\\VShoppingCartFunctionality.feature"},
		glue = "com.urbanladder.stepDefinition",
		tags = "@VerifyHomePage or @registrationAndLogin or @searchFunctionality or @productDetails or @shoppingcart" ,
		plugin = {"pretty","html:src/test/resources/Reports/cucumber-reports/CucumberTestReport.html",
							"json:src/test/resources/Reports/cucumber-reports/CucumberTestReport.json"
		}
)

public class RunnerUrbanLadderTestCase extends AbstractTestNGCucumberTests {

}