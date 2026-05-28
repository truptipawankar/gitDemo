package automation;

import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Stream3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.id("search-field")).sendKeys("Wheat");
		List<WebElement> veggoe = driver.findElements(By.xpath("//tr/td[1]"));
		List<WebElement> filteredveggie = veggoe.stream().filter(veggies->veggies.getText().contains("Wheat")).collect(Collectors.toList());
       Assert.assertEquals(veggoe.size(), filteredveggie.size());
	
	}

}
