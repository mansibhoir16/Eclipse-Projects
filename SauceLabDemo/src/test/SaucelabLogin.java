package test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SaucelabLogin {
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeClass
	public void setup() {
		
		//Create webdriver instance
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.navigate().to("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	@Test(priority =1)
	public void  logintoSauce(){
	//Enter Username and password
	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
	wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.findElement(By.xpath("//input[@id='login-button']")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 }
	@Test
	public void gettestdata() throws IOException {
		String filepath ="data.xlsx";
		FileInputStream fis = new FileInputStream(new File(filepath));
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheetAt(0);
		
		//get rows
		int rows =sheet.getPhysicalNumberOfRows();
		for(int i =0; i<=rows; i++) {
			Row row =sheet.getRow(i);
			
			String name = row.getCell(i).getStringCellValue();
			
		}
		workbook.close();
		fis.close();
	}
	
	
}
