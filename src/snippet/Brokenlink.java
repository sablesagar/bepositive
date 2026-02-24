package snippet;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlink {

	public static void main(String[] args) throws IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
		
		
	

		HttpURLConnection conn = (HttpURLConnection) URI.create(url).toURL().openConnection();

		conn.setRequestMethod("HEAD");
		conn.connect();

		int resCode = conn.getResponseCode();
		System.out.println(resCode);

		driver.quit();
	}
}
