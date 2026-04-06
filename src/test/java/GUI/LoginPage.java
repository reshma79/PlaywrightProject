package GUI;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.epam.reportportal.annotations.Step;
import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

	private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);

	private Page page;
	
	public LoginPage(Page page) {
		this.page = page;
	}

	@Step("Login Page : {0}")
	public void login(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("username")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("username")).fill(objJson.get("Data_1").asText());
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("password")).click();
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("password")).fill(objJson.get("Data_2").asText());
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();

	}

	@Step("Login with New Password : {0}")
	public void loginNewPassword(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

	}

	public void logout(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

    	Locator profilePicture = page.locator("//span[@class='oxd-userdropdown-tab']//img[@alt='profile picture']");
    	profilePicture.click();
    	Locator logout = page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Logout"));
    	assertThat(logout).isVisible();
    	logout.click();
        		
	}
}
