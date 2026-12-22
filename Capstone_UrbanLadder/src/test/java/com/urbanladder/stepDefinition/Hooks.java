package com.urbanladder.stepDefinition;

import com.urbanladder.utility.Base;
import com.urbanladder.utility.CaptureScreenShot;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;

public class Hooks {

	@BeforeAll
	public static void initBrowser() {
//		System.out.println("Opening the browser");
//		Base.driver = new ChromeDriver();
		Base.getBrowser();
	}

	@After
	public void errorScrnShot(Scenario scenario) {

		if (scenario.isFailed()) {
			CaptureScreenShot screenShot = new CaptureScreenShot();
			screenShot.getErrorScrnShot(Base.driver);
		}
	}
	
	@AfterAll
	public static void closeBrowser() {
//		Base.driver.quit();
	}

}


