package Selenium_Dropdown;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1_SimpleDropdown {

	public static WebDriver driver;

	@Test
	public void intiali1() throws InterruptedException, IOException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get("https://demoqa.com/automation-practice-form");

		driver.findElement(By.xpath("//form[@id='userForm']"));
		System.out.println("form Page");

		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		 driver.findElement(By.xpath("//div[@id='state']"));
		 
		 driver.findElement(By.xpath("//div[@id='state']//div[contains(@class,'css-1hwfws3')]")).click();
		 
		 
		
		 
		//div[@id='stateCity-wrapper']//div[3]
		 
		//div[@id='state']//div[contains(@class,'css-1hwfws3')]
		System.out.println("state dropdwon");
		
		driver.findElement(By.xpath("//div[@class='css-26l3qy-menu']"));
		
		

	
		//WebElement statedropdown = driver.findElement(By.xpath("//div[@class='css-26l3qy-menu']"));

		// div[@class=' css-26l3qy-menu'];

		//statedropdown.click();

		// driver.findElement(By.xpath("//div[@class='css-26l3qy-menu']"));
		// statedropdown.sendKeys("NCR");

		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class=' css-11unzgr']")));

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase("NCR")) {
				option.click();
				break;
			}
		}

	}

}
