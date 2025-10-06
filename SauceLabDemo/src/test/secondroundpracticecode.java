package test;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.File;
public class secondroundpracticecode {
public static void main(String args[]) throws FileNotFoundException {
	
	//Initialize browser
	
	WebDriverManager.chromedriver().setup();
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("//url");
	
	//implicit wait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	//Explicit wait
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	
	
	//Read data from excel
	
	String filepath ="filepath.xlsx";
	//Create file instance
	FileInputStream fis = new FileInputStream(new File(filepath));
	//Workbook workbook = new XSSFWorkbook();
	
}
}
