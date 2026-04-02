package baseclass;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.pages.FacebookHomePage;

public class Facebook extends BaseMethods{
static String filePath = "C:\\Users\\HP\\eclipse-workspace\\trial\\src\\test\\resources\\ExcelFiles\\Data.xlsx";
	
	static BaseMethods basemethods;
	
	@BeforeClass
	public static void initSetUp() {
		basemethods  = new BaseMethods();
		BaseMethods.browserLaunch("chrome");
		}
	
	@Before
	public void launchFB() {
		basemethods.launchUrl("facebook");
	}
	

	@Test
	public void testCase1() throws InterruptedException {
		FacebookHomePage facebookHomePage = new FacebookHomePage(driver);
		WebElement userName = facebookHomePage.getUserName();
		WebElement password = facebookHomePage.getPassword();
		
		Thread.sleep(2000);
		
		basemethods.passValue(userName,basemethods.excelRead(filePath, "Login Data", 1, 0));
		basemethods.passValue(password,basemethods.excelRead(filePath, "Login Data", 1, 1));
		
		
//		basemethods.clickButton(basemethods.findWebElementBy("id", "nav-search-submit-button"));
//		basemethods.clickButton(basemethods.findWebElementBy( "linkText", "Apple iPhone 15 (128 GB) - Black"));
		
		
	}
	

}
