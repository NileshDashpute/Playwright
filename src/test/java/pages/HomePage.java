package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage extends BasePage
{
	String tilte = "Automation Testing Practice";
	private final Locator homeLink;
	public HomePage(Page page) 
	{
		super(page);
		homeLink = page.locator("(//a[text()='Home'])[1]");
	}
	public void clickOnHomeLink() 
	{
	    homeLink.click();
	}
	



}
