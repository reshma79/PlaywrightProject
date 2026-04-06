package DataSet;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Execution.DriverScript;
import Utils.TestUtils;

public class DataProviderClass {

	private static final Logger LOGGER = LogManager.getLogger(DriverScript.class);

	@DataProvider(name = "data")
    public Object[] getData() throws IOException {
    	LOGGER.info("I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

    	TestUtils objUtils = new TestUtils();
    	
    	String excelFile = "C:\\RSP\\EclipseProjects\\PlaywrightProject\\PlaywrightDemoTestData.xlsx";
    	String jsonFile = "C:\\RSP\\EclipseProjects\\PlaywrightProject\\PlaywrightDemoTestData.json";
    	
    	objUtils.excelToJSONConverter(excelFile,jsonFile);
    	
    	ObjectMapper mapper = new ObjectMapper();
    	
        List<Map<String, Object>> data = mapper.readValue(new File(jsonFile), new TypeReference<List<Map<String,Object>>>() {});
        
//        Object[] obj = new Object[data.size()];
//        for (int i = 0; i < data.size(); i++) {
//        	if(mapper.valueToTree(data.get(i)).get("Execute").asText().equals("Y"))
//        		obj[i] = mapper.valueToTree(data.get(i));
//        }

        List<Map<String, Object>> lstObj = new ArrayList<>();
        for(Map<String, Object> item : data) {
        	if(mapper.valueToTree(item).get("Execute").asText().equals("Y"))
        		lstObj.add(item);
        }
        
        Object[] obj = new Object[lstObj.size()];
		for (int i = 0; i < lstObj.size(); i++) {
			obj[i] = mapper.valueToTree(lstObj.get(i));
		}
		return obj;
    }
    

}
