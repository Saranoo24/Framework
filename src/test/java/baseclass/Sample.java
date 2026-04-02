package baseclass;

import org.junit.BeforeClass;
import org.junit.Test;

public class Sample extends BaseMethods {
	
	static String filePath = "C:\\Users\\HP\\eclipse-workspace\\trial\\src\\test\\resources\\ExcelFiles\\Data.xlsx";
	
	static BaseMethods baseMethods;
	
	@BeforeClass
	public static void initSetUp() {
		baseMethods  = new BaseMethods();
		BaseMethods.browserLaunch("chrome");
		}
	
	
	@Test
	public void testCase() {
		baseMethods.launchUrl("facebook");
		baseMethods.passValue(baseMethods.findWebElementBy("id", "email"), baseMethods.excelRead(filePath, "Login Data", 1, 0));
		baseMethods.passValue(baseMethods.findWebElementBy("id", "pass"), baseMethods.excelRead(filePath, "Login Data", 1, 1));
//	    baseMethods.clickButton(baseMethods.findWebElementBy("linkText", "Forgotten password?"));
//		baseMethods.passValue(baseMethods.findWebElementBy("id", "identify_email"), baseMethods.excelRead(filePath, "Login Data", 1,1));
//	    baseMethods.clickButton(baseMethods.findWebElementBy("id", "did_submit"));
	    
	    baseMethods.clickButton(baseMethods.findWebElementBy("linkText", "Create new account"));
		baseMethods.passValue(baseMethods.findWebElementBy("xpath", "//input[@name='firstname']"), baseMethods.excelRead(filePath, "Login Data", 1, 0));
		baseMethods.passValue(baseMethods.findWebElementBy("xpath", "//input[@name='lastname']"), baseMethods.excelRead(filePath, "Login Data", 2, 0));
		baseMethods.passValue(baseMethods.findWebElementBy("xpath", "//input[@name='reg_email__']"), baseMethods.excelRead(filePath, "Login Data", 2, 1));
		baseMethods.passValue(baseMethods.findWebElementBy("xpath", "//input[@type='password']"), baseMethods.excelRead(filePath, "Login Data", 1, 2));
	}

	
	
	
	

	

}
