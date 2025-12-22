package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import AutomationPractice.Factory.Driverfactory;
import Utils.Extentmanager;



public class Hooks {
	
	public static ExtentReports extent;
    public static ExtentTest scenarioTest;
	
	@Before
    public void setup() {
        Driverfactory.initDriver();
        Driverfactory.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
   
	
	
	}

    @After
    public void teardown(Scenario scenario) {

        // Screenshot on failure
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) Driverfactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Step Screenshot");
        }
        
        if (scenario.isFailed()) {
            scenarioTest.fail("Scenario Failed ❌");
        } else {
            scenarioTest.pass("Scenario Passed ✅");
        }
        extent.flush();
    

        Driverfactory.quitDriver();
    }

   

    @Before
    public void beforeScenario(Scenario scenario) {

        extent = Extentmanager.getExtentReport();
        scenarioTest = extent.createTest(scenario.getName());
    }

   
  }
    
    
    
    
    
    
    
    

