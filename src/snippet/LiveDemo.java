package snippet;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LiveDemo {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver",
            "C:\\Users\\Admin\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://fraudprotector.net/history-log");

        // Click on first column header (sorting)
        driver.findElement(By.xpath("//table//thead//tr//th[1]")).click();

        // Capture all 4th column values
        List<WebElement> elementsList = driver.findElements(
                By.xpath("//table//tbody//tr//td[4]"));

        // Convert WebElements → String list
        List<String> originalList = elementsList.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        // Create sorted list
        List<String> sortedList = originalList.stream()
                .sorted()
                .collect(Collectors.toList());

        // Validate sorting
        Assert.assertEquals(originalList, sortedList);

        // Find matching IP and print date (5th column)
        List<String> dates = elementsList.stream()
                .filter(e -> e.getText().contains("152.58.31.194"))
                .map(LiveDemo::getDate)
                .collect(Collectors.toList());

        dates.forEach(System.out::println);

        driver.quit();
    }

    // Get date from same row (5th column)
    private static String getDate(WebElement element) {
        WebElement dateValue = element.findElement(By.xpath("following-sibling::td[1]"));
        return dateValue.getText();
    }
}