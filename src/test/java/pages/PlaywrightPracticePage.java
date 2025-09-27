package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PlaywrightPracticePage extends BasePage
{
	private final Locator homeLink;
	public PlaywrightPracticePage(Page page) 
	{
		super(page);
		homeLink = page.locator("(//a[text()='Home'])[1]");
	}
	public void clickOnHomeLink() 
	{
	    homeLink.click();
	}



}
