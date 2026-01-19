package org.YashuLearnings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExtentReportsdemo {
 
	ExtentSparkReporter reporter;
	ExtentReports extent;
		
	@BeforeTest
	public void config()
	{
		//ExtentReports , //ExtentSparkReporter
		
	    String path =	System.getProperty("user.dir")+"\\reports\\index.html";		
		reporter = new ExtentSparkReporter(path);		
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester","Yashu");
		
	}
    @Test
    public void initialDemo() {

       ExtentTest test = extent.createTest("Initial Demo");

       WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        test.info("Chrome browser launched");

        driver.get("https://rahulshettyacademy.com/");
        test.pass("Navigated to Rahul Shetty Academy website");
        
        System.out.println("git demo 1");

        System.out.println("git demo 10");

        System.out.println("git demo 12");
        String title = driver.getTitle();
        test.info("Page title is: " + title);

        driver.quit();
        test.pass("Browser closed successfully");
    }
	
	@AfterClass
	public void tearDown()
	{
		extent.flush();
	}
}
