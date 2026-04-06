package GUI;

import static org.testng.Assert.assertEquals;

import java.nio.file.Paths;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import Utils.TestUtils;

public class EmployeePage {

	private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);

	private Page page;
	
	TestUtils testUtils = new TestUtils();
	
	public EmployeePage(Page page) {
		this.page = page;
	}

	public void addEmmployee(JsonNode objJson) {
		LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("PIM")).click();
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add")).click();
		//FirstName
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First Name")).fill(objJson.get("Data_1").asText());
		//MiddleName
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Middle Name")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Middle Name")).fill(objJson.get("Data_2").asText());
		//LastName
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).click();
		page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last Name")).fill(objJson.get("Data_3").asText());
		//EmployeeId
		page.getByRole(AriaRole.TEXTBOX).nth(4).click();
		page.getByRole(AriaRole.TEXTBOX).nth(4).press("Shift+Home");
		page.getByRole(AriaRole.TEXTBOX).nth(4).fill(objJson.get("Data_4").asText());
		//LoginDetails button
		page.locator(".oxd-switch-input").click();
		//LoginId
		page.getByRole(AriaRole.TEXTBOX).nth(5).click();
		page.getByRole(AriaRole.TEXTBOX).nth(5).fill(objJson.get("Data_5").asText());
		//default password
		page.locator("input[type=\"password\"]").first().click();
		page.locator("input[type=\"password\"]").first().fill("admin123");
		//rewrite default password
		page.locator("input[type=\"password\"]").nth(1).click();
		page.locator("input[type=\"password\"]").nth(1).fill("admin123");
		//click save
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();

	}
	
	public void updateMyInfo(JsonNode objJson) {
		LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
				+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info")).click();
		page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(objJson.get("Data_1").asText())).nth(1).click();
		
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File")).setInputFiles(Paths.get(objJson.get("Data_2").asText()));
		
		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save")).click();
		System.out.println();
	}
	
	public void verifyProfileImage(JsonNode objJson, Playwright playwright) {
		page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info")).click();
		Locator profileImage = page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(objJson.get("Data_1").asText())).nth(1);
		String actualImage = System.getProperty("user.dir")+"\\profileImage.png";
		
		profileImage.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get(actualImage)));
		
		String sourceImage = objJson.get("Data_2").asText();
		
		boolean retult = testUtils.compareImage(sourceImage, actualImage);
		assertEquals(retult, true);
		
		
		
	}
}
