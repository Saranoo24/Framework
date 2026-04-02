package baseclass;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseMethods {

    public static WebDriver driver;
    public static WebDriverWait wait;


    public static void browserLaunch(String browser) {

        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if(browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        else if(browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else {
            throw new InvalidArgumentException("Browser value is given as " + browser + "which is not supported");
    }
    }
  


  public void launchUrl(String application) {
  	if(application.equalsIgnoreCase("facebook")) {
        driver.get("https://www.facebook.com/");
   }else if(application.equalsIgnoreCase("amazon")) {
	   driver.get("https://www.amazon.in/");
   }
   else if(application.equalsIgnoreCase("flipkart")) {
	   driver.get("https://www.flipkart.com/");
   }
  }
    
//    public void launchUrl(String url) {
//        driver.get(url);
//    }

    public String getText(WebElement element) {
    	return element.getText();
    	}

    public String comparePrices(int price1, int price2) {

        if (price1 < price2) {
            return "Amazon is cheaper: " + price1;
        } else if (price2 < price1) {
            return "Flipkart is cheaper: " + price2;
        } else {
            return "Both sites have the same price";
        }
    }




	public WebElement findWebElementBy(String byLocator, String locatorValue) {
    	WebElement ele = null;
    	if(byLocator.equalsIgnoreCase("id")) {
    		ele = driver.findElement(By.id(locatorValue));
    	}else if(byLocator.equalsIgnoreCase("xpath")){
    		ele = driver.findElement(By.xpath(locatorValue));
    	}else if (byLocator.equalsIgnoreCase("partialLinkText")) {
            return driver.findElement(By.partialLinkText(locatorValue));
    	}else if (byLocator.equalsIgnoreCase("linkText")) {
            return driver.findElement(By.partialLinkText(locatorValue));
    	}else if(byLocator.equalsIgnoreCase("cssSelector")){
    		ele = driver.findElement(By.cssSelector(locatorValue));
    	}else if(byLocator.equalsIgnoreCase("className")){
    		ele = driver.findElement(By.className(locatorValue));
    	}
    
    	return ele;
    	
    }
    
    public void takeScreenshotOfWindow() throws IOException {
    	TakesScreenshot ts = (TakesScreenshot) driver;
    	File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
    	File file = new File("C:\\Users\\HP\\eclipse-workspace\\test\\target\\screenshot.png");
    	FileUtils.copyFile(screenshotAs, file);
    }
    
//    baseMethods.dropDown(baseMethods.findWebElementBy("id", "day"),"23");
    
    public void dropDown(WebElement ele, String text) {
	    Select select = new Select(ele);
	    select.selectByVisibleText(text);
	}
    
    
    public void passValue(WebElement ele, Object obj) {
        ele.sendKeys(String.valueOf(obj));
    }
    
    public void clickButton(WebElement ele) {
    	ele.click();
     {
    	 
    	 	
     }
	 }
    
    public String excelRead(String filePath, String sheetName, int rowNum, int cellNum) {
    	String data = null;
    	Workbook workbook = null;
    	File file = new File(filePath);
    	try {
    		FileInputStream inputStream = new FileInputStream(file);
    		workbook = new XSSFWorkbook(inputStream);
    }		catch(IOException e){
    		e.printStackTrace();
    	
    }
    	
    	 Sheet sheet = workbook.getSheet(sheetName);
         Row row = sheet.getRow(rowNum);
    	 Cell cell = row.getCell(cellNum);
    	 
    	 CellType cellType = cell.getCellType();
    	 
    	if(cellType == CellType.STRING) {
    		String stringCellValue = cell.getStringCellValue();
    		data = stringCellValue;
    	}else if(cellType == CellType.NUMERIC) {
    		if(DateUtil.isCellDateFormatted(cell)) {
    			
    			Date dateCellValue = cell.getDateCellValue();
    			
    			SimpleDateFormat dateFormat = new SimpleDateFormat("dd-mm-yy");
    			String date = dateFormat.format(dateCellValue);
    			data = date;
    		}else {
    			
    			double numericCellValue = cell.getNumericCellValue();
    			long l = (long) numericCellValue;
    			if(l == numericCellValue) {
    				String d = Long.toString(l);
    				data = d;
    				
    			}else {
    				String doub = Double.toString(numericCellValue);
    				data = doub;
    				
    			}
    		}
    	
    	      }else if(cellType == CellType.BOOLEAN) {
    	    	 boolean booleanCellValue = cell.getBooleanCellValue();
    		     String b = Boolean.toString(booleanCellValue);
   		         data = b;
    	      }
		return data;

    	
    	
    }
}
