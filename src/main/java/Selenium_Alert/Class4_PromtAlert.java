package Selenium_Alert;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class4_PromtAlert {
	public static WebDriver driver;

	@Test
	public void intia1() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Alerts.html");

		driver.findElement(By.xpath("//a[normalize-space()='Alert with Textbox']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[normalize-space()='click the button to demonstrate the prompt box']"))
				.click();
		Thread.sleep(2000);
        //Promt ALert
		Alert a1 = driver.switchTo().alert();
		a1.sendKeys(" ");
		Thread.sleep(2000);
		a1.sendKeys("Quality Engineer");
		Thread.sleep(2000);
		a1.accept();
		System.out.println("Message accepted successfully");

		driver.close();

	}
}
