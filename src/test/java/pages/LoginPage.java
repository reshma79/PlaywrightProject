package pages;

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
	
	private Locator USERNAME;
	private Locator PASSWORD;
	private Locator LOGIN;
	private Locator LOGOUT;
	private Locator PROFILE_PICTURE;
	
	public LoginPage(Page page) {
		this.page = page;
		
		USERNAME = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("username"));
		PASSWORD = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("password"));
		LOGIN = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
		LOGOUT = page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Logout"));
		PROFILE_PICTURE = page.locator("//span[@class='oxd-userdropdown-tab']//img[@alt='profile picture']");
	}

	@Step("Login Page : {0}")
	public void login(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
//    	USERNAME.click();
    	USERNAME.fill(objJson.get("Data_1").asText());
//    	PASSWORD.click();
    	PASSWORD.fill(objJson.get("Data_2").asText());
    	LOGIN.click();

        LOGGER.info("Login successful");
	}

	@Step("Login with New Password : {0}")
	public void loginNewPassword(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

	}

	public void logout(JsonNode objJson) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

    	PROFILE_PICTURE.click();
    	assertThat(LOGOUT).isVisible();
    	LOGOUT.click();
    	LOGGER.info("Logout successful");
	}
}
