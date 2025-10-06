package test.java;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class login {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
		public void setup() {
			WebDriverManager.chromedriver().setup();
			driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to("https://www.saucedemo.com/");
			//Implicit wait
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
			wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		}
		//Create Driver Instance
		
		@Test
		public void logintoSauceDemo(){
		//Enter Username and password
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 }
		
		
		
	

}
