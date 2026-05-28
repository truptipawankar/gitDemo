package automation;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowhandlers {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.WINDOW);
		Set<String> handlers = driver.getWindowHandles();
		Iterator<String> it = handlers.iterator();
	    String parentWindow = it.next();
	    String childWindow = it.next();
	    driver.switchTo().window(childWindow);
	    driver.get("https://rahulshettyacademy.com/");
	    String CourseName = driver.findElement(By.xpath("//a[normalize-space()='Test Architect /Devops for QA - Package']")).getText();
	    driver.switchTo().window(parentWindow);
		WebElement  name = driver.findElement(By.cssSelector("[name='name']"));
		name.sendKeys(CourseName);
		File file = name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.png"));
		
		System.out.println(name.getRect().getDimension().getHeight());
		System.out.println(name.getRect().getDimension().getWidth());
	}

}
