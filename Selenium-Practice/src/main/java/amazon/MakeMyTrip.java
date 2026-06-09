package amazon;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MakeMyTrip {

    public static void main(String[] args) {
        WebDriver driver = null;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        try {
            driver.get("https://www.makemytrip.com/");
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, 10);

            // Close the pop-up modal
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='commonModal__close']")));
            driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();

            // Selecting "From" city
            WebElement from = driver.findElement(By.id("fromCity"));
            from.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='From']")));
            driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("bengaluru");

            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'searchedResult')]")));
            List<WebElement> fromResults = driver.findElements(By.xpath("//p[contains(@class,'searchedResult')]"));

            for (WebElement ele : fromResults) {
                String text = ele.findElement(By.tagName("span")).findElement(By.tagName("span")).getText();
                if (text.toLowerCase().contains("bengaluru")) {
                    ele.click();
                    break;
                }
            }

            // Selecting "To" city
            WebElement to = driver.findElement(By.id("toCity"));
            to.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='To']")));
            driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("mumbai");

            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//p[contains(@class,'searchedResult')]")));
            List<WebElement> toResults = driver.findElements(By.xpath("//p[contains(@class,'searchedResult')]"));

            for (WebElement ele : toResults) {
                String text = ele.findElement(By.tagName("span")).findElement(By.tagName("span")).getText();
                if (text.toLowerCase().contains("mumbai")) {
                    ele.click();
                    break;
                }
            }

            // Selecting the Departure Date
            driver.findElement(By.xpath("//span[contains(text(),'Departure')]")).click();

            while (true) {
                List<WebElement> months = driver.findElements(By.className("DayPicker-Month"));

                boolean monthFound = false;

                for (WebElement month : months) {
                    String monthName = month.findElement(By.tagName("div")).findElement(By.tagName("div")).getText();

                    if (monthName.toLowerCase().contains("october")) {
                        monthFound = true;

                        // Relative XPath for dates within the current month
                        List<WebElement> dates = month.findElements(By.xpath(".//div[@class='DayPicker-Body']//p"));

                        for (WebElement date : dates) {
                            if (date.getText().equals("17")) {
                                date.click();
                                return; // Exit the program after selecting the date
                            }
                        }
                    }
                }

                // If "October" not found in the current view, click "Next Month"
                if (!monthFound) {
                    driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
                }
            }
        } finally {
            // Ensure the browser closes even if an exception occurs
            driver.quit();
        }
    }
}
