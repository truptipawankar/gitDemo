package automation;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLink {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
	    driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//		String url= driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
//				
//		HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
//		conn.setRequestMethod("HEAD");
//		conn.connect();
//		
//		int respectCode =conn.getResponseCode();
//		System.out.println(respectCode);
		
		List<WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();
		
		for(WebElement link : links) {
			String url= driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");
			
			HttpURLConnection conn = (HttpURLConnection)new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			
			int respectCode =conn.getResponseCode();
			System.out.println(respectCode);
			
			a.assertTrue(respectCode<400 ,"The link with text " +link.getText()+ " is broken code with " +respectCode);
			
			
				
			}
			a.assertAll();
			
		}
		
	

}
