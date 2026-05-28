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
import org.testng.asserts.IAssert;

public class Stream2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	WebDriver driver= new ChromeDriver();
	System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
    driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
    driver.findElement(By.xpath("//tr/th[1]")).click();
    List<WebElement> elementList=driver.findElements(By.xpath("//tr/td[1]"));
    System.out.println(elementList);
    
    List<String> originalList = elementList.stream().map(s->s.getText()).collect(Collectors.toList());
    System.out.println(originalList);
    List<String>sortedList= originalList.stream().sorted().collect(Collectors.toList());
    System.out.println(sortedList);
    
   Assert.assertTrue(originalList.equals(sortedList));
   
   
   List<WebElement> price;
   do {
	   List<WebElement> rows= driver.findElements(By.xpath("//tr/td[1]"));
	   price= rows.stream().filter(s->s.getText().contains("Strawberry")).map(s->priceveggies(s)).collect(Collectors.toList());
	price.forEach(a->System.out.println(a));   
   
	}

   
   
 public static String priceveggies()
   {
	String pricevalue =s.findElement(By.xpath("(//td[normalize-space()='23'])[1]")).getText();
	  
   
	return pricevalue;
	   
   }
}
