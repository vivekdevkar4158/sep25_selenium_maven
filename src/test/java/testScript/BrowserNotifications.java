package testScript;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserNotifications {

	@Test
	public void loginTest() throws InterruptedException {
		System.out.println("STEP - Launch browser and navigate to the hirecorrecto");
		
		// Handling browser notifications
//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--disable-notifications");
		
		//Clicking allow on browser notification
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.default_content_setting_values.notifications", 1);
		options.setExperimentalOption("prefs", prefs);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://staging.app.hirecorrecto.com");
		driver.manage().window().maximize();

		Thread.sleep(3000);
		String title = driver.getTitle();
		System.out.println(title);
		System.out.println("STEP - Verify hirecorrecto application title");
		Assert.assertEquals(title, "HireCorrecto");

		System.out.println("STEP - Enter Email");
		driver.findElement(By.id("outlined-adornment-email")).sendKeys("sep25.technocredits@gmail.com");
		System.out.println("STEP - Enter password");
		driver.findElement(By.id("outlined-adornment-password")).sendKeys("Pass@123");
		System.out.println("STEP - Click login");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

		System.out.println("STEP - Verify Dashboard");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement dashboard = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));

		boolean displayflag = dashboard.isDisplayed();
		Assert.assertTrue(displayflag);

	}
}
