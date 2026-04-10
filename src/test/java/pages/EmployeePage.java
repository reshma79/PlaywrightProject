package pages;

import static org.testng.Assert.assertEquals;

import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import utils.TestUtils;

public class EmployeePage {

	private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);

	private Page page;
	
	private Locator PIM;
	private Locator ADD;
	private Locator FIRST_NAME;
	private Locator MIDDLE_NAME;
	private Locator LAST_NAME;
	private Locator EMPLOYEE_ID;
	private Locator LOGIN_DETAIL;
	private Locator LOGIN_ID;
	private Locator DEFAULT_PASSWORD;
	private Locator DEFAULT_PASSWORD_REPEAT;
	private Locator SAVE;
	private Locator MY_INFO;
	private Locator PROFILE_IMAGE_FILE;
	
	
	TestUtils testUtils = new TestUtils();
	
	public EmployeePage(Page page) {
		this.page = page;
		
		PIM = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM"));
		ADD = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add"));
		FIRST_NAME = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name"));
		MIDDLE_NAME = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Middle Name"));
		LAST_NAME = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name"));
		EMPLOYEE_ID = page.getByRole(AriaRole.TEXTBOX).nth(4);
		LOGIN_DETAIL = page.locator(".oxd-switch-input");
		LOGIN_ID = page.getByRole(AriaRole.TEXTBOX).nth(5);
		DEFAULT_PASSWORD = page.locator("input[type=\"password\"]").first();
		DEFAULT_PASSWORD_REPEAT = page.locator("input[type=\"password\"]").nth(1);
		SAVE = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));
		MY_INFO = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info"));
		PROFILE_IMAGE_FILE = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File"));
	}

	public void addEmmployee(JsonNode objJson) {
		LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

		PIM.click();
		ADD.click();
		//FirstName
//		FIRST_NAME.click();
		FIRST_NAME.fill(objJson.get("Data_1").asText());
		//MiddleName
//		MIDDLE_NAME.click();
		MIDDLE_NAME.fill(objJson.get("Data_2").asText());
		//LastName
//		LAST_NAME.click();
		LAST_NAME.fill(objJson.get("Data_3").asText());
		//EmployeeId
//		EMPLOYEE_ID.click();
		EMPLOYEE_ID.press("Shift+Home");
		EMPLOYEE_ID.fill(objJson.get("Data_4").asText());
		//LoginDetails button
		LOGIN_DETAIL.click();
		//LoginId
//		LOGIN_ID.click();
		LOGIN_ID.fill(objJson.get("Data_5").asText());
		//default password
//		DEFAULT_PASSWORD.click();
		DEFAULT_PASSWORD.fill("admin123");
		//rewrite default password
//		DEFAULT_PASSWORD_REPEAT.click();
		DEFAULT_PASSWORD_REPEAT.fill("admin123");
		//click save
		SAVE.click();
		LOGGER.info("Employee details added");
	}
	
	public void updateMyInfo(JsonNode objJson) {
		LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

		MY_INFO.click();
		page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(objJson.get("Data_1").asText())).nth(1).click();
		
		PROFILE_IMAGE_FILE.setInputFiles(Paths.get(objJson.get("Data_2").asText()));
		
		SAVE.click();
		System.out.println();
		LOGGER.info("Employee Profile Image uploaded in My Info Page");
	}
	
	public void verifyProfileImage(JsonNode objJson, Playwright playwright) {
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info")).click();
		Locator profileImage = page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(objJson.get("Data_1").asText())).nth(1);
		String actualImage = System.getProperty("user.dir")+"\\profileImage.png";
		
		profileImage.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(actualImage)));
		
		String sourceImage = objJson.get("Data_2").asText();
		
		boolean retult = testUtils.compareImage(sourceImage, actualImage);
		assertEquals(retult, true);
		LOGGER.info("Verification of Profile Image Done");
		
	}
}
