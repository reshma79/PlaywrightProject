package GUI;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.reportportal.annotations.Step;
import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PageOperation {

	private static final Logger LOGGER = LogManager.getLogger(PageOperation.class);

	private Page page;
	
	public PageOperation(Page page) {
		this.page = page;
	}
	
	@Step("Navigate to website : {0}")
	public void navigate(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
    	page.navigate(objJson.get("Data_1").asText());
    	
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
    	page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search")).fill(objJson.get("Data_1").asText());
    	page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Search")).press("Escape");
    	page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Google Search")).click();
    	Locator link = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(objJson.get("Data_2").asText()));
    	LOGGER.info(link.getAttribute("Text"));
    	
    	assertThat(link).isVisible();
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
	
}
