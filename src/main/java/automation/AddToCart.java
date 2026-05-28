package automation;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.jar.Attributes.Name;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
       
		//implicit wait
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		String[] itemNeeded = {"Brocolli","Tomato","Brinjal","Beetroot"};
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(5000);
		
		addItems(driver, itemNeeded);
		 driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		 driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		 
		 //explicit wait
		 WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		 w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='promoCode']")));
		 
		 
		 driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");	
		 driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		 
		 w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class='promoInfo']")));
		 
		 System.out.println(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());
		 driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();
		
		
	}
	
	
		public static void addItems(WebDriver driver, String[] itemNeeded) {
			int j=0;
		
		List<WebElement> products=driver.findElements(By.xpath("//h4[@class='product-name']"));
		 
		 for(int i=0; i<products.size(); i++) {
			 
			 String[] productName = products.get(i).getText().split("-");
			 String formattedName = productName[0].trim();
			 System.out.println(formattedName);
			 
			 //format it to get actual vegetable
			 //convert array into arraylist for easy search
			 //check whether name you extracted is present in arraylist or not
			 
		List itemNeededList = Arrays.asList(itemNeeded);
			 
			 if(itemNeededList.contains(formattedName))
					 {
				       j++;
				 
				      driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
				     
				      if(j==4) {
				    	  break;
				      }
				      
					 }
			 
			 
			 System.out.println("trupto");
			 System.out.println("hiushfdhgjkmvsfiu");
			 System.out.println("oiuyteyrtu");
		 }
		
		
		
		
		}


}
