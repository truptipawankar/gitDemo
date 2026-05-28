package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.com/");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Actions a= new Actions(driver);
		WebElement move = driver.findElement(By.cssSelector("div[id='nav-link-accountList']"));
		
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();
		//move to specific element
		a.moveToElement(move).contextClick().build().perform();
		
		System.out.println("Hello trupti");
		System.out.println("heyyyyy");
		System.out.println("ohhh off  jejd");
		
		

	}

}
