package Selenium_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class3_DoubleClick {

	public static WebDriver driver;

	@Test
	public void ini2() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoqa.com/buttons");
		WebElement doubleclickbutton = driver.findElement(By.xpath("//button[contains(@id,'doubleClickBtn')]"));
		Actions act = new Actions(driver);
		act.doubleClick(doubleclickbutton).click().perform();
		Thread.sleep(2000);
		System.out.println("Double click is working");
		driver.close();
		

	}
}
