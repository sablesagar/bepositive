package snippet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class Addtochart1 {

    public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");

        // Wait for products to load
        Thread.sleep(2000);

        // Get all "Add to Cart" buttons
        List<WebElement> addButtons = driver.findElements(By.xpath("//div[@class='product-action']/button"));

        // Click first 3 buttons
        for (int i = 0; i < 3; i++) {
            addButtons.get(i).click();
            Thread.sleep(500); // small wait just to see the action
        }

        System.out.println("First 3 products added to cart!");

        //driver.quit();
    }
}
