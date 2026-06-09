package com.instagram.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.instagram.DemoLogger.DemoLog;
import com.instagram.utils.ReadConfigureProperty;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Browser {
    public static WebDriver driver;
    public static Actions action;
    public static WebDriverWait wait;

    public static ExtentHtmlReporter HtmlReport = new ExtentHtmlReporter("./reports/ExtentReport.html");
    public static ExtentReports report = new ExtentReports();
    public static ExtentTest log;

    static {
        report.attachReporter(HtmlReport);
    }

    public static WebDriver setDriver() {
        log = report.createTest("Browser Initialization");

        try {
            DemoLog.LogMsg(2);
            log.log(Status.INFO, "Starting browser setup");

            String browserChoice = ReadConfigureProperty.fileProperties("browser").toLowerCase();
            System.out.println("Browser chosen: " + browserChoice);

            switch (browserChoice) {
                case "chrome":
                    driver = setChromeDriver();
                    break;
                case "firefox":
                    driver = setMozillaDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browserChoice);
            }

            action = new Actions(driver);
            DemoLog.LogMsg(1);
            log.log(Status.PASS, "Browser setup completed successfully");

        } catch (Exception e) {
            DemoLog.LogMsg(3);
            log.log(Status.FAIL, "Browser setup failed: " + e.getMessage());
            e.printStackTrace();
        }
        report.flush();
        return driver;
    }

    private static WebDriver setChromeDriver() {
        log = report.createTest("Chrome Browser Setup");
        try {
            DemoLog.LogMsg(2);
            log.log(Status.INFO, "Initializing ChromeDriver");

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            DemoLog.LogMsg(1);
            log.log(Status.PASS, "ChromeDriver initialized successfully");

        } catch (Exception e) {
            DemoLog.LogMsg(3);
            log.log(Status.FAIL, "ChromeDriver initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
        report.flush();
        return driver;
    }

    private static WebDriver setMozillaDriver() {
        log = report.createTest("Firefox Browser Setup");
        try {
            DemoLog.LogMsg(2);
            log.log(Status.INFO, "Initializing FirefoxDriver");

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            driver.manage().window().maximize();

            DemoLog.LogMsg(1);
            log.log(Status.PASS, "FirefoxDriver initialized successfully");

        } catch (Exception e) {
            DemoLog.LogMsg(3);
            log.log(Status.FAIL, "FirefoxDriver initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
        report.flush();
        return driver;
    }

    public static void getUrl(String url) {
        log = report.createTest("Open URL");

        try {
            DemoLog.LogMsg(2);
            log.log(Status.INFO, "Navigating to URL: " + url);

            driver.get(url);

            DemoLog.LogMsg(1);
            log.log(Status.PASS, "Navigated to URL successfully");

        } catch (Exception e) {
            DemoLog.LogMsg(3);
            log.log(Status.FAIL, "Failed to navigate to URL: " + e.getMessage());
            e.printStackTrace();
        }
        report.flush();
    }

    public static void closeBrowser() {
        log = report.createTest("Close Browser");

        try {
            DemoLog.LogMsg(2);
            log.log(Status.INFO, "Closing the browser");

            if (driver != null) {
                driver.quit();
                DemoLog.LogMsg(1);
                log.log(Status.PASS, "Browser closed successfully");
            }

        } catch (Exception e) {
            DemoLog.LogMsg(3);
            log.log(Status.FAIL, "Failed to close the browser: " + e.getMessage());
            e.printStackTrace();
        }
        report.flush();
    }
}
