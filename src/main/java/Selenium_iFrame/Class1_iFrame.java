package Selenium_iFrame;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1_iFrame {
	
	public static WebDriver driver;
	@Test
	public void intiali1() throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Frames.html");
	driver.findElement(By.xpath("//a[normalize-space()='Single Iframe']"));
	
	driver.switchTo().frame("singleframe");
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("QA Engineer");
	Thread.sleep(2000);
	driver.switchTo().defaultContent();
	System.out.println("Switch back to the main page");
	
	driver.close();
	
	}

}
