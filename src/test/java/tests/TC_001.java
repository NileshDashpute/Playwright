package tests;

import org.testng.annotations.Test;

import pages.PlaywrightPracticePage;
import testBase.Base;

public class TC_001 extends Base
{
	@Test
	public void test1() throws InterruptedException 
	{
		PlaywrightPracticePage playwrightPracticePage = new PlaywrightPracticePage(page);
		playwrightPracticePage.clickOnHomeLink();
		Thread.sleep(1000);
	}
}
