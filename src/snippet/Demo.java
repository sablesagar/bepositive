package snippet;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {

		// Set ChromeDriver path
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		// Launch Chrome browser
		WebDriver driver = new ChromeDriver();

		// Optional: open a website
		driver.get("https://npav.net/");
		System.out.println(driver.getCurrentUrl());

		System.out.println(driver.getTitle());

		// Close the browser
		driver.quit();
	}
}
