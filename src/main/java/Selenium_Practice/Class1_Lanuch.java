package Selenium_Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1_Lanuch {
	
	public static  WebDriver driver;
	@Test
	public void Intialize() throws InterruptedException {
		
		/*   System.setup(key,Value);  - Traditionaly , selenium download the browser
		 * driver manually and set the path for use it 
		 */
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		Thread.sleep(2000);
		
		driver.navigate().to("https://demo.automationtesting.in/Register.html");
		
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		Thread.sleep(2000);
		driver.navigate().refresh();
		driver.close();
		
	}
	
}
