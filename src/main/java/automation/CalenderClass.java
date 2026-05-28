package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class CalenderClass {

	
 public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//	  String year="2027";
//	   String month="06";
//	    String date="29";
//	   String[] expecteddate= {month,date,year};
//	 
//		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
//		driver.findElement(By.xpath("//button[@class='react-date-picker__calendar-button react-date-picker__button']")).click();
//		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
//		driver.findElement(By.xpath("//span[@class='react-calendar__navigation__label__labelText react-calendar__navigation__label__labelText--from']")).click();
//		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
//		//driver.findElement(By.xpath("//abbr[text()='"+month+"']")).click();
//		driver.findElements(By.xpath("//button[@class='react-calendar__tile react-calendar__year-view__months__month']")).get(Integer.parseInt(month)-1).click();
//		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
//		Thread.sleep(5000);
//		List<WebElement> exactdate=driver.findElements(By.xpath("//div[@class='react-date-picker__inputGroup']"));
//		
//		for(int i=0;i<exactdate.size();i++) {
//			
//			System.out.println(exactdate.get(i).getAttribute("value"));
//			Assert.assertEquals(exactdate.get(i).getAttribute("value"),expecteddate[i]);
//		}
	 
	 String monthNumber = "6";

	 String date = "15";

	 String year = "2027";

	 String[] expectedList = {monthNumber,date,year};
	 System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
	 WebDriver driver = new ChromeDriver();

	 driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

	 driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();

	 driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();

	 driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();

	 driver.findElement(By.xpath("//button[text()='"+year+"']")).click();

	 driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(monthNumber)-1).click();


	 driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();


	 List<WebElement> actualList = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));


	 for(int i =0; i<actualList.size();i++)

	 {

	 System.out.println(actualList.get(i).getAttribute("value"));

	 Assert.assertEquals(actualList.get(i).getAttribute("value"), expectedList[i]);

	 }

	 driver.close();












	 }


	 
 

}
