package snippet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stuSystem.setProperty("Webdriver.chrome.driver",
		// "C:\\Users\\Admin\\Downloads\\chromedriver-win64
		// (1)\\chromedriver-win64\\chromedriver.exe");
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		String name = "Rahul";
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/locatorspractice/");
//		css selector syntaxs

		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000);

		System.out.println(driver.findElement(By.tagName("p")).getText());
		// Assert.assertEquals(driver.findElements(By.tagName("p")),"You are
		// successfully logged in.");
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		// Assert.assertEquals(driver.findElements(By.cssSelector("div[class='login-container']
		// h2")).get,"Hello" +name+",");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),
				"Hellod " + name + ",");
		// driver.findElement(By.xpath("//*[text()='Log Out']")).click();)
		// driver.close();

		driver.findElement(By.xpath("//*[text()='Log Out']")).click();

		driver.close();

	}

}
