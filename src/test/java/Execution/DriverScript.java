package execution;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITest;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;

import base.BaseTest;
import pages.EmployeePage;
import pages.LoginPage;
import pages.PageOperation;

public class DriverScript extends BaseTest implements ITest {

	private static final Logger LOGGER = LogManager.getLogger(DriverScript.class);
	
	private static ThreadLocal<String> testName = new ThreadLocal<>();
	
	@Override
	public String getTestName() {
		// TODO Auto-generated method stub
		if(testName.get() ==null)
			return "Not in test";
		else
			return testName.get();
	}
	
	@BeforeMethod(alwaysRun = true)
	public void methodHeader(Object[] data) {
//		LOGGER.info("----------------------------METHOD START----------------------------------");
		try {
			JsonNode objJSON = (JsonNode) data[0];
			testName.set(objJSON.get("Criteria").asText());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@AfterMethod
	public void methodFooter() {
//		LOGGER.info("----------------------------METHOD END----------------------------------");
		testName.remove();
	}

//	@AfterTest
//	public void testFooter() {
//		LOGGER.info("----------------------------TEST END----------------------------------");
//	}

    @Test (dataProvider = "data", dataProviderClass = dataset.DataProviderClass.class, description = "Regression Test")
    public void executeCase(Object obj) {
    	
    	LOGGER.info("I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
    	
    	try {
    		JsonNode objJSON = (JsonNode) obj;
		    String executeFlag = objJSON.get("Execute").asText();
    		if(executeFlag.equals("Y")) {
    			LOGGER.info("CRITERIA : "+objJSON.get("Criteria").asText());

    		    // Dynamically update description
    			
//        		String testName = objJSON.get("Criteria").asText();

    			//OPTION 1:with testNG Reporter class - showing current case' test name to the next method.
//    		    Reporter.getCurrentTestResult()
//    		            .getMethod()
//    		            .setDescription(testName);

    		    //OPTION 2:testNG ITest interface implementation
//    		    BaseTest.setTestName(testName);
    		    
    			ArrayNode objSteps = (ArrayNode) objJSON.get("steps");
    			
    			for(JsonNode objStep : objSteps) {
    				System.setProperty("CASE_KEY", "["+objJSON.get("TestCase_Id").asText()+"_"+objStep.get("Step_No").asText()+"]");
    				executeKeyword(objStep);
    			}
    			
    		}else {
    			LOGGER.info("Case "+objJSON.get("TestCase_Id").asText() + " Skipped");
    		}
    	}catch(Exception e) {
    		e.printStackTrace();
    		PageOperation objPage = new PageOperation(page);
    		objPage.screenshot();
    		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
    	}
    }

    
	private void executeKeyword(JsonNode jsonNode) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
		switch (jsonNode.get("Action").asText()) {
		case "LaunchBrowser":{
			//Do Nothing
			break;
		}
		case "Navigate": {
			PageOperation objGUI = new PageOperation(page);
			objGUI.navigate(jsonNode);
			break;
		}
		case "Close": {
			PageOperation objGUI = new PageOperation(page);
			objGUI.close(jsonNode);
			break;
		}
		case "Login": {
			LoginPage objGUI = new LoginPage(page);
			objGUI.login(jsonNode);
			break;
		}
		case "Logout": {
			LoginPage objGUI = new LoginPage(page);
			objGUI.logout(jsonNode);
			break;
		}
		case "Search": {
			PageOperation objGUI = new PageOperation(page);
			objGUI.search(jsonNode);
			break;
		}
		case "VerifyText": {
			PageOperation objGUI = new PageOperation(page);
			objGUI.verifyText(jsonNode);
			break;
		}
		case "AddEmployee": {
			EmployeePage objGUI = new EmployeePage(page);
			objGUI.addEmmployee(jsonNode);
			break;
		}
		case "UpdateMyInfo": {
			EmployeePage objGUI = new EmployeePage(page);
			objGUI.updateMyInfo(jsonNode);
			break;
		}
		case "VerifyProfilePicture": {
			EmployeePage objGUI = new EmployeePage(page);
			objGUI.verifyProfileImage(jsonNode, playwrite);
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + jsonNode);
		}
	}
}
