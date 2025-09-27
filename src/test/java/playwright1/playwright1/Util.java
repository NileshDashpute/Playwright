package playwright1.playwright1;

import com.microsoft.playwright.Page;

public class Util {
	
	
	public static void clickUse(String locator, Page page){
		 page.click(locator);
		 System.out.println("Click on element "+locator);
	}

}