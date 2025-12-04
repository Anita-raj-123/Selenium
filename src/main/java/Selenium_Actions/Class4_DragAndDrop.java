package Selenium_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class4_DragAndDrop {

	
	public static WebDriver driver;

	@Test
	public void ini2() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/Static.html");
		
		//Drag
		driver.findElement(By.xpath("//div[@id='dragarea']"));
		WebElement drag = driver.findElement(By.xpath("//img[@id='angular']"));
		Actions act = new Actions(driver);
		act.doubleClick(drag).click().perform();
		
		
		//drop 
		driver.findElement(By.xpath("//div[@id='droparea']"));
		WebElement drop = driver.findElement(By.xpath("//div[@id='droparea']"));
		act.dragAndDrop(drag, drop).build().perform();
	
		
		Thread.sleep(3000);
		System.out.println("Drag And Drop is working");
		driver.close();
	}
}
