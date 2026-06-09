package amazon;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon {

	public static void main(String[] args) {
		WebDriver driver = null;
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/deals");
		
		//get me a list of products from 1st row
		List<WebElement> products = driver.findElements(By.xpath("//div[contains(@class,'style_badgeLabel')]")).subList(0, 4);

		//retrieve discount price of all products
		int highestDiscount = 0;
		String productName = "";
		for(int i=0;i<products.size();i++) {
			String discount = products.get(i).getText(); //35% off			
			String dis = discount.split(" ")[0].replace("%", ""); //35
			int value = Integer.parseInt(dis);
			
			//check highest discount
			if(value > highestDiscount) {
				highestDiscount = value;
				productName = driver.findElement(By.xpath("//div[contains(@class,'style_badgeLabel')]/ancestor::div[2]/following-sibling::p")).getText();
			}
		}
		
		//retrieve the price and product name
		System.out.println("high discount"+highestDiscount);
		System.out.println("product is "+productName);
		
		
	}

}
