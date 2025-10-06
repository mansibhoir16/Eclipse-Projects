package test;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;

public class PracticeCode {

	//Initiate Chrome driver
	public static void main() throws IOException {
	WebDriverManager.chromedriver().setup();
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	//Waits in Selenium===>>>>>>>>>>>>>>>>>>>>>>
	//Implicit wait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.saucedemo.com/");
	//Store title of url
	String Title  = driver.getTitle();
	
	//Explict wait
	WebDriverWait wait = new  WebDriverWait(driver,Duration.ofSeconds(5));
	WebElement elemnt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
	
	//Reading data from excel============>>>>>>>>>>>>>>>
	String filepath ="inputoutputexcel.xlsx";
	FileInputStream fis = new FileInputStream(new File(filepath));
	//Create workbook Instance
	Workbook workbook = new XSSFWorkbook(fis);
	Sheet sheet = workbook.getSheetAt(0);
	int rows  = sheet.getPhysicalNumberOfRows();
		for(int i =0; i<=rows; i++) {
			Row row = sheet.getRow(i);
			//Name
			String Name = row.getCell(0).getStringCellValue();
			
		}
		//Code for Window Handles =====>>>>>>>>>>>
		
		List <String> tabs = new ArrayList<>(driver.getWindowHandles());
		//switch to tab 1
		driver.switchTo().window(tabs.get(1));
		//switch to tab 0
		driver.switchTo().window(tabs.get(0));
		
		//Code to double click =======>>>>>>>>>>>
		
		Actions actions  = new Actions(driver);
		WebElement element = driver.findElement(By.xpath("//a[text()='MX Player']")) ;
		actions.doubleClick(element).build().perform();
		
		
		//Code to right click
		
		Actions actionsright = new Actions(driver);
		WebElement Element2 = driver.findElement(By.xpath("//i[@class='hm-icon nav-sprite']"));
		actionsright.contextClick(Element2).build().perform();
		
		//Code for javascript click
		JavascriptExecutor jsc = (JavascriptExecutor)driver;
		jsc.executeScript("arguments[0].click();",Element2);
		
		
		
		//Code for Mouse hover actions
		
		Actions actionsmouse = new Actions(driver);
		WebElement mousehov = driver.findElement(By.id("#nav-search-submit-button"));
		actionsmouse.moveToElement(mousehov).build().perform();
		
		//Print all the links on the webpage ==========>>>>>>>>>>>>>>
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		//Total no of links
		System.out.println("No of Links are: "+links.size());
		//Print the links
		for(WebElement link : links) {
			System.out.println(link.getDomAttribute("href"));
		}
		
		//What will you use if sendkeys is not working =======>>>>>>>>>>>>>>>>>>>>>>>>>>
		
		//Solution 1- Action class
		Actions actionsend =new Actions(driver);
		WebElement amazonsearch = driver.findElement(By.xpath("//input[@aria-label='Search Amazon.in']"));
		actionsend.moveToElement(amazonsearch).click().sendKeys("iphone15").build().perform();
		
		
		//Solution 2 - Use Javascript executor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='iphone15';", amazonsearch);
		
		
		//Code for Scrolling in Selenium
		WebElement ElementAC =driver.findElement(By.xpath("//span[text()='Air conditioners']"));
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView(true);", ElementAC);
		
		//scroll by pixel
		jse.executeScript("window.scrollBy(0,500);");
		
		//Code for handling alert ===========>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>  
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("Mansi");
		alert.accept();
		//cancel
		alert.dismiss();
		
		//Code for iframes =====>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		
		List<WebElement> frames = driver.findElements(By.tagName("frame"));
		//No of iframes
		int noOfFrames = frames.size();
		//Switch to iframe
		driver.switchTo().frame(1);
		
		
		//Code for dropdown
		
		//Method 1- using select class
		WebElement dropdown = driver.findElement(By.xpath("//span[text()='Air conditioners']"));
		Select select = new Select(dropdown);
		select.selectByIndex(0);
		select.selectByVisibleText("Godrej");
		
		//Method 2- by using click and get text
		
		WebElement dropdwn = driver.findElement(By.xpath("//span[text()='Air conditioners']"));
		dropdwn.click();
		
		List<WebElement> options = driver.findElements(By.xpath("//xpath//options"));
		for(WebElement option : options) {
			
			if(option.getText().contains("ABC")) {
				option.click();
			}
		}
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
