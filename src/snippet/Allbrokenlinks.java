package snippet;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class Allbrokenlinks {

	public static void main(String[] args) throws IOException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		//driver.get("https://npavrc.os2.in/");

		// Get all footer links
		 List<WebElement> links = driver.findElements(By.cssSelector("li.gf-li a"));

		//List<WebElement> links = driver.findElements(By.cssSelector("footer ul.import-link li a"));

		SoftAssert softAssert = new SoftAssert();

		for (WebElement link : links) {

			String url = link.getAttribute("href");

			// Skip empty or null links
			// if (url == null || url.isEmpty()) {
			// continue;
			// }

			// ✅ Skip mailto, tel, javascript etc.

			if (!url.startsWith("http")) {
				System.out.println("Skipping non-http link: " + url);
				continue;
			}

			HttpURLConnection conn = (HttpURLConnection) URI.create(url).toURL().openConnection();

			conn.setRequestMethod("HEAD");
			conn.connect();

			int responseCode = conn.getResponseCode();
			System.out.println(responseCode + " --> " + url);

			softAssert.assertTrue(responseCode < 400,
					"Broken link: " + link.getText() + " | Status Code: " + responseCode);
		}

		softAssert.assertAll();
		driver.quit();
	}
}
