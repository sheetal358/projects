package com.practice.utility;

import java.io.File;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ITestListeners implements ITestListener{

	String reportPath = System.getProperty("user.dir") + "/reports/SeleniumReport.html";
	
	// Initialize ExtentHtmlReporter
    ExtentSparkReporter htmlReporter;
    ExtentReports extent;
    ExtentTest test;
    
    public void configureReport() {
    	htmlReporter = new ExtentSparkReporter(reportPath);
    	htmlReporter.config().setReportName("this is my first report");
        htmlReporter.config().setDocumentTitle("Test Report");
        
        extent= new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Tester", "Your Name");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Browser", "Chrome");
    }
    
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("name of the tc successfully executed : "+result.getName());
		 test = extent.createTest(result.getName());
		 test.log(Status.PASS, MarkupHelper.createLabel("Name of the successful tc is "+result.getName(), ExtentColor.GREEN));
		
	}

	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("name of the tc failed executed : "+result.getName());
		 test = extent.createTest(result.getName());
		 test.log(Status.FAIL, MarkupHelper.createLabel("Name of the failed tc is "+result.getName(), ExtentColor.RED));
		 
		 String screenshotPath = System.getProperty("user.dir")+"\\Screenshot\\"+result.getName()+".png";
		 
		 File file = new File(screenshotPath);
		 if(file.exists()) {
			 try {
				test.fail("captured ss is below "+test.addScreenCaptureFromPath(screenshotPath));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 }
		
	}

	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("name of the tc skipped executed : "+result.getName());
		 test = extent.createTest(result.getName());
		 test.log(Status.SKIP, MarkupHelper.createLabel("Name of the skipped tc is "+result.getName(), ExtentColor.YELLOW));
		
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		onTestFailure(result);
		
	}

	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

}
