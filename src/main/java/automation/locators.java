package automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        String name= "Trupti";
    
        
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
//		locators pass = new locators();
//		String getExactPassword=pass.getPassword(driver);
		//or
		
		String getExactPassword = getPassword(driver);
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(getExactPassword);
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(4000);
		System.out.println(driver.findElement(By.tagName("p")).getText());
		Assert.assertEquals((driver.findElement(By.tagName("p")).getText()),"You are successfully logged in.");
        Assert.assertEquals((driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText()), "Hello "+name+",");
        driver.findElement(By.xpath("//*[text()='Log Out']")).click();
        driver.close();
        
	}

	public static String getPassword(WebDriver driver) throws InterruptedException
	{	
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String getPasswordText =driver.findElement(By.cssSelector("form p")).getText();
		//Please use temporary password 'rahulshettyacademy' to Login.
		String[] concatePassword1 = getPasswordText.split("'");
		//0th index - Please use temporary password

		//1st index - rahulshettyacademy' to Login.
		String[] concatePassword2=concatePassword1[1].split("'");
		//0th index - rahulshettyacademy

		//1st index - to Login.
		String getExactPassword= concatePassword2[0];
		
		//or
		//concatePassword1[1].split("'")[0];
		
		return getExactPassword;
		
	}
}
