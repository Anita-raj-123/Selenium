package Selenium_Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class4_FileUpload {
	public static WebDriver driver;

	@Test
	public void intia1() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		
		driver.findElement(By.xpath("//input[@id='input-4']")).sendKeys("C:\\Users\\anshu\\OneDrive\\Desktop\\254152.txt");
		System.out.println("File Uploaded succesfully");
		
		driver.findElement(By.xpath("//button[@title='Clear selected files']")).click();
		
		System.out.println("File removed succesfully");
		
		driver.close();
	}
}
