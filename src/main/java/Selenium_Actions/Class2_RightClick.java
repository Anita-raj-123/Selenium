package Selenium_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class2_RightClick {

	public static WebDriver driver;

	@Test
	public void ini2() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Register.html");
		// WebElement Switchto1 =
		// driver.findElement(By.xpath("contains[text(),'SwitchTo']"));
		WebElement Switchto2 = driver.findElement(By.linkText("SwitchTo"));
		

		Actions act = new Actions(driver);
		act.moveToElement(Switchto2).build().perform();
		Thread.sleep(3000);
		WebElement Switchto3 = driver.findElement(By.linkText("Alerts"));
		Switchto3.click();

		System.out.println("Right click for Alerts is working");

	}

}
