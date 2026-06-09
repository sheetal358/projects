package amazon;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon1 {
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

        // Filter by "HP" brand
        List<WebElement> brands = driver.findElements(By.xpath("//div[@id='brandsRefinements']//li"));
        for (WebElement brand : brands) {
            WebElement brandNameElement = brand.findElement(By.xpath(".//span[contains(@class,'a-size-base')]"));
            String brandName = brandNameElement.getText();
            if (brandName.equalsIgnoreCase("hp")) {
                brandNameElement.click();
                break;
            }
        }

        // Wait until the filter is applied
        WebElement filterApplied = driver.findElement(By.xpath("//li[@aria-label='HP']//input[@type='checkbox']"));
        wait.until(ExpectedConditions.attributeToBe(filterApplied, "checked", "true"));

        // Fetch and print the names and prices of the first 5 laptops
        List<WebElement> laptops = driver.findElements(By.xpath("//div[@data-component-type='s-search-result']"));
        int count = 0;
        for (WebElement laptop : laptops) {
            // Extracting laptop name
            WebElement nameElement = laptop.findElement(By.xpath(".//span[@class='a-size-medium a-color-base a-text-normal']"));
            String laptopName = nameElement.getText();

            // Extracting laptop price
            WebElement priceElement = laptop.findElement(By.xpath(".//span[@class='a-price-whole']"));
            String laptopPrice = priceElement != null ? priceElement.getText() : "Price not available";

            System.out.println("Laptop: " + laptopName + " | Price: ₹" + laptopPrice);

            count++;
            if (count == 5) {
                break;
            }
        }

        // Close the browser
        driver.quit();
    }
}
