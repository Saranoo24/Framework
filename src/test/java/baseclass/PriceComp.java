package baseclass;


import java.io.IOException;

import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.pages.AmazonHomePage;
import org.pages.FacebookHomePage;
import org.pages.FlipkartHomePage;


public class PriceComp extends BaseMethods {
	
	static String filePath = "C:\\Users\\HP\\eclipse-workspace\\trial\\src\\test\\resources\\ExcelFiles\\Data.xlsx";
	
	static BaseMethods basemethods;
	static int amazonPrice;
	static int flipkartPrice;
	
	@BeforeClass
	public static void initSetUp() {
		basemethods  = new BaseMethods();
		BaseMethods.browserLaunch("chrome");
		}
	
	@Before
	public void launchAmazon() {
		basemethods.launchUrl("flipkart");
	}

	
	@Test  @Ignore
	public void testCase1() {
		
		basemethods.clickButton(basemethods.findWebElementBy("className","a-button-text"));
	
		
		AmazonHomePage amazonHomePage = new AmazonHomePage(driver);
		WebElement serachBar = amazonHomePage.getSearchBar();
		WebElement SearchButtonSubmit = amazonHomePage.getSearchButtonSubmit();
		
		
		basemethods.passValue(serachBar,basemethods.excelRead(filePath, "Amazon", 1, 0));
		basemethods.clickButton(SearchButtonSubmit);
//		basemethods.clickButton(basemethods.findWebElementBy( "linkText", "Apple iPhone 15 (128 GB) - Black"));
//		String price1 = basemethods.getText(basemethods.findWebElementBy("className", "a-price-whole"));
//		System.out.println(price1);
//		amazonPrice = Integer.parseInt(price1.replaceAll("[^0-9]", ""));
//		System.out.println(amazonPrice);
	}
	
	@Test
	public void testCase2() {
//		basemethods.launchUrl("https://www.flipkart.com/");
		FlipkartHomePage flipkartHomePage = new FlipkartHomePage(driver);
		WebElement serachBar = flipkartHomePage.getSearchBar();
		WebElement SearchButtonSubmit = flipkartHomePage.getSearchButtonSubmit();
		basemethods.passValue(serachBar,basemethods.excelRead(filePath, "Amazon", 1, 0));
		basemethods.clickButton(SearchButtonSubmit);
//		basemethods.clickButton(basemethods.findWebElementBy( "linkText", "Apple iPhone 15 (Blue, 128 GB)"));
//		String price2 = basemethods.getText(basemethods.findWebElementBy("className", "hZ3P6w"));
//		System.out.println(price2);
//		flipkartPrice = Integer.parseInt(price2.replaceAll("[^0-9]", ""));
//		System.out.println(flipkartPrice);
	}
	
	@Test @Ignore
	public void testCase3() {
	 String result = basemethods.comparePrices(amazonPrice,flipkartPrice);
	 System.out.println("Comparing prices:");
     System.out.println("Amazon: " + amazonPrice);
     System.out.println("Flipkart: " + flipkartPrice);
	 System.out.println(result);
 }
	
	@After @Ignore
	public void screenshot() {
		try {
			basemethods.takeScreenshotOfWindow();
		}catch(IOException e) {
			e.printStackTrace();
		}
		}


}
