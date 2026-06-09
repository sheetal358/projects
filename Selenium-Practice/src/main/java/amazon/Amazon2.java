package amazon;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon2 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);

        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");

        // Search for "laptop"
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.sendKeys("laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();

        
        // Fetch and print the names and prices of the first 5 laptops
        List<WebElement> laptops = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));

        for (WebElement laptop : laptops) {
            // Extracting laptop name
            WebElement nameElement = laptop.findElement(By.xpath(".//span[@class='a-size-medium a-color-base a-text-normal']"));
            String laptopName = nameElement.getText();

            if(laptopName.contains("Acer Aspire Lite 12th Gen Intel Core i7-1255U Premium Metal Laptop")) {
            	//data-csa-c-action-name="addToCart"
            	driver.findElement(By.xpath(".//div[@data-csa-c-action-name='addToCart']")).click();
            }
        }

        // Use JavaScript to ensure the cart icon is visible and clickable
        WebElement cartIcon = driver.findElement(By.xpath("//span[contains(@class,'nav-cart-icon')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartIcon);
        cartIcon.click();

        
      // wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-cart-count-container")));
        //driver.findElement(By.id("nav-cart-count-container")).click();



        WebElement scHeader = driver.findElement(By.xpath("//div[@class='sc-cart-header']/div/h2"));
        wait.until(ExpectedConditions.visibilityOf(scHeader));
        String scCart = driver.findElement(By.className("a-truncate-cut")).getText();
        if(scCart.contains("Acer Aspire Lite 12th Gen Intel Core i7-1255U Premium Metal Laptop")) {
        	System.out.println("laptop is added to cart");
        }

        // Close the browser
        driver.quit();

	}

}
