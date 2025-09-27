package playwright1.playwright1;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class First extends Util 
{
	@Test
	public void normalRun() 
	{
		try(Playwright playwright = Playwright.create())
		{

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(java.util.Arrays.asList("--start-maximized")));
			BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
			Page page = context.newPage();

			page.navigate("https://google.com/");

			page.click(ObjectRepository.gmail);
			clickUse(ObjectRepository.signIn, page);
		}
	}
}