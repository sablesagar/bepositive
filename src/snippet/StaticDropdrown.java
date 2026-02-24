package snippet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticDropdrown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

		Select dropdrown = new Select(staticDropdown);

		dropdrown.selectByIndex(3);
		System.out.println(dropdrown.getFirstSelectedOption().getText());
		dropdrown.selectByVisibleText("AED");
		System.out.println(dropdrown.getFirstSelectedOption().getText());
		dropdrown.selectByValue("INR");
		System.out.println(dropdrown.getFirstSelectedOption().getText());

	}

}
