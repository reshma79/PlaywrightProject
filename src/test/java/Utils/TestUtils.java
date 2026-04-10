package utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

public class TestUtils {

	private static final Logger LOGGER = LogManager.getLogger(TestUtils.class);

    public void excelToJSONConverter(String excelFile, String jsonFile) throws IOException {
    	LOGGER.info("I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());

        FileInputStream fis = new FileInputStream(new File(excelFile));
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);
        FormulaEvaluator evaluator;
        CellValue cellValue;
        
        Map<String, Map<String, Object>> testDataMap  = new LinkedHashMap<>(); 
        
        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getLastCellNum();

        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row currentRow = sheet.getRow(i);
            evaluator = workbook.getCreationHelper().createFormulaEvaluator();
            cellValue = evaluator.evaluate(currentRow.getCell(0));
            String caseID = getCellValue(cellValue);
            
            //create Map for main test case
            if(!testDataMap.containsKey(caseID)) {
            	Map<String, Object> rowMap = new LinkedHashMap<>();
            	//common data insertion for first common columns
                for (int j = 0; j < 3; j++) {
                    String key = headerRow.getCell(j).getStringCellValue();
                    Cell cell = currentRow.getCell(j);
                    evaluator = workbook.getCreationHelper().createFormulaEvaluator();
                    cellValue = evaluator.evaluate(cell);
                    String value = getCellValue(cellValue);
                    rowMap.put(key, value);
                }
                //data insertion for steps
                rowMap.put("steps", new ArrayList<Map<String, String>>());
            	testDataMap.put(caseID, rowMap);
            }
            
            //create map for steps
            Map<String, String> stepMap = new LinkedHashMap<>();
            
            for (int j = 3; j < colCount; j++) {
                String key = headerRow.getCell(j).getStringCellValue();
                Cell cell = currentRow.getCell(j);
                evaluator = workbook.getCreationHelper().createFormulaEvaluator();
                cellValue = evaluator.evaluate(cell);
                String value = getCellValue(cellValue);
                stepMap.put(key, value);
            }

            ((List<Map<String,String>>) testDataMap.get(caseID).get("steps")).add(stepMap);
            
        }

        workbook.close();
        fis.close();

        List<Map<String, Object>> dataList = new ArrayList<>(testDataMap.values());
        		
        ObjectMapper mapper = new ObjectMapper();
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(jsonFile),dataList);

        LOGGER.info("JSON File created at path : "+jsonFile);
    }
    
    private String getCellValue(CellValue cell) {
        if (cell == null) return "";
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringValue();

            case NUMERIC:
                return String.valueOf(cell.getNumberValue());

            case BOOLEAN:
                return String.valueOf(cell.getBooleanValue());

            default:
                return "";
        }
    }
    
	public boolean compareImage(String sourceFile, String actualFile) {
    	LOGGER.info(System.getProperty("CASE_KEY")+"I am in method "+ getClass().getName().toString() 
    			+ "->" + Thread.currentThread().getStackTrace()[1].getMethodName());
		boolean compare = false;
    	
		try {
			
			byte[] fileSource = Files.readAllBytes(Paths.get(sourceFile));
			byte[] fileActual = Files.readAllBytes(Paths.get(actualFile));

			return Arrays.equals(fileSource, fileActual);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		LOGGER.info("Image Comparision Done");
		
		return compare;
	}

    public void saveClipboardImage(String filePath) {
    	try {
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        Transferable contents = clipboard.getContents(null);

        if (contents != null && contents.isDataFlavorSupported(DataFlavor.imageFlavor)) {

            Image image = (Image) contents.getTransferData(DataFlavor.imageFlavor);

            // Convert Image → BufferedImage
            BufferedImage bufferedImage = new BufferedImage(
                    image.getWidth(null),
                    image.getHeight(null),
                    BufferedImage.TYPE_INT_ARGB
            );

            Graphics2D g2d = bufferedImage.createGraphics();
            g2d.drawImage(image, 0, 0, null);
            g2d.dispose();

            // Save as PNG
            ImageIO.write(bufferedImage, "png", new File(filePath));

            LOGGER.info("Image saved as PNG: " + filePath);

        } else {
            LOGGER.error("No image found in clipboard!");
            throw new RuntimeException("No image found in clipboard!");
        }
    	}catch(Exception e){
    		LOGGER.error("Other Exception : "+e.getMessage());
    		e.printStackTrace();
    	}
    }

    public void sleep(int second) {
    	try {Thread.sleep(second*1000);} catch (InterruptedException e) {}
    }
    
    public void sendKeys(String string) {
    try {
    	Robot robot = new Robot();
    	robot.keyPress(KeyEvent.VK_Y);
    	robot.keyRelease(KeyEvent.VK_Y);
    }catch(Exception e) {}
    }
    
}
