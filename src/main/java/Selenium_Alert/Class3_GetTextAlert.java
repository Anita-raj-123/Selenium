package Selenium_Alert;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class3_GetTextAlert {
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

		driver.findElement(By.xpath("//button[contains(text(),'click the button to display an')]")).click();

		//GetText
		Alert a1 = driver.switchTo().alert();
		System.out.println(a1.getText());
		String text = a1.getText();
		if (text.equals("I am an alert box!")) {
			System.out.println("Alert message is correct");
		} else {
			System.out.println("Not Matched");
		}
	}

}
