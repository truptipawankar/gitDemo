package automation;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/kunal/kunal/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		// implicit wait
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		Thread.sleep(2000);
		
		// Register a new user
		registerUser(driver, "John", "Doe", "john.doe@example.com", "9876543210", "New York");
		
		driver.quit();
	}
	
	public static void registerUser(WebDriver driver, String firstName, String lastName, String email, String phone, String city) throws InterruptedException {
		
		// explicit wait
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		// Fill First Name
		WebElement firstNameField = w.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
		firstNameField.clear();
		firstNameField.sendKeys(firstName);
		System.out.println("Entered First Name: " + firstName);
		
		// Fill Last Name
		WebElement lastNameField = driver.findElement(By.name("lastName"));
		lastNameField.clear();
		lastNameField.sendKeys(lastName);
		System.out.println("Entered Last Name: " + lastName);
		
		// Fill Email
		WebElement emailField = driver.findElement(By.name("email"));
		emailField.clear();
		emailField.sendKeys(email);
		System.out.println("Entered Email: " + email);
		
		// Fill Phone Number
		WebElement phoneField = driver.findElement(By.name("phone"));
		phoneField.clear();
		phoneField.sendKeys(phone);
		System.out.println("Entered Phone: " + phone);
		
		// Select Gender
		List<WebElement> genderOptions = driver.findElements(By.name("gender"));
		genderOptions.get(0).click();  // Select Male
		System.out.println("Selected Gender: Male");
		
		// Select Country from Dropdown
		WebElement countryDropdown = driver.findElement(By.id("countries"));
		Select select = new Select(countryDropdown);
		select.selectByValue("IN");  // India
		System.out.println("Selected Country: India");
		
		// Fill City
		WebElement cityField = driver.findElement(By.name("city"));
		cityField.clear();
		cityField.sendKeys(city);
		System.out.println("Entered City: " + city);
		
		// Agree to terms and conditions
		WebElement termsCheckbox = driver.findElement(By.id("acceptTerms"));
		if (!termsCheckbox.isSelected()) {
			termsCheckbox.click();
		}
		System.out.println("Accepted Terms and Conditions");
		
		Thread.sleep(1000);
		
		// Submit the form
		WebElement submitButton = driver.findElement(By.xpath("//button[@type='submit']"));
		submitButton.click();
		System.out.println("Form Submitted Successfully");
		
		// Wait for success message
		w.until(ExpectedConditions.visibilityOfElementLocated(By.className("alert-success")));
		String successMessage = driver.findElement(By.className("alert-success")).getText();
		System.out.println("Success Message: " + successMessage);
		
	}

}
