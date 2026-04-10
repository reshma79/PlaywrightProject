package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.reportportal.annotations.Step;
import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.nio.file.Paths;

public class PageOperation {

	private static final Logger LOGGER = LogManager.getLogger(PageOperation.class);

	private Page page;
	
	private Locator SEARCH;
	private Locator GOOGLE_SEARCH;

	public PageOperation(Page page) {
		this.page = page;
		SEARCH = page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search"));
		GOOGLE_SEARCH = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Google Search"));

	}
	
	@Step("Navigate to website : {0}")
	public void navigate(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
    	page.navigate(objJson.get("Data_1").asText());
    	LOGGER.info("Navigated to "+objJson.get("Data_1").asText());
	}
	
	@Step("Maximize window : {0}")
	public void maximize(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
    	
	}

	@Step("Minimize window : {0}")
	public void minimize(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

	}

	@Step("Close window : {0}")
	public void close(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

	}

	public void search(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
    	SEARCH.fill(objJson.get("Data_1").asText());
    	SEARCH.press("Escape");
    	GOOGLE_SEARCH.click();
    	Locator link = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(objJson.get("Data_2").asText()));
    	LOGGER.info(link.getAttribute("Text"));
    	
    	try{assertThat(link).isVisible();}catch(Exception e) {}
    	if(link.isVisible()) {
    		LOGGER.info(System.getProperty("CASE_KEY")+"Link available");
    	}else {
    		LOGGER.error(System.getProperty("CASE_KEY")+"Link not available");
    	}
	}

	public void verifyText(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
        Locator locator = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(objJson.get("Data_1").asText()));

        try{assertThat(locator).isVisible();}catch(Exception e) {}
        if(locator.isVisible()) {
        	LOGGER.info(System.getProperty("CASE_KEY")+"Text available");
        }else {
        	LOGGER.error(System.getProperty("CASE_KEY")+"Text not available");
        }
	}
	
	public void screenshot() {
		page.screenshot(new Page.ScreenshotOptions()
			    .setPath(Paths.get("screenshots/failure.png")));
		LOGGER.info("Screenshot kept at Path : "+Paths.get("screenshots/failure.png"));
	}
	
}
