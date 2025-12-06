package org.base;

	import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class BaseClass {

		//public static String empName() {
			
//		String name = "kaviya";
//		//System.out.println(name);
//		return name;
//		}
	//	
//		public static int empId() {
	//	
//			int id = 121331;
//			return id;
	//
//		}
	//	
//		public static void main(String[] args) {
//			String name = empName();
//			System.out.println(name);
//			
//			int id = empId();
//			System.out.println(id);
//		}
		
		public static WebDriver driver;
		public static WebDriver chromeBrowser() {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			return driver;
		}
		public static WebDriver browserLaunch(String bname) {
			if(bname.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			}
			else if(bname.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();		
			}
			else if(bname.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			}
			else {
				throw new WebDriverException();
			}
			return driver;
		}
		
			public static WebDriver LaunchBrowser(String bname) {
				switch(bname) {
				case "chrome":
					WebDriverManager.chromedriver().setup();
					driver = new ChromeDriver();
					break;
				case "edge":
					WebDriverManager.edgedriver().setup();
					driver = new EdgeDriver();	
					break;
				case "firefox":
					WebDriverManager.firefoxdriver().setup();
					driver = new FirefoxDriver();	
					break;
					
					default:
						throw new WebDriverException();
		}
			return driver;	
			}
			
		public static void urlLaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		}
		
		public static void implicitlyWait(int a) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(a));

		}
		public static void sendKeys(WebElement e, String a) {
			e.sendKeys(a);
		}
		
		
		public static void click(WebElement e) {
		e.click();
		}
		
		public static String getTitle() {
		String title = driver.getTitle();
		return title;

		}
		
		public static String getCurrentUrl() {
			String currentUrl = driver.getCurrentUrl();
			return currentUrl;
		}
		public static String getText(WebElement e) {
			String text = e.getText();
			return text;
		}
		public static String getAttribute(WebElement e) {
		String attribute = e.getAttribute("value");
		return attribute;
		}
		
		public static void moveToElement(WebElement tar) {
		Actions a = new Actions(driver);
		a.moveToElement(tar).perform();

		}
		
		public void dragandDrop(WebElement src, WebElement tar) {
		Actions a = new Actions(driver);
		a.dragAndDrop(src, tar);

		}
		
		public static void selectbyValue(WebElement e, String value) {
			Select s = new Select(e);
			s.selectByValue(value);

		}
		
		public static void deselectbyValue(WebElement e, String Text) {
			Select s = new Select(e);
			s.deselectByValue(Text);

		}
		
		private void refresh() {
		driver.navigate().refresh();

		}
		public static void quitBrowser() {
			driver.quit();
		}
			
		 private void excelReadData(String filename, String sheet, int rowNo, int cellNo) throws IOException {
			 File f = new File("C:\\Users\\91979\\eclipse-workspace\\MavenProject7PMNov25\\src\\test\\resources\\TestData\\"+filename+".xlsx");
					FileInputStream sf = new FileInputStream(f);
					Workbook w = new XSSFWorkbook(sf);
				Sheet s = w.getSheet(sheet);
				Row row = s.getRow(rowNo);
				Cell cell = row.getCell(cellNo);
				int type = cell.getCellType();
				String value = null;
				if(type==1) {
				value = cell.getStringCellValue();
				System.out.println(value);
				}
				
				else {
					if(DateUtil.isCellDateFormatted(cell)) {
						Date dateCellValue = cell.getDateCellValue();
						SimpleDateFormat d = new SimpleDateFormat("dd-MMM-YYYY");
						value = d.format(dateCellValue);
											}
					else {
						double numericCellValue = cell.getNumericCellValue();
						long num = (long) numericCellValue;
						value = String.valueOf(num);
							
					}
				}
				

		}
		}
		
		
		
		
		


