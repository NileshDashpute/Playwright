package testBase;

import java.io.File;
import java.io.FileReader;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Base 
{
	public Playwright playwright;
	public Browser browser;
	static public Page page;
	public BrowserContext context;
	public Properties properties;
	public FileReader file;
	public Logger logger;

	public String getProperty(String key) 
	{
		try 
		{
			file = new FileReader(".//src//test//resources//config.properties");
			properties = new Properties();
			properties.load(file);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return properties.getProperty(key);
	}
	@BeforeClass
	@Parameters({"browser"})
	public void setUp(@Optional("chrome") String br) 
	{
		// Loading log4j
		logger = LogManager.getLogger(this.getClass());

		playwright = Playwright.create();

		if (br.equalsIgnoreCase("chrome")) 
		{
			browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
					.setHeadless(false)
					.setArgs(java.util.Arrays.asList("--start-maximized"))
					);
			context = browser.newContext(
					new Browser.NewContextOptions().setViewportSize(null));
		} 
		else if (br.equalsIgnoreCase("edge")) 
		{
			browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
					.setChannel("msedge")
					.setHeadless(false)
					.setArgs(java.util.Arrays.asList("--start-maximized"))
					);
			context = browser.newContext(
					new Browser.NewContextOptions().setViewportSize(null));
		} 
		else if (br.equalsIgnoreCase("firefox")) 
		{
			browser = playwright.firefox().launch(
					new BrowserType.LaunchOptions()
					.setHeadless(false)
					);
			context = browser.newContext(
					new Browser.NewContextOptions().setViewportSize(1920, 1080));
		}
		page = context.newPage();
		page.navigate(getProperty("Url"));
	}

	@AfterClass
	public void tearDown() 
	{
		if (browser != null) 
		{
			browser.close();
		}
		if (playwright != null) 
		{
			playwright.close();
		}
	}

	// Capture screenshot
	public String captureScreen(String tname) 
	{
		try {
			// Create timestamp
			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

			// Create the screenshots directory if it doesn't exist
			String dirPath = System.getProperty("user.dir") + File.separator + "screenshots";
			File dir = new File(dirPath);
			if (!dir.exists()) 
			{
				dir.mkdirs();
			}

			// Define full file path
			String destFilePath = dirPath + File.separator + tname + "_" + timeStamp + ".png";

			// Capture screenshot
			page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(destFilePath)));
			//page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(destFilePath)).setFullPage(true));

			return destFilePath;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return null;
		}
	}
}
