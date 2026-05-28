package automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel1project {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//invoke chrome driver
		//webdriver.chrome.driver:- value of path
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Trupti");
		driver.findElement(By.name("inputPassword")).sendKeys("India@5432");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("trupti");
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("trup[ti@gmail.com");
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("Trupti@gmail.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("8876543221");
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		driver.findElement(By.xpath("//button[@class='go-to-login-btn']")).click();
		
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Trupti");
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div/span[1]/input")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
		
		//driver.close();
		
		
		
		
		
		
		
		
		
		
		
		
//		System.out.println(driver.getTitle());
//	    System.out.println(driver.getCurrentUrl());
	
		//driver.quit();

	}

}
