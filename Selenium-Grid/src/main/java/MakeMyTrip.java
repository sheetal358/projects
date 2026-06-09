
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class MakeMyTrip {

    @Test
    public void test1() throws MalformedURLException, InterruptedException {
    	System.out.println("Test1 ");
    	DesiredCapabilities dc = new DesiredCapabilities();
    	dc.setBrowserName("MicrosoftEdge");
    	dc.setPlatform(Platform.WIN10);
    	
    	WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.5:4444/wd/hub"), dc);
    	driver.manage().window().maximize();
    	driver.get("https://www.google.com");
    	System.out.println(driver.getTitle());
    	Thread.sleep(5000);
    	driver.quit();
    }
    @Test
    public void test2() throws MalformedURLException, InterruptedException {
    	System.out.println("Test2 ");
    	DesiredCapabilities dc = new DesiredCapabilities();
    	dc.setBrowserName("MicrosoftEdge");
    	dc.setPlatform(Platform.WIN10);
    	
    	WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.5:4444/wd/hub"), dc);
    	driver.manage().window().maximize();
    	driver.get("https://www.google.com");
    	System.out.println(driver.getTitle());
    	Thread.sleep(5000);
    	driver.quit();
    }
    @Test
    public void test3() throws MalformedURLException, InterruptedException {
    	System.out.println("Test3 ");
    	DesiredCapabilities dc = new DesiredCapabilities();
    	dc.setBrowserName("MicrosoftEdge");
    	dc.setPlatform(Platform.WIN10);
    	
    	WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.5:4444/wd/hub"), dc);
    	driver.manage().window().maximize();
    	driver.get("https://www.google.com");
    	System.out.println(driver.getTitle());
    	Thread.sleep(5000);
    	driver.quit();
    }
}
