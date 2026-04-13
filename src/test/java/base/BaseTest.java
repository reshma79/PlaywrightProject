package base;

//import com.epam.reportportal.service.ReportPortal;
import com.epam.reportportal.testng.ReportPortalTestNGListener;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

import java.nio.file.Paths;
//import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

//@Listeners({ReportPortalTestNGListener.class})
public class BaseTest{// 
	private static final Logger LOGGER = LogManager.getLogger(BaseTest.class);
	
	protected Playwright playwrite;
	protected Browser browser;
	protected BrowserContext context;
	protected Page page;
	
	@BeforeSuite
	public void setEnvironment() {
		LOGGER.info("I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
		playwrite = Playwright.create();
		browser = playwrite.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		context = browser.newContext();
		
		// Start tracing before creating / navigating a page.
		context.tracing().start(new Tracing.StartOptions()
		  .setScreenshots(true)
		  .setSnapshots(true)
		  .setSources(true));
		
		page = context.newPage();
//		ReportPortal.emitLog("DEBUG LOG CHECK", "INFO", new Date());
	}
	
	@AfterSuite
	public void tearDown() {

		LOGGER.info("I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
		
		// Stop tracing and export it into a zip archive.
		context.tracing().stop(new Tracing.StopOptions()
		  .setPath(Paths.get("trace.zip")));
		
		browser.close();
		playwrite.close();
	}

//	private static ThreadLocal<String> testName = new ThreadLocal<>();
//	
//	public static void setTestName(String name) {
//		testName.set(name);
//	}
//	
//	@Override
//	public String getTestName() {
//		// TODO Auto-generated method stub
//		String name = testName.get();
//		return (name != null)? name : "Default Test Name";
//	}
//	
//	public static void clearTestName() {
//		testName.remove();
//	}
}
